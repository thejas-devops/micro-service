def repoUrl = "https://github.com/thejas-devops/micro-service.git"

def pipelineFiles = [
    "currencyservice-jenkinsfile",
    "emailservice-jenkinsfile",
    "frontend-jenkinsfile",
    "loadgenerator-jenkinsfile",
    "paymentservice-jenkinsfile",
    "productcatalogservice-jenkinsfile",
    "recommendationservice-jenkinsfile",
    "shippingservice-jenkinsfile"
]

pipelineFiles.each { file ->

    def jobName = file.replace("-jenkinsfile", "")

    pipelineJob(jobName) {

        description("Auto-generated Pipeline for ${jobName}")

        logRotator {
            numToKeep(10)
        }

        definition {
            cpsScm {
                scm {
                    git {
                        remote {
                            url(repoUrl)
                        }
                        branch("*/master")
                    }
                }
                scriptPath("jenkinsfiles/${file}")
            }
        }
    }
}
