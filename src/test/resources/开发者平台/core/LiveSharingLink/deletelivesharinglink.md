# Delete non-expired Live Sharing Link

Delete Live Sharing Link.

<b>Rate limit:</b> 100 requests/min (learn more about rate limits <a href="https://developers.samsara.com/docs/rate-limits" target="_blank">here</a>).

To use this endpoint, select **Write Live Sharing Links** under the Driver Workflow category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>


**Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href="https://forms.gle/zkD4NCH7HjKb7mm69" target="_blank">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href="https://www.samsara.com/help" target="_blank">submit a case</a> to our support team.

# OpenAPI definition

````json
{
  "components": {
    "securitySchemes": {
      "AccessTokenHeader": {
        "type": "http",
        "scheme": "bearer"
      }
    }
  },
  "info": {
    "description": "<style type=\"text/css\">\nn {\n    padding: 1em;\n    width: 100%;\n    display: block;\n    margin: 28px 0;\n}\nn.info {\n    background-color: rgba(0, 51, 160, 0.1);\n}\nn.warning {\n    background-color: #fdf6e3;\n}\ni:before {\n    margin-right: 6px;\n}\nnh {\n    font-size: 1.5rem;\n    font-weight: 700;\n    line-height: 1.1;\n    display: block;\n}\nnb {\n    margin-top: 10px;\n    padding-left: 22px;\n    display: block;\n}\n</style>\n\n# Overview\n\n<n class=\"info\">\n<nh>\n<i class=\"fa fa-info-circle\"></i>\nSomething new!\n</nh>\n<nb>\nWelcome Samsara's new and improved API. Check out our FAQ [here](https://developers.samsara.com/docs/introducing-our-next-generation-api) to see what's changed and learn how to get started.<br>\n<br>\nWant to access the legacy API docs? You can find them [here](https://www.samsara.com/api-legacy).<br>\n<br>\n*Note: Because this is a new set of APIs, we have not transitioned all endpoints over to this standard. Endpoints that still use the legacy standards are indicated in the reference documentation. If you can't find an API that you're looking for, we encourage you to look for it in our [legacy API docs](https://www.samsara.com/api-legacy) as we continue to transition all endpoints over. Check back here for updates!*<br>\n<br>\nSubmit your feedback [here](https://forms.gle/r4bs6HQshQAvBuwv6)!\n</nb>\n</n>\n\nSamsara provides API endpoints so that you can build powerful applications and custom solutions with sensor data. Samsara has endpoints available to track and analyze sensors, vehicles, and entire fleets.\n\nThe Samsara API is a [RESTful API](https://en.wikipedia.org/wiki/Representational_state_transfer). It uses standard [HTTP](https://en.wikipedia.org/wiki/Hypertext_Transfer_Protocol) authentication, verbs, and response codes, and it returns [JSON](http://www.json.org/) response bodies. If you're familiar with what you can build with a REST API, then this will be your go-to API reference.\n\nVisit [developers.samsara.com](https://developers.samsara.com) to find getting started guides and an API overview.\n\nIf you have any questions, please visit https://samsara.com/help.\n\n## Endpoints\n\nAll our APIs can be accessed through HTTP requests to URLs like:\n\n```\nhttps://api.samsara.com/<endpoint>\n```\n\nFor EU customers, this URL will be:\n\n```\nhttps://api.eu.samsara.com/<endpoint>\n```\n\n<n class=\"warning\">\n<nh>\n<i class=\"fa fa-exclamation-circle\"></i>\nNote\n</nh>\n<nb>\nLegacy endpoints will have the URL: `https://api.samsara.com/v1/<endpoint>` or `https://api.eu.samsara.com/v1/<endpoint>`\n</nb>\n</n>\n\n## Authentication\n\nTo authenticate your API request you will need to include your secret token. You can manage your API tokens in the [Dashboard](https://cloud.samsara.com). They are visible under `Settings->Organization->API Tokens`.\n\nYour API tokens carry many privileges, so be sure to keep them secure. Do not share your secret API tokens in publicly accessible areas such as GitHub, client-side code, and so on.\n\nAuthentication to the API is performed via Bearer Token in the HTTP Authorization header. Provide your API token as the `access_token` value in an `Authorization: Bearer` header. You do not need to provide a password:\n\n```curl\nAuthorization: Bearer {access_token}\n```\n\nAll API requests must be made over [HTTPS](https://en.wikipedia.org/wiki/HTTPS). Calls made over plain HTTP or without authentication will fail.\n\n### OAuth2\nIf building an application for our marketplace, our API is accessible via. OAuth2 as well.\n\n| Type  | Value |\n| ------------- |:-------------:|\n| Security scheme      | OAuth2                                   |\n| OAuth2 Flow          | accessCode                               |\n| Authorization URL    | https://api.samsara.com/oauth2/authorize |\n| Token URL            | https://api.samsara.com/oauth2/token     |\n\n\n\n## Common Patterns\n\nYou can find more info about request methods, response codes, error codes, versioning, pagination, timestamps, and mini-objects [here](https://developers.samsara.com/docs/common-structures).\n",
    "title": "Samsara API",
    "version": "2025-10-23"
  },
  "openapi": "3.0.1",
  "paths": {
    "/live-shares": {
      "delete": {
        "description": "Delete Live Sharing Link.\n\n <b>Rate limit:</b> 100 requests/min (learn more about rate limits <a href=\"https://developers.samsara.com/docs/rate-limits\" target=\"_blank\">here</a>).\n\nTo use this endpoint, select **Write Live Sharing Links** under the Driver Workflow category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>\n \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.",
        "operationId": "deleteLiveSharingLink",
        "parameters": [
          {
            "description": "Unique identifier for the Live Sharing Link.",
            "in": "query",
            "name": "id",
            "required": true,
            "schema": {
              "type": "string"
            }
          }
        ],
        "responses": {
          "204": {
            "content": {},
            "description": "No Content response."
          },
          "401": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Unauthorized",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Invalid token.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkUnauthorizedErrorResponseBody"
                }
              }
            },
            "description": "Unauthorized response."
          },
          "404": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Resource not found",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Object not found.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkNotFoundErrorResponseBody"
                }
              }
            },
            "description": "Not Found response."
          },
          "405": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Method not allowed",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "DELETE not allowed on /endpoint.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkMethodNotAllowedErrorResponseBody"
                }
              }
            },
            "description": "Method Not Allowed response."
          },
          "429": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Too many requests",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Exceeded rate limit.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkTooManyRequestsErrorResponseBody"
                }
              }
            },
            "description": "Too Many Requests response."
          },
          "500": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "An internal server error occurred",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Failed to execute GraphQL query.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkInternalServerErrorResponseBody"
                }
              }
            },
            "description": "Internal Server Error response."
          },
          "501": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Requested endpoint is not yet implemented",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Not implemented.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkNotImplementedErrorResponseBody"
                }
              }
            },
            "description": "Not Implemented response."
          },
          "502": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Bad Gateway",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "rpc error: code = Unknown desc = connection refused",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkBadGatewayErrorResponseBody"
                }
              }
            },
            "description": "Bad Gateway response."
          },
          "503": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Service unavailable",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "context deadline exceeded",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkServiceUnavailableErrorResponseBody"
                }
              }
            },
            "description": "Service Unavailable response."
          },
          "504": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Gateway timeout",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "context deadline exceeded",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkGatewayTimeoutErrorResponseBody"
                }
              }
            },
            "description": "Gateway Timeout response."
          },
          "default": {
            "content": {
              "application/json": {
                "schema": {
                  "description": "Bad Request parameters",
                  "properties": {
                    "message": {
                      "description": "Message of error",
                      "example": "Invalid value for parameter.",
                      "type": "string"
                    },
                    "requestId": {
                      "description": "The request ID; used when reaching out to support for issues with requests.",
                      "example": "8916e1c1",
                      "type": "string"
                    }
                  },
                  "required": [
                    "message",
                    "requestId"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "LiveSharingLinksDeleteLiveSharingLinkBadRequestErrorResponseBody"
                }
              }
            },
            "description": "Bad Request response."
          }
        },
        "summary": "Delete non-expired Live Sharing Link",
        "tags": [
          "Live Sharing Links"
        ]
      }
    }
  },
  "security": [
    {
      "AccessTokenHeader": []
    }
  ],
  "servers": [
    {
      "url": "https://api.samsara.com"
    },
    {
      "url": "https://api.eu.samsara.com"
    },
    {
      "url": "https://api.ca.samsara.com"
    }
  ],
  "x-original-swagger-version": "2.0"
}
````
