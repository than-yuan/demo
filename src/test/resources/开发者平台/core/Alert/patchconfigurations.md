# Update alert configurations.

Updates an alert configuration.

<b>Rate limit:</b> 100 requests/min (learn more about rate limits <a href="https://developers.samsara.com/docs/rate-limits" target="_blank">here</a>).

To use this endpoint, select **Write Alerts** under the Alerts category when creating or editing an API token. <a href="https://developers.samsara.com/docs/authentication#scopes-for-api-tokens" target="_blank">Learn More.</a>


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
    "/alerts/configurations": {
      "patch": {
        "description": "Updates an alert configuration.\n\n <b>Rate limit:</b> 100 requests/min (learn more about rate limits <a href=\"https://developers.samsara.com/docs/rate-limits\" target=\"_blank\">here</a>).\n\nTo use this endpoint, select **Write Alerts** under the Alerts category when creating or editing an API token. <a href=\"https://developers.samsara.com/docs/authentication#scopes-for-api-tokens\" target=\"_blank\">Learn More.</a>\n \n\n **Submit Feedback**: Likes, dislikes, and API feature requests should be filed as feedback in our <a href=\"https://forms.gle/zkD4NCH7HjKb7mm69\" target=\"_blank\">API feedback form</a>. If you encountered an issue or noticed inaccuracies in the API documentation, please <a href=\"https://www.samsara.com/help\" target=\"_blank\">submit a case</a> to our support team.",
        "operationId": "patchConfigurations",
        "requestBody": {
          "content": {
            "application/json": {
              "schema": {
                "description": "The configuration of a alert.",
                "properties": {
                  "actions": {
                    "description": "An array of actions.",
                    "items": {
                      "description": "Action to take.",
                      "properties": {
                        "actionParams": {
                          "description": "The action type specific details. Set webhookIds for Slack or Webhook actions. Set recipients for Notifications. Set driverAppNotification for Driver App Push. Other action types don't need to set a param.",
                          "properties": {
                            "driverAppNotification": {
                              "description": "Driver app notification settings",
                              "properties": {
                                "inAppNotificationOptions": {
                                  "description": "Options for in-app notifications",
                                  "properties": {
                                    "canDictateAlertTitle": {
                                      "default": false,
                                      "description": "Whether the alert will dictate the title of the alert. Both canDictateAlertTitle and canPlayAlertSound should be enabled or disabled together.",
                                      "example": false,
                                      "type": "boolean"
                                    },
                                    "canPlayAlertSound": {
                                      "default": false,
                                      "description": "Whether the alert will play a sound. Both canDictateAlertTitle and canPlayAlertSound should be enabled or disabled together.",
                                      "example": false,
                                      "type": "boolean"
                                    },
                                    "customText": {
                                      "description": "Custom text to display in the notification (320 character max).",
                                      "example": "Custom text",
                                      "maxLength": 320,
                                      "type": "string"
                                    },
                                    "isEnabled": {
                                      "default": true,
                                      "description": "Whether in-app notifications are enabled.",
                                      "example": true,
                                      "type": "boolean"
                                    }
                                  },
                                  "required": [
                                    "isEnabled"
                                  ],
                                  "type": "object",
                                  "x-readme-ref-name": "InAppNotificationOptionsObjectRequestBody"
                                },
                                "pushNotificationOptions": {
                                  "description": "Options for push notifications",
                                  "properties": {
                                    "isEnabled": {
                                      "default": true,
                                      "description": "Whether push notifications are enabled.",
                                      "example": true,
                                      "type": "boolean"
                                    }
                                  },
                                  "required": [
                                    "isEnabled"
                                  ],
                                  "type": "object",
                                  "x-readme-ref-name": "PushNotificationOptionsObjectRequestBody"
                                }
                              },
                              "type": "object",
                              "x-readme-ref-name": "DriverAppNotificationObjectRequestBody"
                            },
                            "recipients": {
                              "description": "Recipient of the action.",
                              "items": {
                                "description": "Recipient of an Action. One of userId contactId or roleId needs to be set.",
                                "properties": {
                                  "contactId": {
                                    "description": "The ID of the contact.",
                                    "example": "1234",
                                    "type": "string"
                                  },
                                  "notificationTypes": {
                                    "description": "How the user/contact/role should be notified.",
                                    "example": [
                                      "email",
                                      "sms",
                                      "push",
                                      "push"
                                    ],
                                    "items": {
                                      "description": "The type of notification.  Valid values: `push`, `sms`, `email`",
                                      "enum": [
                                        "push",
                                        "sms",
                                        "email"
                                      ],
                                      "example": "push",
                                      "type": "string"
                                    },
                                    "type": "array"
                                  },
                                  "roleId": {
                                    "description": "The ID of the role.",
                                    "example": "67004a16-be3c-4ef6-a51b-1c45a2c27a92",
                                    "type": "string"
                                  },
                                  "type": {
                                    "description": "The type of recipients  Valid values: `user`, `contact`, `role`",
                                    "enum": [
                                      "user",
                                      "contact",
                                      "role"
                                    ],
                                    "example": "user",
                                    "type": "string"
                                  },
                                  "userId": {
                                    "description": "The ID of the user.",
                                    "example": "1234",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "type"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "RecipientObjectRequestBody"
                              },
                              "type": "array"
                            },
                            "webhooks": {
                              "description": "The webhook configuration for an Action.",
                              "properties": {
                                "payloadType": {
                                  "default": "enriched",
                                  "description": "This determines the alert webhook payload type to use. Learn more: https://developers.samsara.com/docs/webhook-reference.  Valid values: `legacy`, `enriched`",
                                  "enum": [
                                    "legacy",
                                    "enriched"
                                  ],
                                  "example": "enriched",
                                  "type": "string"
                                },
                                "webhookIds": {
                                  "description": "The webhook IDs.",
                                  "example": [
                                    "123",
                                    "123",
                                    "123",
                                    "123"
                                  ],
                                  "items": {
                                    "description": "The ID of the webhook. This will appear in both Samsara’s cloud dashboard and the API. This is system generated.",
                                    "example": "123",
                                    "type": "string"
                                  },
                                  "type": "array"
                                }
                              },
                              "required": [
                                "webhookIds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "WebhookParamsObjectRequestBody"
                            }
                          },
                          "type": "object",
                          "x-readme-ref-name": "ActionParamsObjectRequestBody"
                        },
                        "actionTypeId": {
                          "description": "The id of the of the action type. Reference the following list for the ids:\nThe following action types are in Beta:\nDriver App Push = 5\nThe following action types are Stable:\nNotification (Email, Text, Samsara Fleet Push) = 1\nDashboard Notification = 3\nWebhook = 4\nSlack = 6\n",
                          "example": 1,
                          "format": "int32",
                          "type": "integer"
                        }
                      },
                      "required": [
                        "actionTypeId"
                      ],
                      "type": "object",
                      "x-readme-ref-name": "ActionObjectRequestBody"
                    },
                    "type": "array"
                  },
                  "externalIds": {
                    "additionalProperties": {
                      "type": "string"
                    },
                    "description": "A map of external ids",
                    "type": "object"
                  },
                  "id": {
                    "description": "The unqiue Samsara id of the alert configuration.",
                    "example": "e1c5dffc-c7b7-47b0-a778-6a65de638abf",
                    "type": "string"
                  },
                  "isEnabled": {
                    "description": "Whether the alert is enabled or not.",
                    "example": true,
                    "type": "boolean"
                  },
                  "name": {
                    "description": "The custom name of the configuration.",
                    "example": "My Harsh Event Alert",
                    "type": "string"
                  },
                  "operationalSettings": {
                    "description": "Settings on when the alert should be operational.",
                    "properties": {
                      "timeRangeType": {
                        "description": "The type of time ranges.  Valid values: `activeBetween`, `inactiveBetween`",
                        "enum": [
                          "activeBetween",
                          "inactiveBetween"
                        ],
                        "example": "activeBetween",
                        "type": "string"
                      },
                      "timeRanges": {
                        "description": "The time ranges this alert applies to.",
                        "items": {
                          "description": "A daily time range. If start time of day is greater than end time of day, then the time range applies overnight from the specified day of week into the following day.",
                          "properties": {
                            "daysOfWeek": {
                              "description": "Which days this timezone applies to.",
                              "example": [
                                "THURSDAY",
                                "SUNDAY",
                                "SUNDAY"
                              ],
                              "items": {
                                "description": "The day of the week.  Valid values: `FRIDAY`, `MONDAY`, `SATURDAY`, `SUNDAY`, `THURSDAY`, `TUESDAY`, `WEDNESDAY`",
                                "enum": [
                                  "FRIDAY",
                                  "MONDAY",
                                  "SATURDAY",
                                  "SUNDAY",
                                  "THURSDAY",
                                  "TUESDAY",
                                  "WEDNESDAY"
                                ],
                                "example": "SUNDAY",
                                "type": "string"
                              },
                              "type": "array"
                            },
                            "endTime": {
                              "description": "The time of day at which the time range starts. In 24 hour kitchen clock format.",
                              "example": "20:00",
                              "type": "string"
                            },
                            "startTime": {
                              "description": "The time of day at which the time range starts. In 24 hour kitchen clock format.",
                              "example": "11:00",
                              "type": "string"
                            },
                            "timezone": {
                              "description": "The timezone of the time range uses [IANA timezone database](https://www.iana.org/time-zones) keys (e.g. `America/Los_Angeles`, `America/New_York`, `Europe/London`, etc.). You can find a mapping of common timezone formats to IANA timezone keys [here](https://unicode.org/cldr/charts/latest/supplemental/zone_tzid.html).",
                              "example": "America/Los_Angeles",
                              "type": "string"
                            }
                          },
                          "required": [
                            "daysOfWeek",
                            "endTime",
                            "startTime",
                            "timezone"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "TimeRangeObjectRequestBody"
                        },
                        "type": "array"
                      }
                    },
                    "required": [
                      "timeRangeType",
                      "timeRanges"
                    ],
                    "type": "object",
                    "x-readme-ref-name": "OperationalSettingsObjectRequestBody"
                  },
                  "scope": {
                    "description": "What the triggers are scoped to. These are the objects this alert applies to.",
                    "properties": {
                      "all": {
                        "description": "Whether it applies to all applicable objects.",
                        "example": true,
                        "type": "boolean"
                      },
                      "assets": {
                        "description": "The assets these triggers are scoped to.",
                        "items": {
                          "description": "Vehicle, trailer or other equipment to be tracked.",
                          "properties": {
                            "assetId": {
                              "description": "ID of the asset.",
                              "example": "12443",
                              "type": "string"
                            },
                            "assetType": {
                              "default": "uncategorized",
                              "description": "The operational context in which the asset interacts with the Samsara system. Examples: Vehicle (eg: truck, bus...), Trailer (eg: dry van, reefer, flatbed...), Powered Equipment (eg: dozer, crane...), Unpowered Equipment (eg: container, dumpster...), or Uncategorized.  Valid values: `uncategorized`, `trailer`, `equipment`, `unpowered`, `vehicle`",
                              "enum": [
                                "uncategorized",
                                "trailer",
                                "equipment",
                                "unpowered",
                                "vehicle"
                              ],
                              "example": "trailer",
                              "type": "string"
                            }
                          },
                          "required": [
                            "assetId",
                            "assetType"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "TinyAssetObjectRequestBody"
                        },
                        "type": "array"
                      },
                      "drivers": {
                        "description": "The drivers these triggers are scoped to.",
                        "items": {
                          "description": "The driver of a vehicle.",
                          "properties": {
                            "driverId": {
                              "description": "ID of the driver.",
                              "example": "12434",
                              "type": "string"
                            }
                          },
                          "required": [
                            "driverId"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "TinyDriverObjectRequestBody"
                        },
                        "type": "array"
                      },
                      "tags": {
                        "description": "The tags these triggers are scoped to.",
                        "items": {
                          "description": "A minified tag object",
                          "properties": {
                            "id": {
                              "description": "ID of the tag",
                              "example": "3914",
                              "type": "string"
                            },
                            "name": {
                              "description": "Name of the tag.",
                              "example": "East Coast",
                              "type": "string"
                            },
                            "parentTagId": {
                              "description": "If this tag is part a hierarchical tag tree, this is the ID of the parent tag, otherwise this will be omitted.",
                              "example": "4815",
                              "type": "string"
                            }
                          },
                          "required": [
                            "id",
                            "name"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "GoaTagTinyResponseRequestBody"
                        },
                        "type": "array"
                      },
                      "widgets": {
                        "description": "The widgets these triggers are scoped to.",
                        "items": {
                          "description": "Widget to be tracked.",
                          "properties": {
                            "widgetId": {
                              "description": "ID of the widget.",
                              "example": "12434",
                              "type": "string"
                            }
                          },
                          "required": [
                            "widgetId"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "TinyWidgetObjectRequestBody"
                        },
                        "type": "array"
                      }
                    },
                    "required": [
                      "all"
                    ],
                    "type": "object",
                    "x-readme-ref-name": "ScopeObjectRequestBody"
                  },
                  "triggers": {
                    "description": "An array of triggers.",
                    "items": {
                      "description": "The trigger of an alert.",
                      "properties": {
                        "triggerParams": {
                          "description": "The trigger type specific details. Only the field that corresponds to the trigger type is filled in.",
                          "properties": {
                            "ambientTemperature": {
                              "description": "Details specific to Ambient Temperature.",
                              "properties": {
                                "cargoIsFull": {
                                  "description": "Whether the cargo is full.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "doorsAreClosed": {
                                  "description": "Whether the doors are closed.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "operation": {
                                  "description": "How to evaluate the threshold.  Valid values: `GREATER`, `INSIDE_RANGE`, `LESS`, `OUTSIDE_RANGE`",
                                  "enum": [
                                    "GREATER",
                                    "INSIDE_RANGE",
                                    "LESS",
                                    "OUTSIDE_RANGE"
                                  ],
                                  "example": "GREATER",
                                  "type": "string"
                                },
                                "temperatureCelcius": {
                                  "description": "The temperature in Celcius threshold value.",
                                  "example": 60,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds",
                                "operation",
                                "temperatureCelcius"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "AmbientTemperatureDetailsObjectRequestBody"
                            },
                            "cellSignalLoss": {
                              "description": "Details specific to Cell Signal Loss",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "CellSignalLossDetailsObjectRequestBody"
                            },
                            "defLevel": {
                              "description": "Details specific to DEF Level",
                              "properties": {
                                "defLevelPercent": {
                                  "description": "The DEF percentage threshold value.",
                                  "example": 100,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "operation": {
                                  "description": "How to evaluate the threshold.  Valid values: `GREATER`, `LESS`",
                                  "enum": [
                                    "GREATER",
                                    "LESS"
                                  ],
                                  "example": "GREATER",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "defLevelPercent",
                                "minDurationMilliseconds",
                                "operation"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "DefLevelTriggerDetailsObjectRequestBody"
                            },
                            "deviceMovement": {
                              "description": "Details specific to Device Movement",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "DeviceMovementTriggerDetailsObjectRequestBody"
                            },
                            "documentSubmitted": {
                              "description": "Details specific to Driver Document Submitted",
                              "properties": {
                                "templateIds": {
                                  "description": "Specific template IDs to be alerted on.",
                                  "example": [
                                    "23b78345-d098-3k4j-1pk3-4k5j6938j289",
                                    "23b78345-d098-3k4j-1pk3-4k5j6938j289",
                                    "23b78345-d098-3k4j-1pk3-4k5j6938j289"
                                  ],
                                  "items": {
                                    "description": "The unique IDs of the template.",
                                    "format": "uuid",
                                    "type": "string"
                                  },
                                  "type": "array"
                                }
                              },
                              "required": [
                                "templateIds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "DriverDocumentSubmittedDetailsObjectRequestBody"
                            },
                            "dvirSubmittedDevice": {
                              "description": "Details specific to DVIR Submitted by Device",
                              "properties": {
                                "dvirMinDurationMilliseconds": {
                                  "description": "The trigger will only fire if the selected DVIR types are submitted within the duration.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "dvirSubmissionTypes": {
                                  "description": "Filter to these types of DVIR submissions.",
                                  "example": [
                                    "UNSAFE",
                                    "UNSAFE",
                                    "SAFE_WITH_DEFECTS"
                                  ],
                                  "items": {
                                    "description": "DVIR submission type  Valid values: `SAFE_NO_DEFECTS`, `SAFE_WITH_DEFECTS`, `UNSAFE`",
                                    "enum": [
                                      "SAFE_NO_DEFECTS",
                                      "SAFE_WITH_DEFECTS",
                                      "UNSAFE"
                                    ],
                                    "example": "SAFE_WITH_DEFECTS",
                                    "type": "string"
                                  },
                                  "type": "array"
                                }
                              },
                              "type": "object",
                              "x-readme-ref-name": "DVIRSubmittedDeviceTriggerDetailsObjectRequestBody"
                            },
                            "engineIdle": {
                              "description": "Details specific to Engine Idle",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "EngineIdleTriggerDetailsObjectRequestBody"
                            },
                            "engineOff": {
                              "description": "Details specific to Engine Off",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "EngineOffDetailsObjectRequestBody"
                            },
                            "engineOn": {
                              "description": "Details specific to Engine On",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "EngineOnDetailsObjectRequestBody"
                            },
                            "fuelLevel": {
                              "description": "Details specific to Fuel Level Percentage",
                              "properties": {
                                "fuelLevelPercent": {
                                  "description": "The fuel level percentage threshold value.",
                                  "example": 20,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "operation": {
                                  "description": "How to evaluate the threshold.  Valid values: `LESS`",
                                  "enum": [
                                    "LESS"
                                  ],
                                  "example": "LESS",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "fuelLevelPercent",
                                "minDurationMilliseconds",
                                "operation"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "FuelLevelTriggerDetailsObjectRequestBody"
                            },
                            "gatewayDisconnected": {
                              "description": "Details specific to Gateway Disconnected",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting. Can only be either 900000 (15 minutes) or 3600000 (60 min).",
                                  "example": 3600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "GatewayDisconnectedDetailsObjectRequestBody"
                            },
                            "gatewayUnplugged": {
                              "description": "Details specific to Gateway Unplugged",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "GatewayUnpluggedTriggerDetailsObjectRequestBody"
                            },
                            "geofenceEntry": {
                              "description": "Details specific to Geofence Entry",
                              "properties": {
                                "location": {
                                  "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                  "properties": {
                                    "addressIds": {
                                      "description": "All locations with selected address IDs will trigger.",
                                      "example": [
                                        "Enim deleniti.",
                                        "Ut repellat aut ea exercitationem ratione nulla.",
                                        "Facilis odit alias.",
                                        "Nostrum aut similique eius."
                                      ],
                                      "items": {
                                        "description": "Id of the address.",
                                        "example": "In ducimus adipisci in nesciunt.",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "addressTypes": {
                                      "description": "All locations with the selected address types will trigger.",
                                      "example": [
                                        "yard",
                                        "yard",
                                        "workforceSite"
                                      ],
                                      "items": {
                                        "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                        "enum": [
                                          "agricultureSource",
                                          "alertsOnly",
                                          "authorizedZone",
                                          "avoidanceZone",
                                          "industrialSite",
                                          "knownGPSJammingZone",
                                          "riskZone",
                                          "shortHaul",
                                          "unauthorizedZone",
                                          "undefined",
                                          "workforceSite",
                                          "yard"
                                        ],
                                        "example": "avoidanceZone",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "circle": {
                                      "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                      "properties": {
                                        "latitude": {
                                          "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 37.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "longitude": {
                                          "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 137.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "name": {
                                          "description": "The name of the cirlce.",
                                          "example": "My Geofence Cirlce",
                                          "type": "string"
                                        },
                                        "radiusMeters": {
                                          "description": "The radius of the circular geofence in meters.",
                                          "example": 23,
                                          "format": "int64",
                                          "type": "integer"
                                        }
                                      },
                                      "required": [
                                        "name",
                                        "radiusMeters"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "CircleRequestBody"
                                    },
                                    "polygon": {
                                      "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                      "properties": {
                                        "name": {
                                          "description": "The name of the polygon.",
                                          "example": "My Geofence Polygon",
                                          "type": "string"
                                        },
                                        "vertices": {
                                          "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                          "items": {
                                            "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                            "properties": {
                                              "latitude": {
                                                "description": "The latitude of a geofence vertex in decimal degrees.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "The longitude of a geofence vertex in decimal degrees.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              }
                                            },
                                            "required": [
                                              "latitude",
                                              "longitude"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "VertexRequestBody"
                                          },
                                          "type": "array"
                                        }
                                      },
                                      "required": [
                                        "name"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "PolygonRequestBody"
                                    },
                                    "tagIds": {
                                      "description": "All locations with selected tag will trigger.",
                                      "example": [
                                        "4815",
                                        "4815",
                                        "4815"
                                      ],
                                      "items": {
                                        "description": "Id of the tag.",
                                        "example": "4815",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "LocationObjectRequestBody"
                                }
                              },
                              "required": [
                                "location"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "GeofenceEntryTriggerDetailsObjectRequestBody"
                            },
                            "geofenceExit": {
                              "description": "Details specific to Geofence Exit",
                              "properties": {
                                "location": {
                                  "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                  "properties": {
                                    "addressIds": {
                                      "description": "All locations with selected address IDs will trigger.",
                                      "example": [
                                        "Enim deleniti.",
                                        "Ut repellat aut ea exercitationem ratione nulla.",
                                        "Facilis odit alias.",
                                        "Nostrum aut similique eius."
                                      ],
                                      "items": {
                                        "description": "Id of the address.",
                                        "example": "In ducimus adipisci in nesciunt.",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "addressTypes": {
                                      "description": "All locations with the selected address types will trigger.",
                                      "example": [
                                        "yard",
                                        "yard",
                                        "workforceSite"
                                      ],
                                      "items": {
                                        "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                        "enum": [
                                          "agricultureSource",
                                          "alertsOnly",
                                          "authorizedZone",
                                          "avoidanceZone",
                                          "industrialSite",
                                          "knownGPSJammingZone",
                                          "riskZone",
                                          "shortHaul",
                                          "unauthorizedZone",
                                          "undefined",
                                          "workforceSite",
                                          "yard"
                                        ],
                                        "example": "avoidanceZone",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "circle": {
                                      "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                      "properties": {
                                        "latitude": {
                                          "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 37.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "longitude": {
                                          "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 137.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "name": {
                                          "description": "The name of the cirlce.",
                                          "example": "My Geofence Cirlce",
                                          "type": "string"
                                        },
                                        "radiusMeters": {
                                          "description": "The radius of the circular geofence in meters.",
                                          "example": 23,
                                          "format": "int64",
                                          "type": "integer"
                                        }
                                      },
                                      "required": [
                                        "name",
                                        "radiusMeters"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "CircleRequestBody"
                                    },
                                    "polygon": {
                                      "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                      "properties": {
                                        "name": {
                                          "description": "The name of the polygon.",
                                          "example": "My Geofence Polygon",
                                          "type": "string"
                                        },
                                        "vertices": {
                                          "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                          "items": {
                                            "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                            "properties": {
                                              "latitude": {
                                                "description": "The latitude of a geofence vertex in decimal degrees.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "The longitude of a geofence vertex in decimal degrees.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              }
                                            },
                                            "required": [
                                              "latitude",
                                              "longitude"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "VertexRequestBody"
                                          },
                                          "type": "array"
                                        }
                                      },
                                      "required": [
                                        "name"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "PolygonRequestBody"
                                    },
                                    "tagIds": {
                                      "description": "All locations with selected tag will trigger.",
                                      "example": [
                                        "4815",
                                        "4815",
                                        "4815"
                                      ],
                                      "items": {
                                        "description": "Id of the tag.",
                                        "example": "4815",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "LocationObjectRequestBody"
                                }
                              },
                              "required": [
                                "location"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "GeofenceExitTriggerDetailsObjectRequestBody"
                            },
                            "gpsSignalLoss": {
                              "description": "Details specific to GPS Signal Loss",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "GpsSignalLossDetailsObjectRequestBody"
                            },
                            "harshEvent": {
                              "description": "Details specific to Harsh Events",
                              "properties": {
                                "types": {
                                  "description": "On which harsh events to trigger on.",
                                  "example": [
                                    "haAccel",
                                    "haOutwardObstructionPolicy",
                                    "haFoodPolicy",
                                    "haVehicleInBlindSpotWarning"
                                  ],
                                  "items": {
                                    "description": "The type of harsh event.  Valid values: `haAccel`, `haBraking`, `haCameraMisaligned`, `haCrash`, `haDistractedDriving`, `haDistractedDrivingCalibration`, `haDrinkPolicy`, `haDriverObstructionPolicy`, `haDrowsinessDetection`, `haEvent`, `haFalsePositive`, `haFoodPolicy`, `haHighSpeedSuddenDisconnect`, `haInvalid`, `haLaneDeparture`, `haMaskPolicy`, `haNearCollision`, `haOutwardObstructionPolicy`, `haPassengerPolicy`, `haPersonalProtectiveEquipment`, `haPhonePolicy`, `haPolicyDetector`, `haRearCollisionWarning`, `haRedLightViolation`, `haReversing`, `haRolledStopSign`, `haRollover`, `haRolloverProtectionBrakeControlActivated`, `haRolloverProtectionEngineControlActivated`, `haSeatbeltPolicy`, `haSharpTurn`, `haSignDetection`, `haSmokingPolicy`, `haSpeeding`, `haTailgating`, `haTileRollingRailroadCrossing`, `haTileRollingStopSign`, `haTrafficLightDetection`, `haUnsafeParking`, `haVehicleInBlindSpotWarning`, `haVulnerableRoadUserCollisionWarning`, `haYawControlBrakeControlActivated`, `haYawControlEngineControlActivated`",
                                    "enum": [
                                      "haAccel",
                                      "haBraking",
                                      "haCameraMisaligned",
                                      "haCrash",
                                      "haDistractedDriving",
                                      "haDistractedDrivingCalibration",
                                      "haDrinkPolicy",
                                      "haDriverObstructionPolicy",
                                      "haDrowsinessDetection",
                                      "haEvent",
                                      "haFalsePositive",
                                      "haFoodPolicy",
                                      "haHighSpeedSuddenDisconnect",
                                      "haInvalid",
                                      "haLaneDeparture",
                                      "haMaskPolicy",
                                      "haNearCollision",
                                      "haOutwardObstructionPolicy",
                                      "haPassengerPolicy",
                                      "haPersonalProtectiveEquipment",
                                      "haPhonePolicy",
                                      "haPolicyDetector",
                                      "haRearCollisionWarning",
                                      "haRedLightViolation",
                                      "haReversing",
                                      "haRolledStopSign",
                                      "haRollover",
                                      "haRolloverProtectionBrakeControlActivated",
                                      "haRolloverProtectionEngineControlActivated",
                                      "haSeatbeltPolicy",
                                      "haSharpTurn",
                                      "haSignDetection",
                                      "haSmokingPolicy",
                                      "haSpeeding",
                                      "haTailgating",
                                      "haTileRollingRailroadCrossing",
                                      "haTileRollingStopSign",
                                      "haTrafficLightDetection",
                                      "haUnsafeParking",
                                      "haVehicleInBlindSpotWarning",
                                      "haVulnerableRoadUserCollisionWarning",
                                      "haYawControlBrakeControlActivated",
                                      "haYawControlEngineControlActivated"
                                    ],
                                    "example": "haFalsePositive",
                                    "type": "string"
                                  },
                                  "type": "array"
                                }
                              },
                              "required": [
                                "types"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "HarshEventTriggerDetailsObjectRequestBody"
                            },
                            "hosViolation": {
                              "description": "Details specific to HOS Violation",
                              "properties": {
                                "maxUntilViolationMilliseconds": {
                                  "description": "Alert if driver has this specified time until driving causes an HOS violation.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "violation": {
                                  "description": "The type of HOS violation.  Valid values: `CaliforniaMealbreakMissed`, `CycleHoursOn`, `DailyDrivingHours`, `DailyOnDutyHours`, `Invalid`, `RestbreakMissed`, `ShiftDrivingHours`, `ShiftHours`, `ShiftOnDutyHours`, `UnsubmittedLogs`",
                                  "enum": [
                                    "CaliforniaMealbreakMissed",
                                    "CycleHoursOn",
                                    "DailyDrivingHours",
                                    "DailyOnDutyHours",
                                    "Invalid",
                                    "RestbreakMissed",
                                    "ShiftDrivingHours",
                                    "ShiftHours",
                                    "ShiftOnDutyHours",
                                    "UnsubmittedLogs"
                                  ],
                                  "example": "CaliforniaMealbreakMissed",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "maxUntilViolationMilliseconds",
                                "violation"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "HOSViolationTriggerDetailsObjectRequestBody"
                            },
                            "insideGeofence": {
                              "description": "Details specific to Inside Geofence",
                              "properties": {
                                "location": {
                                  "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                  "properties": {
                                    "addressIds": {
                                      "description": "All locations with selected address IDs will trigger.",
                                      "example": [
                                        "Enim deleniti.",
                                        "Ut repellat aut ea exercitationem ratione nulla.",
                                        "Facilis odit alias.",
                                        "Nostrum aut similique eius."
                                      ],
                                      "items": {
                                        "description": "Id of the address.",
                                        "example": "In ducimus adipisci in nesciunt.",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "addressTypes": {
                                      "description": "All locations with the selected address types will trigger.",
                                      "example": [
                                        "yard",
                                        "yard",
                                        "workforceSite"
                                      ],
                                      "items": {
                                        "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                        "enum": [
                                          "agricultureSource",
                                          "alertsOnly",
                                          "authorizedZone",
                                          "avoidanceZone",
                                          "industrialSite",
                                          "knownGPSJammingZone",
                                          "riskZone",
                                          "shortHaul",
                                          "unauthorizedZone",
                                          "undefined",
                                          "workforceSite",
                                          "yard"
                                        ],
                                        "example": "avoidanceZone",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "circle": {
                                      "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                      "properties": {
                                        "latitude": {
                                          "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 37.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "longitude": {
                                          "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 137.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "name": {
                                          "description": "The name of the cirlce.",
                                          "example": "My Geofence Cirlce",
                                          "type": "string"
                                        },
                                        "radiusMeters": {
                                          "description": "The radius of the circular geofence in meters.",
                                          "example": 23,
                                          "format": "int64",
                                          "type": "integer"
                                        }
                                      },
                                      "required": [
                                        "name",
                                        "radiusMeters"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "CircleRequestBody"
                                    },
                                    "polygon": {
                                      "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                      "properties": {
                                        "name": {
                                          "description": "The name of the polygon.",
                                          "example": "My Geofence Polygon",
                                          "type": "string"
                                        },
                                        "vertices": {
                                          "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                          "items": {
                                            "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                            "properties": {
                                              "latitude": {
                                                "description": "The latitude of a geofence vertex in decimal degrees.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "The longitude of a geofence vertex in decimal degrees.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              }
                                            },
                                            "required": [
                                              "latitude",
                                              "longitude"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "VertexRequestBody"
                                          },
                                          "type": "array"
                                        }
                                      },
                                      "required": [
                                        "name"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "PolygonRequestBody"
                                    },
                                    "tagIds": {
                                      "description": "All locations with selected tag will trigger.",
                                      "example": [
                                        "4815",
                                        "4815",
                                        "4815"
                                      ],
                                      "items": {
                                        "description": "Id of the tag.",
                                        "example": "4815",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "LocationObjectRequestBody"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "location",
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "InsideGeofenceTriggerDetailsObjectRequestBody"
                            },
                            "outOfRoute": {
                              "description": "Details specific to Out Of Route",
                              "properties": {
                                "maxOffRouteMeters": {
                                  "description": "The minimum distance in meters a vehicle has to be from its active route path to be considered out of its route.",
                                  "example": 100,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "maxOffRouteMeters",
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "OutOfRouteDetailsObjectRequestBody"
                            },
                            "outsideGeofence": {
                              "description": "Details specific to Outside Geofence",
                              "properties": {
                                "location": {
                                  "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                  "properties": {
                                    "addressIds": {
                                      "description": "All locations with selected address IDs will trigger.",
                                      "example": [
                                        "Enim deleniti.",
                                        "Ut repellat aut ea exercitationem ratione nulla.",
                                        "Facilis odit alias.",
                                        "Nostrum aut similique eius."
                                      ],
                                      "items": {
                                        "description": "Id of the address.",
                                        "example": "In ducimus adipisci in nesciunt.",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "addressTypes": {
                                      "description": "All locations with the selected address types will trigger.",
                                      "example": [
                                        "yard",
                                        "yard",
                                        "workforceSite"
                                      ],
                                      "items": {
                                        "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                        "enum": [
                                          "agricultureSource",
                                          "alertsOnly",
                                          "authorizedZone",
                                          "avoidanceZone",
                                          "industrialSite",
                                          "knownGPSJammingZone",
                                          "riskZone",
                                          "shortHaul",
                                          "unauthorizedZone",
                                          "undefined",
                                          "workforceSite",
                                          "yard"
                                        ],
                                        "example": "avoidanceZone",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "circle": {
                                      "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                      "properties": {
                                        "latitude": {
                                          "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 37.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "longitude": {
                                          "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 137.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "name": {
                                          "description": "The name of the cirlce.",
                                          "example": "My Geofence Cirlce",
                                          "type": "string"
                                        },
                                        "radiusMeters": {
                                          "description": "The radius of the circular geofence in meters.",
                                          "example": 23,
                                          "format": "int64",
                                          "type": "integer"
                                        }
                                      },
                                      "required": [
                                        "name",
                                        "radiusMeters"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "CircleRequestBody"
                                    },
                                    "polygon": {
                                      "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                      "properties": {
                                        "name": {
                                          "description": "The name of the polygon.",
                                          "example": "My Geofence Polygon",
                                          "type": "string"
                                        },
                                        "vertices": {
                                          "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                          "items": {
                                            "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                            "properties": {
                                              "latitude": {
                                                "description": "The latitude of a geofence vertex in decimal degrees.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "The longitude of a geofence vertex in decimal degrees.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              }
                                            },
                                            "required": [
                                              "latitude",
                                              "longitude"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "VertexRequestBody"
                                          },
                                          "type": "array"
                                        }
                                      },
                                      "required": [
                                        "name"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "PolygonRequestBody"
                                    },
                                    "tagIds": {
                                      "description": "All locations with selected tag will trigger.",
                                      "example": [
                                        "4815",
                                        "4815",
                                        "4815"
                                      ],
                                      "items": {
                                        "description": "Id of the tag.",
                                        "example": "4815",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "LocationObjectRequestBody"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "location",
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "OutsideGeofenceTriggerDetailsObjectRequestBody"
                            },
                            "panicButton": {
                              "description": "Details specific to Panic Button",
                              "properties": {
                                "isFilteringOutPowerLoss": {
                                  "description": "If true, only receive alerts when the panic button is pressed, otherwise receive alerts when the panic button is pressed or looses connection.",
                                  "example": true,
                                  "type": "boolean"
                                }
                              },
                              "required": [
                                "isFilteringOutPowerLoss"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "PanicButtonDetailsObjectRequestBody"
                            },
                            "reading": {
                              "description": "Details specific to reading based Trigger, readings can be discovered through the Readings API.",
                              "properties": {
                                "continuousThreshold": {
                                  "description": "Threshold to alert on if reading is continuous, either enum or continuous threshold may be set.",
                                  "properties": {
                                    "operation": {
                                      "description": "The operation to use when comparing the value to the threshold.  Valid values: `GREATER`, `INSIDE_RANGE`, `LESS`, `OUTSIDE_RANGE`",
                                      "enum": [
                                        "GREATER",
                                        "INSIDE_RANGE",
                                        "LESS",
                                        "OUTSIDE_RANGE"
                                      ],
                                      "example": "GREATER",
                                      "type": "string"
                                    },
                                    "threshold": {
                                      "description": "The lower threshold of criticality.",
                                      "example": 20,
                                      "format": "int64",
                                      "type": "integer"
                                    },
                                    "unit": {
                                      "description": "The unit of the threshold defined by reading type. If not provided base unit of the reading will be used.  Valid values: `ampere`, `bar`, `cad`, `celsius`, `chf`, `day`, `decimaldegrees`, `eur`, `fahrenheit`, `foot`, `gallon`, `gallonperkilogram`, `gallonsperhour`, `galpermi`, `gbp`, `gforce`, `gperliter`, `gperm`, `hertz`, `hour`, `imperialgallonperkilogram`, `impgallon`, `impgallonsperhour`, `impgalpermi`, `inch`, `kelvin`, `kgper100kmgaseousfuel`, `kgpergallon`, `kgperkm`, `kgperliter`, `kgpermi`, `kilogram`, `kilogramgaseousfuel`, `kilometer`, `kilopascal`, `kilowatthour`, `kmperhr`, `kmperl`, `kmperlgaseousfuel`, `lbpermi`, `liter`, `litergaseousfuel`, `literperkilogram`, `literpertonne`, `litersperhour`, `lper100km`, `lper100kmgaseousfuel`, `lperkm`, `lperm`, `meter`, `meterspersec`, `mile`, `milliknot`, `millisecond`, `millivolt`, `minute`, `mipergal`, `miperhr`, `miperimpgal`, `month`, `mpgusgalgaseousfuel`, `mpkggaseousfuel`, `mxn`, `percent`, `pound`, `poundsPerSquareInch`, `poundspergallon`, `poundsperliter`, `rpm`, `second`, `usd`, `usgallongaseousfuel`, `volt`, `voltAmpere`, `voltAmpereReactive`, `watt`, `watthour`, `week`",
                                      "enum": [
                                        "ampere",
                                        "bar",
                                        "cad",
                                        "celsius",
                                        "chf",
                                        "day",
                                        "decimaldegrees",
                                        "eur",
                                        "fahrenheit",
                                        "foot",
                                        "gallon",
                                        "gallonperkilogram",
                                        "gallonsperhour",
                                        "galpermi",
                                        "gbp",
                                        "gforce",
                                        "gperliter",
                                        "gperm",
                                        "hertz",
                                        "hour",
                                        "imperialgallonperkilogram",
                                        "impgallon",
                                        "impgallonsperhour",
                                        "impgalpermi",
                                        "inch",
                                        "kelvin",
                                        "kgper100kmgaseousfuel",
                                        "kgpergallon",
                                        "kgperkm",
                                        "kgperliter",
                                        "kgpermi",
                                        "kilogram",
                                        "kilogramgaseousfuel",
                                        "kilometer",
                                        "kilopascal",
                                        "kilowatthour",
                                        "kmperhr",
                                        "kmperl",
                                        "kmperlgaseousfuel",
                                        "lbpermi",
                                        "liter",
                                        "litergaseousfuel",
                                        "literperkilogram",
                                        "literpertonne",
                                        "litersperhour",
                                        "lper100km",
                                        "lper100kmgaseousfuel",
                                        "lperkm",
                                        "lperm",
                                        "meter",
                                        "meterspersec",
                                        "mile",
                                        "milliknot",
                                        "millisecond",
                                        "millivolt",
                                        "minute",
                                        "mipergal",
                                        "miperhr",
                                        "miperimpgal",
                                        "month",
                                        "mpgusgalgaseousfuel",
                                        "mpkggaseousfuel",
                                        "mxn",
                                        "percent",
                                        "pound",
                                        "poundsPerSquareInch",
                                        "poundspergallon",
                                        "poundsperliter",
                                        "rpm",
                                        "second",
                                        "usd",
                                        "usgallongaseousfuel",
                                        "volt",
                                        "voltAmpere",
                                        "voltAmpereReactive",
                                        "watt",
                                        "watthour",
                                        "week"
                                      ],
                                      "example": "celsius",
                                      "type": "string"
                                    },
                                    "upperThreshold": {
                                      "description": "The upper threshold of criticality. Required for RANGE operations.",
                                      "example": 30,
                                      "format": "int64",
                                      "type": "integer"
                                    }
                                  },
                                  "required": [
                                    "operation",
                                    "threshold"
                                  ],
                                  "type": "object",
                                  "x-readme-ref-name": "ReadingTriggerContinuousValueObjectRequestBody"
                                },
                                "entityType": {
                                  "description": "The type of the entity associated with the reading.",
                                  "example": "Asset",
                                  "type": "string"
                                },
                                "enumThreshold": {
                                  "description": "Enum value to alert on if reading is discrete, either enum or continuous threshold may be set.",
                                  "properties": {
                                    "number": {
                                      "description": "The numeric representation of the enum value.",
                                      "example": 2,
                                      "format": "int64",
                                      "type": "integer"
                                    },
                                    "symbol": {
                                      "description": "The symbol representation of the enum value.",
                                      "example": "HIGH",
                                      "type": "string"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "ReadingTriggerEnumValueObjectRequestBody"
                                },
                                "id": {
                                  "description": "The ID of the reading.",
                                  "example": "engineTemperature",
                                  "type": "string"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "entityType",
                                "id",
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "ReadingTriggerDetailsObjectRequestBody"
                            },
                            "routeStopEstimatedArrival": {
                              "description": "Details specific to Route Stop Estimated Arrival",
                              "properties": {
                                "alertBeforeArrivalMilliseconds": {
                                  "description": "Time threshold for when to send an alert. Sends an alert when the ETA is less than the threshold.",
                                  "example": 300000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "hasLiveShareLink": {
                                  "description": "If true, will include a live sharing link in the alert. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "isAlertOnRouteStopOnly": {
                                  "description": "If true, will only alert if the vehicle is en-route to the stop. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "location": {
                                  "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                  "properties": {
                                    "addressIds": {
                                      "description": "All locations with selected address IDs will trigger.",
                                      "example": [
                                        "Enim deleniti.",
                                        "Ut repellat aut ea exercitationem ratione nulla.",
                                        "Facilis odit alias.",
                                        "Nostrum aut similique eius."
                                      ],
                                      "items": {
                                        "description": "Id of the address.",
                                        "example": "In ducimus adipisci in nesciunt.",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "addressTypes": {
                                      "description": "All locations with the selected address types will trigger.",
                                      "example": [
                                        "yard",
                                        "yard",
                                        "workforceSite"
                                      ],
                                      "items": {
                                        "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                        "enum": [
                                          "agricultureSource",
                                          "alertsOnly",
                                          "authorizedZone",
                                          "avoidanceZone",
                                          "industrialSite",
                                          "knownGPSJammingZone",
                                          "riskZone",
                                          "shortHaul",
                                          "unauthorizedZone",
                                          "undefined",
                                          "workforceSite",
                                          "yard"
                                        ],
                                        "example": "avoidanceZone",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "circle": {
                                      "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                      "properties": {
                                        "latitude": {
                                          "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 37.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "longitude": {
                                          "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                          "example": 137.7749,
                                          "format": "double",
                                          "type": "number"
                                        },
                                        "name": {
                                          "description": "The name of the cirlce.",
                                          "example": "My Geofence Cirlce",
                                          "type": "string"
                                        },
                                        "radiusMeters": {
                                          "description": "The radius of the circular geofence in meters.",
                                          "example": 23,
                                          "format": "int64",
                                          "type": "integer"
                                        }
                                      },
                                      "required": [
                                        "name",
                                        "radiusMeters"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "CircleRequestBody"
                                    },
                                    "polygon": {
                                      "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                      "properties": {
                                        "name": {
                                          "description": "The name of the polygon.",
                                          "example": "My Geofence Polygon",
                                          "type": "string"
                                        },
                                        "vertices": {
                                          "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                          "items": {
                                            "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                            "properties": {
                                              "latitude": {
                                                "description": "The latitude of a geofence vertex in decimal degrees.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "The longitude of a geofence vertex in decimal degrees.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              }
                                            },
                                            "required": [
                                              "latitude",
                                              "longitude"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "VertexRequestBody"
                                          },
                                          "type": "array"
                                        }
                                      },
                                      "required": [
                                        "name"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "PolygonRequestBody"
                                    },
                                    "tagIds": {
                                      "description": "All locations with selected tag will trigger.",
                                      "example": [
                                        "4815",
                                        "4815",
                                        "4815"
                                      ],
                                      "items": {
                                        "description": "Id of the tag.",
                                        "example": "4815",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "LocationObjectRequestBody"
                                }
                              },
                              "required": [
                                "alertBeforeArrivalMilliseconds",
                                "location"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "RouteStopEstimatedArrivalDetailsObjectRequestBody"
                            },
                            "safetyBehavior": {
                              "description": "Details specific to Safety Behavior",
                              "properties": {
                                "behaviorCount": {
                                  "description": "Trigger when behavior count meets the specified condition.",
                                  "properties": {
                                    "comparison": {
                                      "description": "The comparison to use when comparing the value to the threshold.  Valid values: `EQUAL_TO`, `GREATER_THAN`, `GREATER_THAN_OR_EQUAL_TO`, `LESS_THAN`, `LESS_THAN_OR_EQUAL_TO`",
                                      "enum": [
                                        "EQUAL_TO",
                                        "GREATER_THAN",
                                        "GREATER_THAN_OR_EQUAL_TO",
                                        "LESS_THAN",
                                        "LESS_THAN_OR_EQUAL_TO"
                                      ],
                                      "example": "EQUAL_TO",
                                      "type": "string"
                                    },
                                    "numBehaviors": {
                                      "description": "The number of behaviors to compare to.",
                                      "example": 10,
                                      "minimum": 0,
                                      "type": "integer"
                                    },
                                    "numDays": {
                                      "description": "The number of days to compare to.",
                                      "example": 30,
                                      "maximum": 90,
                                      "minimum": 1,
                                      "type": "integer"
                                    }
                                  },
                                  "required": [
                                    "comparison",
                                    "numBehaviors",
                                    "numDays"
                                  ],
                                  "type": "object",
                                  "x-readme-ref-name": "BehaviorCountDetailsRequestBody"
                                },
                                "behaviors": {
                                  "description": "On which safety behaviors to trigger on.",
                                  "example": [
                                    "Crash",
                                    "GenericDistraction"
                                  ],
                                  "items": {
                                    "description": "The type of safety behavior.  Valid values: `Acceleration`, `AggressiveDriving`, `BluetoothHeadset`, `Braking`, `ContextConstructionOrWorkZone`, `ContextSnowyOrIcy`, `ContextVulnerableRoadUser`, `ContextWet`, `Crash`, `CustomerCustomEvent1`, `CustomerCustomEvent10`, `CustomerCustomEvent2`, `CustomerCustomEvent3`, `CustomerCustomEvent4`, `CustomerCustomEvent5`, `CustomerCustomEvent6`, `CustomerCustomEvent7`, `CustomerCustomEvent8`, `CustomerCustomEvent9`, `DefensiveDriving`, `DidNotYield`, `Drinking`, `Drowsy`, `Eating`, `EatingDrinking`, `EdgeDistractedDriving`, `EdgeRailroadCrossingViolation`, `FollowingDistance`, `FollowingDistanceModerate`, `FollowingDistanceSevere`, `ForwardCollisionWarning`, `GenericDistraction`, `GenericTailgating`, `HarshTurn`, `HeavySpeeding`, `HighSpeedSuddenDisconnect`, `HosViolation`, `Idling`, `Invalid`, `LaneDeparture`, `LateResponse`, `LeftTurn`, `LightSpeeding`, `MaxSpeed`, `MobileUsage`, `ModerateSpeeding`, `NearCollison`, `NearPedestrianCollision`, `NoSeatbelt`, `ObstructedCamera`, `OtherViolation`, `Passenger`, `PolicyViolationMask`, `ProtectiveEquipment`, `RanRedLight`, `Reversing`, `RollingStop`, `RolloverProtection`, `SamsaraCustomEvent1`, `SamsaraCustomEvent10`, `SamsaraCustomEvent2`, `SamsaraCustomEvent3`, `SamsaraCustomEvent4`, `SamsaraCustomEvent5`, `SamsaraCustomEvent6`, `SamsaraCustomEvent7`, `SamsaraCustomEvent8`, `SamsaraCustomEvent9`, `SevereSpeeding`, `Smoking`, `Speeding`, `UTurn`, `UnsafeManeuver`, `UnsafeParking`, `VehicleInBlindSpotWarning`, `VulnerableRoadUserCollisionWarning`, `YawControl`",
                                    "enum": [
                                      "Acceleration",
                                      "AggressiveDriving",
                                      "BluetoothHeadset",
                                      "Braking",
                                      "ContextConstructionOrWorkZone",
                                      "ContextSnowyOrIcy",
                                      "ContextVulnerableRoadUser",
                                      "ContextWet",
                                      "Crash",
                                      "CustomerCustomEvent1",
                                      "CustomerCustomEvent10",
                                      "CustomerCustomEvent2",
                                      "CustomerCustomEvent3",
                                      "CustomerCustomEvent4",
                                      "CustomerCustomEvent5",
                                      "CustomerCustomEvent6",
                                      "CustomerCustomEvent7",
                                      "CustomerCustomEvent8",
                                      "CustomerCustomEvent9",
                                      "DefensiveDriving",
                                      "DidNotYield",
                                      "Drinking",
                                      "Drowsy",
                                      "Eating",
                                      "EatingDrinking",
                                      "EdgeDistractedDriving",
                                      "EdgeRailroadCrossingViolation",
                                      "FollowingDistance",
                                      "FollowingDistanceModerate",
                                      "FollowingDistanceSevere",
                                      "ForwardCollisionWarning",
                                      "GenericDistraction",
                                      "GenericTailgating",
                                      "HarshTurn",
                                      "HeavySpeeding",
                                      "HighSpeedSuddenDisconnect",
                                      "HosViolation",
                                      "Idling",
                                      "Invalid",
                                      "LaneDeparture",
                                      "LateResponse",
                                      "LeftTurn",
                                      "LightSpeeding",
                                      "MaxSpeed",
                                      "MobileUsage",
                                      "ModerateSpeeding",
                                      "NearCollison",
                                      "NearPedestrianCollision",
                                      "NoSeatbelt",
                                      "ObstructedCamera",
                                      "OtherViolation",
                                      "Passenger",
                                      "PolicyViolationMask",
                                      "ProtectiveEquipment",
                                      "RanRedLight",
                                      "Reversing",
                                      "RollingStop",
                                      "RolloverProtection",
                                      "SamsaraCustomEvent1",
                                      "SamsaraCustomEvent10",
                                      "SamsaraCustomEvent2",
                                      "SamsaraCustomEvent3",
                                      "SamsaraCustomEvent4",
                                      "SamsaraCustomEvent5",
                                      "SamsaraCustomEvent6",
                                      "SamsaraCustomEvent7",
                                      "SamsaraCustomEvent8",
                                      "SamsaraCustomEvent9",
                                      "SevereSpeeding",
                                      "Smoking",
                                      "Speeding",
                                      "UTurn",
                                      "UnsafeManeuver",
                                      "UnsafeParking",
                                      "VehicleInBlindSpotWarning",
                                      "VulnerableRoadUserCollisionWarning",
                                      "YawControl"
                                    ],
                                    "example": "RanRedLight",
                                    "type": "string"
                                  },
                                  "type": "array"
                                },
                                "drivers": {
                                  "description": "Trigger when driver or tag IDs meet the specified condition.",
                                  "properties": {
                                    "driverIds": {
                                      "description": "On which driver IDs to trigger on.",
                                      "example": [
                                        "12434",
                                        "12434"
                                      ],
                                      "items": {
                                        "description": "ID of the driver.",
                                        "example": "12434",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    },
                                    "tagIds": {
                                      "description": "On which tag IDs to trigger on.",
                                      "example": [
                                        "12434",
                                        "12434",
                                        "12434"
                                      ],
                                      "items": {
                                        "description": "ID of the tag.",
                                        "example": "12434",
                                        "type": "string"
                                      },
                                      "type": "array"
                                    }
                                  },
                                  "type": "object",
                                  "x-readme-ref-name": "DriverOrTagIdsDetailsRequestBody"
                                },
                                "safetyScore": {
                                  "description": "Trigger when safety score meets the specified condition.",
                                  "properties": {
                                    "comparison": {
                                      "description": "The comparison to use when comparing the value to the threshold.  Valid values: `EQUAL_TO`, `GREATER_THAN`, `GREATER_THAN_OR_EQUAL_TO`, `LESS_THAN`, `LESS_THAN_OR_EQUAL_TO`",
                                      "enum": [
                                        "EQUAL_TO",
                                        "GREATER_THAN",
                                        "GREATER_THAN_OR_EQUAL_TO",
                                        "LESS_THAN",
                                        "LESS_THAN_OR_EQUAL_TO"
                                      ],
                                      "example": "EQUAL_TO",
                                      "type": "string"
                                    },
                                    "score": {
                                      "description": "The score to compare to.",
                                      "example": 60,
                                      "maximum": 100,
                                      "minimum": 0,
                                      "type": "integer"
                                    }
                                  },
                                  "required": [
                                    "comparison",
                                    "score"
                                  ],
                                  "type": "object",
                                  "x-readme-ref-name": "SafetyScoreDetailsRequestBody"
                                },
                                "severities": {
                                  "description": "On which event severity to trigger on.",
                                  "example": [
                                    "high",
                                    "low",
                                    "medium"
                                  ],
                                  "items": {
                                    "description": "The severity of the event.  Valid values: `low`, `medium`, `high`",
                                    "enum": [
                                      "low",
                                      "medium",
                                      "high"
                                    ],
                                    "example": "medium",
                                    "type": "string"
                                  },
                                  "type": "array"
                                },
                                "statuses": {
                                  "description": "On which event status to trigger on.",
                                  "example": [
                                    "NEEDS_RECOGNITION",
                                    "NEEDS_COACHING"
                                  ],
                                  "items": {
                                    "description": "The status of the event.  Valid values: `NEEDS_COACHING`, `NEEDS_RECOGNITION`, `NEEDS_REVIEW`, `RECOGNIZED`, `REVIEWED`",
                                    "enum": [
                                      "NEEDS_COACHING",
                                      "NEEDS_RECOGNITION",
                                      "NEEDS_REVIEW",
                                      "RECOGNIZED",
                                      "REVIEWED"
                                    ],
                                    "example": "NEEDS_RECOGNITION",
                                    "type": "string"
                                  },
                                  "type": "array"
                                }
                              },
                              "required": [
                                "behaviors"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "SafetyBehaviorTriggerDetailsObjectRequestBody"
                            },
                            "scheduledMaintenance": {
                              "description": "Details specific to Scheduled Maintenance by Date",
                              "properties": {
                                "dueInDays": {
                                  "description": "Alert when maintenance is due in the specified number of days.",
                                  "example": 10,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "scheduleId": {
                                  "description": "The id of the maintenance schedule.",
                                  "example": "123",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "dueInDays",
                                "scheduleId"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "ScheduledMaintenanceTriggerDetailsObjectRequestBody"
                            },
                            "scheduledMaintenanceByEngineHours": {
                              "description": "Details specific to Scheduled Maintenance By Engine Hours",
                              "properties": {
                                "dueInHours": {
                                  "description": "Alert when maintenance is due in the specified number of hours.",
                                  "example": 5000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "scheduleId": {
                                  "description": "The id of the maintenance schedule.",
                                  "example": "123",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "dueInHours",
                                "scheduleId"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "ScheduledMaintenanceByEngineHoursDetailsObjectRequestBody"
                            },
                            "scheduledMaintenanceOdometer": {
                              "description": "Details specific to Scheduled Maintenance by Odometer",
                              "properties": {
                                "dueInMeters": {
                                  "description": "Alert when vehicle odometer has this many meters left until maintenance is due.",
                                  "example": 5000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "scheduleId": {
                                  "description": "The id of the maintenance schedule.",
                                  "example": "123",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "dueInMeters",
                                "scheduleId"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "ScheduledMaintenanceOdometerTriggerDetailsObjectRequestBody"
                            },
                            "speed": {
                              "description": "Details specific to Speed",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "operation": {
                                  "description": "How to evaluate the threshold.  Valid values: `GREATER`, `LESS`",
                                  "enum": [
                                    "GREATER",
                                    "LESS"
                                  ],
                                  "example": "GREATER",
                                  "type": "string"
                                },
                                "speedKilometersPerHour": {
                                  "description": "The speed threshold value.",
                                  "example": 120,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds",
                                "operation",
                                "speedKilometersPerHour"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "SpeedTriggerDetailsObjectRequestBody"
                            },
                            "suddenFuelLevelDrop": {
                              "description": "Details specific to Sudden Fuel Level Drop",
                              "properties": {
                                "minFuelLevelChangeInPercents": {
                                  "description": "The minimum fuel level change in percents to trigger on. Need to be between 5 to 100.",
                                  "example": 6,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minFuelLevelChangeInPercents"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "SuddenFuelLevelDropTriggerDetailsObjectRequestBody"
                            },
                            "suddenFuelLevelRise": {
                              "description": "Details specific to Sudden Fuel Level Rise",
                              "properties": {
                                "minFuelLevelChangeInPercents": {
                                  "description": "The minimum fuel level change in percents to trigger on. Need to be between 5 to 100.",
                                  "example": 6,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minFuelLevelChangeInPercents"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "SuddenFuelLevelRiseTriggerDetailsObjectRequestBody"
                            },
                            "tireFaultCode": {
                              "description": "Details specific to Tire Fault Code. At least one fault code or fault code group must be selected.",
                              "properties": {
                                "hasCautionaryTireFaultCodes": {
                                  "description": "If true then alert over pressure, under pressure, across axle fault, or leak detected fault codes. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "hasCriticalTireFaultCodes": {
                                  "description": "If true then alert over temperature or extreme pressure over or under fault codes. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "manufacturer": {
                                  "description": "The tire manufacturer.  Valid values: `MANUFACTURER_BENDIX`, `MANUFACTURER_CONTINENTAL`, `MANUFACTURER_DORAN`, `MANUFACTURER_HENDRICKSON`, `MANUFACTURER_INVALID`, `MANUFACTURER_PRESSURE_PRO`, `MANUFACTURER_UNIVERSAL_J1939`, `MANUFACTURER_UNIVERSAL_R141`",
                                  "enum": [
                                    "MANUFACTURER_BENDIX",
                                    "MANUFACTURER_CONTINENTAL",
                                    "MANUFACTURER_DORAN",
                                    "MANUFACTURER_HENDRICKSON",
                                    "MANUFACTURER_INVALID",
                                    "MANUFACTURER_PRESSURE_PRO",
                                    "MANUFACTURER_UNIVERSAL_J1939",
                                    "MANUFACTURER_UNIVERSAL_R141"
                                  ],
                                  "example": "MANUFACTURER_BENDIX",
                                  "type": "string"
                                },
                                "specificTireFaultCodes": {
                                  "description": "The list of specific tire fault codes to be alerted on.",
                                  "example": [
                                    "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                    "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                    "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                    "TIRE_ALERT_ACROSS_AXLE_FAULT"
                                  ],
                                  "items": {
                                    "description": "The specific tire fault codes.  Valid values: `TIRE_ALERT_ACROSS_AXLE_FAULT`, `TIRE_ALERT_EXTREME_OVER_PRESSURE`, `TIRE_ALERT_EXTREME_UNDER_PRESSURE`, `TIRE_ALERT_FLAT_SPOT`, `TIRE_ALERT_IMBALANCE`, `TIRE_ALERT_INVALID`, `TIRE_ALERT_LEAK_DETECTED`, `TIRE_ALERT_OVER_PRESSURE`, `TIRE_ALERT_OVER_TEMPERATURE`, `TIRE_ALERT_SENSOR_DEFECT`, `TIRE_ALERT_SENSOR_LOOSE_OR_FLIPPED`, `TIRE_ALERT_SENSOR_LOW_BATTERY`, `TIRE_ALERT_SENSOR_MISSING`, `TIRE_ALERT_UNDER_PRESSURE`",
                                    "enum": [
                                      "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                      "TIRE_ALERT_EXTREME_OVER_PRESSURE",
                                      "TIRE_ALERT_EXTREME_UNDER_PRESSURE",
                                      "TIRE_ALERT_FLAT_SPOT",
                                      "TIRE_ALERT_IMBALANCE",
                                      "TIRE_ALERT_INVALID",
                                      "TIRE_ALERT_LEAK_DETECTED",
                                      "TIRE_ALERT_OVER_PRESSURE",
                                      "TIRE_ALERT_OVER_TEMPERATURE",
                                      "TIRE_ALERT_SENSOR_DEFECT",
                                      "TIRE_ALERT_SENSOR_LOOSE_OR_FLIPPED",
                                      "TIRE_ALERT_SENSOR_LOW_BATTERY",
                                      "TIRE_ALERT_SENSOR_MISSING",
                                      "TIRE_ALERT_UNDER_PRESSURE"
                                    ],
                                    "example": "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                    "type": "string"
                                  },
                                  "type": "array"
                                }
                              },
                              "required": [
                                "manufacturer"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "TireFaultCodeDetailsObjectRequestBody"
                            },
                            "trainingAssignmentNearDueDate": {
                              "description": "Details specific to Training Assignment Near Due Date",
                              "properties": {
                                "assignmentGroups": {
                                  "description": "The assignment groups the trigger is configured for.",
                                  "items": {
                                    "description": "An assignment group of a specific course or a category can be selected for an alert.",
                                    "properties": {
                                      "assignmentGroupType": {
                                        "description": "Assignment group type.  Valid values: `CATEGORY`, `COURSE`",
                                        "enum": [
                                          "CATEGORY",
                                          "COURSE"
                                        ],
                                        "example": "CATEGORY",
                                        "type": "string"
                                      },
                                      "assignmentGroupUuid": {
                                        "description": "The unique ID of the assignment group.",
                                        "format": "uuid",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "assignmentGroupType",
                                      "assignmentGroupUuid"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "TrainingAssignmentNearDueDateTriggerAssignmentGroupObjectRequestBody"
                                  },
                                  "type": "array"
                                },
                                "conditionUnits": {
                                  "description": "Whether the trigger is configured in days or weeks.  Valid values: `DAYS`, `WEEKS`",
                                  "enum": [
                                    "DAYS",
                                    "WEEKS"
                                  ],
                                  "example": "DAYS",
                                  "type": "string"
                                },
                                "conditionValue": {
                                  "description": "The number of days or weeks near the due date to trigger on.",
                                  "example": 1,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "timezone": {
                                  "description": "The timezone that the alert will be set up in.",
                                  "example": "America/Los_Angeles",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "conditionUnits",
                                "conditionValue",
                                "timezone"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "TrainingAssignmentNearDueDateTriggerDetailsObjectRequestBody"
                            },
                            "unassignedDriving": {
                              "description": "Details specific to Unassigned Driving",
                              "properties": {
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                }
                              },
                              "required": [
                                "minDurationMilliseconds"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "UnassignedDrivingTriggerDetailsObjectRequestBody"
                            },
                            "vehicleBatteryVoltage": {
                              "description": "Details specific to Vehicle Battery Voltage",
                              "properties": {
                                "batteryVolts": {
                                  "description": "The battery volt threshold value.",
                                  "example": 100,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "operation": {
                                  "description": "How to evaluate the threshold.  Valid values: `GREATER`, `LESS`",
                                  "enum": [
                                    "GREATER",
                                    "LESS"
                                  ],
                                  "example": "GREATER",
                                  "type": "string"
                                }
                              },
                              "required": [
                                "batteryVolts",
                                "minDurationMilliseconds",
                                "operation"
                              ],
                              "type": "object",
                              "x-readme-ref-name": "VehicleBatterVoltageDetailsObjectRequestBody"
                            },
                            "vehicleFaultCode": {
                              "description": "Details specific to Vehicle Fault Code. At least one fault code or fault code group must be selected.",
                              "properties": {
                                "hasAnyAmberWarningLampCodes": {
                                  "description": "If true then alert on codes for less serious errors that do not warrant stopping. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "hasAnyFaultCodes": {
                                  "description": "If true this means that any code is alertable. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "hasAnyMalfunctionIndicatorLampCodes": {
                                  "description": "If true then alert on emission-related codes. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "hasAnyProtectionLampCodes": {
                                  "description": "If true then alert on codes for non-electric vehicle parts. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "hasAnyRedStopLampCodes": {
                                  "description": "If true then alert when the vehicle warrants stopping. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "hasAnyTrailerAbsLampCodes": {
                                  "description": "If true then alert when the ABS light is on. Defaults to false.",
                                  "example": true,
                                  "type": "boolean"
                                },
                                "minDurationMilliseconds": {
                                  "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                  "example": 600000,
                                  "format": "int64",
                                  "type": "integer"
                                },
                                "specificFaultCodes": {
                                  "description": "The list of specific fault codes to be alerted on.",
                                  "items": {
                                    "description": "A specific vehicle fault code.",
                                    "properties": {
                                      "faultCode": {
                                        "description": "The specific fault code name.",
                                        "example": "1067",
                                        "type": "string"
                                      },
                                      "type": {
                                        "description": "The specific fault code type.  Valid values: `INVALID_FAULT_CODE_TYPE`, `J1939_DTC`, `J1939_SPN`, `PASSENGER_DTC`",
                                        "enum": [
                                          "INVALID_FAULT_CODE_TYPE",
                                          "J1939_DTC",
                                          "J1939_SPN",
                                          "PASSENGER_DTC"
                                        ],
                                        "example": "J1939_SPN",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "faultCode",
                                      "type"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "SpecificVehicleFaultCodeObjectRequestBody"
                                  },
                                  "type": "array"
                                }
                              },
                              "type": "object",
                              "x-readme-ref-name": "VehicleFaultCodeDetailsObjectRequestBody"
                            }
                          },
                          "type": "object",
                          "x-readme-ref-name": "TriggerParamsObjectRequestBody"
                        },
                        "triggerTypeId": {
                          "description": "The id of the trigger type. Reference the following list for the ids:\n\nAmbient Temperature = 1003\nAsset Reading = 1062\nDVIR Submitted for Asset = 5005\nDriver Recorded = 5027\nSudden Fuel Level Rise = 5034\nSudden Fuel Level Drop = 5035\nTraining Assignment Due Soon = 8003\nTraining Assignment Past Due = 8004\nVehicle Speed = 1000\nFuel Level (Percentage) = 1005\nVehicle DEF Level (Percentage) = 1006\nVehicle Battery = 1007\nGateway Unplugged = 1009\nDashcam Disconnected = 1012\nCamera Connector Disconnected = 1046\nAsset starts moving = 1013\nInside Geofence = 1014\nOutside Geofence = 1020\nUnassigned Driving = 1016\nDriver HOS Violation = 1018\nVehicle Engine Idle = 1019\nAsset Engine On = 1021\nAsset Engine Off = 1022\nHarsh Event = 1023\nScheduled Maintenance = 1024\nScheduled Maintenance by Odometer = 1025\nScheduled Maintenance by Engine Hours = 1026\nOut of Route = 1027\nGPS Signal Loss = 1032\nCell Signal Loss = 1033\nFault Code = 1029\nTire Faults = 1043\nGateway Disconnected = 1030\nPanic Button = 1034\nTampering Detected = 1045\nIf vehicle is severely speeding (as defined by your organization) = 5022\nDriver Document Submitted = 5009\nDriver App Sign In = 5012\nDriver App Sign Out = 5013\nGeofence Entry = 5016\nGeofence Exit = 5017\nRoute Stop ETA Alert = 5018\nA safety event occurred with a driver assigned = 5033\nA safety event occurred = 5039\nScheduled Date And Time = 8001\n",
                          "example": 1000,
                          "format": "int32",
                          "type": "integer"
                        }
                      },
                      "required": [
                        "triggerTypeId"
                      ],
                      "type": "object",
                      "x-readme-ref-name": "WorkflowTriggerObjectRequestBody"
                    },
                    "type": "array"
                  }
                },
                "required": [
                  "id"
                ],
                "type": "object",
                "x-readme-ref-name": "AlertsPatchConfigurationsRequestBody"
              }
            }
          },
          "required": true
        },
        "responses": {
          "200": {
            "content": {
              "application/json": {
                "schema": {
                  "properties": {
                    "data": {
                      "description": "The configuration of a alert.",
                      "properties": {
                        "actions": {
                          "description": "An array of actions.",
                          "items": {
                            "description": "Action to take.",
                            "properties": {
                              "actionParams": {
                                "description": "The action type specific details. Set webhookIds for Slack or Webhook actions. Set recipients for Notifications. Set driverAppNotification for Driver App Push. Other action types don't need to set a param.",
                                "properties": {
                                  "driverAppNotification": {
                                    "description": "Driver app notification settings",
                                    "properties": {
                                      "inAppNotificationOptions": {
                                        "description": "Options for in-app notifications",
                                        "properties": {
                                          "canDictateAlertTitle": {
                                            "default": false,
                                            "description": "Whether the alert will dictate the title of the alert. Both canDictateAlertTitle and canPlayAlertSound should be enabled or disabled together.",
                                            "example": false,
                                            "type": "boolean"
                                          },
                                          "canPlayAlertSound": {
                                            "default": false,
                                            "description": "Whether the alert will play a sound. Both canDictateAlertTitle and canPlayAlertSound should be enabled or disabled together.",
                                            "example": false,
                                            "type": "boolean"
                                          },
                                          "customText": {
                                            "description": "Custom text to display in the notification (320 character max).",
                                            "example": "Custom text",
                                            "maxLength": 320,
                                            "type": "string"
                                          },
                                          "isEnabled": {
                                            "default": true,
                                            "description": "Whether in-app notifications are enabled.",
                                            "example": true,
                                            "type": "boolean"
                                          }
                                        },
                                        "required": [
                                          "isEnabled"
                                        ],
                                        "type": "object",
                                        "x-readme-ref-name": "InAppNotificationOptionsObjectResponseBody"
                                      },
                                      "pushNotificationOptions": {
                                        "description": "Options for push notifications",
                                        "properties": {
                                          "isEnabled": {
                                            "default": true,
                                            "description": "Whether push notifications are enabled.",
                                            "example": true,
                                            "type": "boolean"
                                          }
                                        },
                                        "required": [
                                          "isEnabled"
                                        ],
                                        "type": "object",
                                        "x-readme-ref-name": "PushNotificationOptionsObjectResponseBody"
                                      }
                                    },
                                    "type": "object",
                                    "x-readme-ref-name": "DriverAppNotificationObjectResponseBody"
                                  },
                                  "recipients": {
                                    "description": "Recipient of the action.",
                                    "items": {
                                      "description": "Recipient of an Action. One of userId contactId or roleId needs to be set.",
                                      "properties": {
                                        "contactId": {
                                          "description": "The ID of the contact.",
                                          "example": "1234",
                                          "type": "string"
                                        },
                                        "notificationTypes": {
                                          "description": "How the user/contact/role should be notified.",
                                          "example": [
                                            "push",
                                            "push",
                                            "push",
                                            "email"
                                          ],
                                          "items": {
                                            "description": "The type of notification.  Valid values: `push`, `sms`, `email`",
                                            "enum": [
                                              "push",
                                              "sms",
                                              "email"
                                            ],
                                            "example": "sms",
                                            "type": "string"
                                          },
                                          "type": "array"
                                        },
                                        "roleId": {
                                          "description": "The ID of the role.",
                                          "example": "67004a16-be3c-4ef6-a51b-1c45a2c27a92",
                                          "type": "string"
                                        },
                                        "type": {
                                          "description": "The type of recipients  Valid values: `user`, `contact`, `role`",
                                          "enum": [
                                            "user",
                                            "contact",
                                            "role"
                                          ],
                                          "example": "user",
                                          "type": "string"
                                        },
                                        "userId": {
                                          "description": "The ID of the user.",
                                          "example": "1234",
                                          "type": "string"
                                        }
                                      },
                                      "required": [
                                        "type"
                                      ],
                                      "type": "object",
                                      "x-readme-ref-name": "RecipientObjectResponseBody"
                                    },
                                    "type": "array"
                                  },
                                  "webhooks": {
                                    "description": "The webhook configuration for an Action.",
                                    "properties": {
                                      "payloadType": {
                                        "default": "enriched",
                                        "description": "This determines the alert webhook payload type to use. Learn more: https://developers.samsara.com/docs/webhook-reference.  Valid values: `legacy`, `enriched`",
                                        "enum": [
                                          "legacy",
                                          "enriched"
                                        ],
                                        "example": "enriched",
                                        "type": "string"
                                      },
                                      "webhookIds": {
                                        "description": "The webhook IDs.",
                                        "example": [
                                          "123",
                                          "123",
                                          "123"
                                        ],
                                        "items": {
                                          "description": "The ID of the webhook. This will appear in both Samsara’s cloud dashboard and the API. This is system generated.",
                                          "example": "123",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "required": [
                                      "webhookIds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "WebhookParamsObjectResponseBody"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "ActionParamsObjectResponseBody"
                              },
                              "actionTypeId": {
                                "description": "The id of the of the action type. Reference the following list for the ids:\nThe following action types are in Beta:\nDriver App Push = 5\nThe following action types are Stable:\nNotification (Email, Text, Samsara Fleet Push) = 1\nDashboard Notification = 3\nWebhook = 4\nSlack = 6\n",
                                "example": 1,
                                "format": "int32",
                                "type": "integer"
                              }
                            },
                            "required": [
                              "actionTypeId"
                            ],
                            "type": "object",
                            "x-readme-ref-name": "ActionObjectResponseBody"
                          },
                          "type": "array"
                        },
                        "createdAtTime": {
                          "description": "The time the configuration was created in RFC 3339 format.",
                          "example": "2019-06-13T19:08:25Z",
                          "type": "string"
                        },
                        "externalIds": {
                          "additionalProperties": {
                            "type": "string"
                          },
                          "description": "A map of external ids",
                          "type": "object"
                        },
                        "id": {
                          "description": "The unqiue Samsara id of the alert configuration.",
                          "example": "e1c5dffc-c7b7-47b0-a778-6a65de638abf",
                          "type": "string"
                        },
                        "isEnabled": {
                          "default": true,
                          "description": "Whether the alert is enabled or not.",
                          "example": true,
                          "type": "boolean"
                        },
                        "lastModifiedAtTime": {
                          "description": "The time the configuration was last modified in RFC 3339 format.",
                          "example": "2019-06-13T19:08:25Z",
                          "type": "string"
                        },
                        "name": {
                          "description": "The custom name of the configuration.",
                          "example": "My Harsh Event Alert",
                          "type": "string"
                        },
                        "operationalSettings": {
                          "description": "Settings on when the alert should be operational.",
                          "properties": {
                            "timeRangeType": {
                              "description": "The type of time ranges.  Valid values: `activeBetween`, `inactiveBetween`",
                              "enum": [
                                "activeBetween",
                                "inactiveBetween"
                              ],
                              "example": "activeBetween",
                              "type": "string"
                            },
                            "timeRanges": {
                              "description": "The time ranges this alert applies to.",
                              "items": {
                                "description": "A daily time range. If start time of day is greater than end time of day, then the time range applies overnight from the specified day of week into the following day.",
                                "properties": {
                                  "daysOfWeek": {
                                    "description": "Which days this timezone applies to.",
                                    "example": [
                                      "TUESDAY",
                                      "SUNDAY",
                                      "TUESDAY"
                                    ],
                                    "items": {
                                      "description": "The day of the week.  Valid values: `FRIDAY`, `MONDAY`, `SATURDAY`, `SUNDAY`, `THURSDAY`, `TUESDAY`, `WEDNESDAY`",
                                      "enum": [
                                        "FRIDAY",
                                        "MONDAY",
                                        "SATURDAY",
                                        "SUNDAY",
                                        "THURSDAY",
                                        "TUESDAY",
                                        "WEDNESDAY"
                                      ],
                                      "example": "THURSDAY",
                                      "type": "string"
                                    },
                                    "type": "array"
                                  },
                                  "endTime": {
                                    "description": "The time of day at which the time range starts. In 24 hour kitchen clock format.",
                                    "example": "20:00",
                                    "type": "string"
                                  },
                                  "startTime": {
                                    "description": "The time of day at which the time range starts. In 24 hour kitchen clock format.",
                                    "example": "11:00",
                                    "type": "string"
                                  },
                                  "timezone": {
                                    "description": "The timezone of the time range uses [IANA timezone database](https://www.iana.org/time-zones) keys (e.g. `America/Los_Angeles`, `America/New_York`, `Europe/London`, etc.). You can find a mapping of common timezone formats to IANA timezone keys [here](https://unicode.org/cldr/charts/latest/supplemental/zone_tzid.html).",
                                    "example": "America/Los_Angeles",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "daysOfWeek",
                                  "endTime",
                                  "startTime",
                                  "timezone"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "TimeRangeObjectResponseBody"
                              },
                              "type": "array"
                            }
                          },
                          "required": [
                            "timeRangeType",
                            "timeRanges"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "OperationalSettingsObjectResponseBody"
                        },
                        "scope": {
                          "description": "What the triggers are scoped to. These are the objects this alert applies to.",
                          "properties": {
                            "all": {
                              "description": "Whether it applies to all applicable objects.",
                              "example": true,
                              "type": "boolean"
                            },
                            "assets": {
                              "description": "The assets these triggers are scoped to.",
                              "items": {
                                "description": "Vehicle, trailer or other equipment to be tracked.",
                                "properties": {
                                  "assetId": {
                                    "description": "ID of the asset.",
                                    "example": "12443",
                                    "type": "string"
                                  },
                                  "assetType": {
                                    "default": "uncategorized",
                                    "description": "The operational context in which the asset interacts with the Samsara system. Examples: Vehicle (eg: truck, bus...), Trailer (eg: dry van, reefer, flatbed...), Powered Equipment (eg: dozer, crane...), Unpowered Equipment (eg: container, dumpster...), or Uncategorized.  Valid values: `uncategorized`, `trailer`, `equipment`, `unpowered`, `vehicle`",
                                    "enum": [
                                      "uncategorized",
                                      "trailer",
                                      "equipment",
                                      "unpowered",
                                      "vehicle"
                                    ],
                                    "example": "trailer",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "assetId",
                                  "assetType"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "TinyAssetObjectResponseBody"
                              },
                              "type": "array"
                            },
                            "drivers": {
                              "description": "The drivers these triggers are scoped to.",
                              "items": {
                                "description": "The driver of a vehicle.",
                                "properties": {
                                  "driverId": {
                                    "description": "ID of the driver.",
                                    "example": "12434",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "driverId"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "TinyDriverObjectResponseBody"
                              },
                              "type": "array"
                            },
                            "tags": {
                              "description": "The tags these triggers are scoped to.",
                              "items": {
                                "description": "A minified tag object",
                                "properties": {
                                  "id": {
                                    "description": "ID of the tag",
                                    "example": "3914",
                                    "type": "string"
                                  },
                                  "name": {
                                    "description": "Name of the tag.",
                                    "example": "East Coast",
                                    "type": "string"
                                  },
                                  "parentTagId": {
                                    "description": "If this tag is part a hierarchical tag tree, this is the ID of the parent tag, otherwise this will be omitted.",
                                    "example": "4815",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "id",
                                  "name"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "GoaTagTinyResponseResponseBody"
                              },
                              "type": "array"
                            },
                            "widgets": {
                              "description": "The widgets these triggers are scoped to.",
                              "items": {
                                "description": "Widget to be tracked.",
                                "properties": {
                                  "widgetId": {
                                    "description": "ID of the widget.",
                                    "example": "12434",
                                    "type": "string"
                                  }
                                },
                                "required": [
                                  "widgetId"
                                ],
                                "type": "object",
                                "x-readme-ref-name": "TinyWidgetObjectResponseBody"
                              },
                              "type": "array"
                            }
                          },
                          "required": [
                            "all"
                          ],
                          "type": "object",
                          "x-readme-ref-name": "ScopeObjectResponseBody"
                        },
                        "triggers": {
                          "description": "An array of triggers.",
                          "items": {
                            "description": "The trigger of an alert.",
                            "properties": {
                              "triggerParams": {
                                "description": "The trigger type specific details. Only the field that corresponds to the trigger type is filled in.",
                                "properties": {
                                  "ambientTemperature": {
                                    "description": "Details specific to Ambient Temperature.",
                                    "properties": {
                                      "cargoIsFull": {
                                        "description": "Whether the cargo is full.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "doorsAreClosed": {
                                        "description": "Whether the doors are closed.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "operation": {
                                        "description": "How to evaluate the threshold.  Valid values: `GREATER`, `INSIDE_RANGE`, `LESS`, `OUTSIDE_RANGE`",
                                        "enum": [
                                          "GREATER",
                                          "INSIDE_RANGE",
                                          "LESS",
                                          "OUTSIDE_RANGE"
                                        ],
                                        "example": "GREATER",
                                        "type": "string"
                                      },
                                      "temperatureCelcius": {
                                        "description": "The temperature in Celcius threshold value.",
                                        "example": 60,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds",
                                      "operation",
                                      "temperatureCelcius"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "AmbientTemperatureDetailsObjectResponseBody"
                                  },
                                  "cellSignalLoss": {
                                    "description": "Details specific to Cell Signal Loss",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "CellSignalLossDetailsObjectResponseBody"
                                  },
                                  "defLevel": {
                                    "description": "Details specific to DEF Level",
                                    "properties": {
                                      "defLevelPercent": {
                                        "description": "The DEF percentage threshold value.",
                                        "example": 100,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "operation": {
                                        "description": "How to evaluate the threshold.  Valid values: `GREATER`, `LESS`",
                                        "enum": [
                                          "GREATER",
                                          "LESS"
                                        ],
                                        "example": "GREATER",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "defLevelPercent",
                                      "minDurationMilliseconds",
                                      "operation"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "DefLevelTriggerDetailsObjectResponseBody"
                                  },
                                  "deviceMovement": {
                                    "description": "Details specific to Device Movement",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "DeviceMovementTriggerDetailsObjectResponseBody"
                                  },
                                  "documentSubmitted": {
                                    "description": "Details specific to Driver Document Submitted",
                                    "properties": {
                                      "templateIds": {
                                        "description": "Specific template IDs to be alerted on.",
                                        "example": [
                                          "23b78345-d098-3k4j-1pk3-4k5j6938j289",
                                          "23b78345-d098-3k4j-1pk3-4k5j6938j289",
                                          "23b78345-d098-3k4j-1pk3-4k5j6938j289"
                                        ],
                                        "items": {
                                          "description": "The unique IDs of the template.",
                                          "format": "uuid",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "required": [
                                      "templateIds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "DriverDocumentSubmittedDetailsObjectResponseBody"
                                  },
                                  "dvirSubmittedDevice": {
                                    "description": "Details specific to DVIR Submitted by Device",
                                    "properties": {
                                      "dvirMinDurationMilliseconds": {
                                        "description": "The trigger will only fire if the selected DVIR types are submitted within the duration.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "dvirSubmissionTypes": {
                                        "description": "Filter to these types of DVIR submissions.",
                                        "example": [
                                          "UNSAFE",
                                          "UNSAFE"
                                        ],
                                        "items": {
                                          "description": "DVIR submission type  Valid values: `SAFE_NO_DEFECTS`, `SAFE_WITH_DEFECTS`, `UNSAFE`",
                                          "enum": [
                                            "SAFE_NO_DEFECTS",
                                            "SAFE_WITH_DEFECTS",
                                            "UNSAFE"
                                          ],
                                          "example": "SAFE_WITH_DEFECTS",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "type": "object",
                                    "x-readme-ref-name": "DVIRSubmittedDeviceTriggerDetailsObjectResponseBody"
                                  },
                                  "engineIdle": {
                                    "description": "Details specific to Engine Idle",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "EngineIdleTriggerDetailsObjectResponseBody"
                                  },
                                  "engineOff": {
                                    "description": "Details specific to Engine Off",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "EngineOffDetailsObjectResponseBody"
                                  },
                                  "engineOn": {
                                    "description": "Details specific to Engine On",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "EngineOnDetailsObjectResponseBody"
                                  },
                                  "fuelLevel": {
                                    "description": "Details specific to Fuel Level Percentage",
                                    "properties": {
                                      "fuelLevelPercent": {
                                        "description": "The fuel level percentage threshold value.",
                                        "example": 20,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "operation": {
                                        "description": "How to evaluate the threshold.  Valid values: `LESS`",
                                        "enum": [
                                          "LESS"
                                        ],
                                        "example": "LESS",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "fuelLevelPercent",
                                      "minDurationMilliseconds",
                                      "operation"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "FuelLevelTriggerDetailsObjectResponseBody"
                                  },
                                  "gatewayDisconnected": {
                                    "description": "Details specific to Gateway Disconnected",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting. Can only be either 900000 (15 minutes) or 3600000 (60 min).",
                                        "example": 3600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "GatewayDisconnectedDetailsObjectResponseBody"
                                  },
                                  "gatewayUnplugged": {
                                    "description": "Details specific to Gateway Unplugged",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "GatewayUnpluggedTriggerDetailsObjectResponseBody"
                                  },
                                  "geofenceEntry": {
                                    "description": "Details specific to Geofence Entry",
                                    "properties": {
                                      "location": {
                                        "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                        "properties": {
                                          "addressIds": {
                                            "description": "All locations with selected address IDs will trigger.",
                                            "example": [
                                              "Tenetur iste minima reprehenderit voluptas.",
                                              "Sit autem est.",
                                              "Praesentium eos facere."
                                            ],
                                            "items": {
                                              "description": "Id of the address.",
                                              "example": "Et adipisci.",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "addressTypes": {
                                            "description": "All locations with the selected address types will trigger.",
                                            "example": [
                                              "knownGPSJammingZone",
                                              "undefined",
                                              "agricultureSource"
                                            ],
                                            "items": {
                                              "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                              "enum": [
                                                "agricultureSource",
                                                "alertsOnly",
                                                "authorizedZone",
                                                "avoidanceZone",
                                                "industrialSite",
                                                "knownGPSJammingZone",
                                                "riskZone",
                                                "shortHaul",
                                                "unauthorizedZone",
                                                "undefined",
                                                "workforceSite",
                                                "yard"
                                              ],
                                              "example": "alertsOnly",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "circle": {
                                            "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                            "properties": {
                                              "latitude": {
                                                "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "name": {
                                                "description": "The name of the cirlce.",
                                                "example": "My Geofence Cirlce",
                                                "type": "string"
                                              },
                                              "radiusMeters": {
                                                "description": "The radius of the circular geofence in meters.",
                                                "example": 23,
                                                "format": "int64",
                                                "type": "integer"
                                              }
                                            },
                                            "required": [
                                              "name",
                                              "radiusMeters"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "CircleResponseBody"
                                          },
                                          "polygon": {
                                            "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                            "properties": {
                                              "name": {
                                                "description": "The name of the polygon.",
                                                "example": "My Geofence Polygon",
                                                "type": "string"
                                              },
                                              "vertices": {
                                                "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                "items": {
                                                  "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                  "properties": {
                                                    "latitude": {
                                                      "description": "The latitude of a geofence vertex in decimal degrees.",
                                                      "example": 37.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    },
                                                    "longitude": {
                                                      "description": "The longitude of a geofence vertex in decimal degrees.",
                                                      "example": 137.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    }
                                                  },
                                                  "required": [
                                                    "latitude",
                                                    "longitude"
                                                  ],
                                                  "type": "object",
                                                  "x-readme-ref-name": "VertexResponseBody"
                                                },
                                                "type": "array"
                                              }
                                            },
                                            "required": [
                                              "name"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "PolygonResponseBody"
                                          },
                                          "tagIds": {
                                            "description": "All locations with selected tag will trigger.",
                                            "example": [
                                              "4815",
                                              "4815",
                                              "4815"
                                            ],
                                            "items": {
                                              "description": "Id of the tag.",
                                              "example": "4815",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "LocationObjectResponseBody"
                                      }
                                    },
                                    "required": [
                                      "location"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "GeofenceEntryTriggerDetailsObjectResponseBody"
                                  },
                                  "geofenceExit": {
                                    "description": "Details specific to Geofence Exit",
                                    "properties": {
                                      "location": {
                                        "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                        "properties": {
                                          "addressIds": {
                                            "description": "All locations with selected address IDs will trigger.",
                                            "example": [
                                              "Tenetur iste minima reprehenderit voluptas.",
                                              "Sit autem est.",
                                              "Praesentium eos facere."
                                            ],
                                            "items": {
                                              "description": "Id of the address.",
                                              "example": "Et adipisci.",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "addressTypes": {
                                            "description": "All locations with the selected address types will trigger.",
                                            "example": [
                                              "knownGPSJammingZone",
                                              "undefined",
                                              "agricultureSource"
                                            ],
                                            "items": {
                                              "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                              "enum": [
                                                "agricultureSource",
                                                "alertsOnly",
                                                "authorizedZone",
                                                "avoidanceZone",
                                                "industrialSite",
                                                "knownGPSJammingZone",
                                                "riskZone",
                                                "shortHaul",
                                                "unauthorizedZone",
                                                "undefined",
                                                "workforceSite",
                                                "yard"
                                              ],
                                              "example": "alertsOnly",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "circle": {
                                            "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                            "properties": {
                                              "latitude": {
                                                "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "name": {
                                                "description": "The name of the cirlce.",
                                                "example": "My Geofence Cirlce",
                                                "type": "string"
                                              },
                                              "radiusMeters": {
                                                "description": "The radius of the circular geofence in meters.",
                                                "example": 23,
                                                "format": "int64",
                                                "type": "integer"
                                              }
                                            },
                                            "required": [
                                              "name",
                                              "radiusMeters"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "CircleResponseBody"
                                          },
                                          "polygon": {
                                            "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                            "properties": {
                                              "name": {
                                                "description": "The name of the polygon.",
                                                "example": "My Geofence Polygon",
                                                "type": "string"
                                              },
                                              "vertices": {
                                                "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                "items": {
                                                  "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                  "properties": {
                                                    "latitude": {
                                                      "description": "The latitude of a geofence vertex in decimal degrees.",
                                                      "example": 37.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    },
                                                    "longitude": {
                                                      "description": "The longitude of a geofence vertex in decimal degrees.",
                                                      "example": 137.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    }
                                                  },
                                                  "required": [
                                                    "latitude",
                                                    "longitude"
                                                  ],
                                                  "type": "object",
                                                  "x-readme-ref-name": "VertexResponseBody"
                                                },
                                                "type": "array"
                                              }
                                            },
                                            "required": [
                                              "name"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "PolygonResponseBody"
                                          },
                                          "tagIds": {
                                            "description": "All locations with selected tag will trigger.",
                                            "example": [
                                              "4815",
                                              "4815",
                                              "4815"
                                            ],
                                            "items": {
                                              "description": "Id of the tag.",
                                              "example": "4815",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "LocationObjectResponseBody"
                                      }
                                    },
                                    "required": [
                                      "location"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "GeofenceExitTriggerDetailsObjectResponseBody"
                                  },
                                  "gpsSignalLoss": {
                                    "description": "Details specific to GPS Signal Loss",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "GpsSignalLossDetailsObjectResponseBody"
                                  },
                                  "harshEvent": {
                                    "description": "Details specific to Harsh Events",
                                    "properties": {
                                      "types": {
                                        "description": "On which harsh events to trigger on.",
                                        "example": [
                                          "haRolloverProtectionBrakeControlActivated",
                                          "haRolledStopSign",
                                          "haSmokingPolicy"
                                        ],
                                        "items": {
                                          "description": "The type of harsh event.  Valid values: `haAccel`, `haBraking`, `haCameraMisaligned`, `haCrash`, `haDistractedDriving`, `haDistractedDrivingCalibration`, `haDrinkPolicy`, `haDriverObstructionPolicy`, `haDrowsinessDetection`, `haEvent`, `haFalsePositive`, `haFoodPolicy`, `haHighSpeedSuddenDisconnect`, `haInvalid`, `haLaneDeparture`, `haMaskPolicy`, `haNearCollision`, `haOutwardObstructionPolicy`, `haPassengerPolicy`, `haPersonalProtectiveEquipment`, `haPhonePolicy`, `haPolicyDetector`, `haRearCollisionWarning`, `haRedLightViolation`, `haReversing`, `haRolledStopSign`, `haRollover`, `haRolloverProtectionBrakeControlActivated`, `haRolloverProtectionEngineControlActivated`, `haSeatbeltPolicy`, `haSharpTurn`, `haSignDetection`, `haSmokingPolicy`, `haSpeeding`, `haTailgating`, `haTileRollingRailroadCrossing`, `haTileRollingStopSign`, `haTrafficLightDetection`, `haUnsafeParking`, `haVehicleInBlindSpotWarning`, `haVulnerableRoadUserCollisionWarning`, `haYawControlBrakeControlActivated`, `haYawControlEngineControlActivated`",
                                          "enum": [
                                            "haAccel",
                                            "haBraking",
                                            "haCameraMisaligned",
                                            "haCrash",
                                            "haDistractedDriving",
                                            "haDistractedDrivingCalibration",
                                            "haDrinkPolicy",
                                            "haDriverObstructionPolicy",
                                            "haDrowsinessDetection",
                                            "haEvent",
                                            "haFalsePositive",
                                            "haFoodPolicy",
                                            "haHighSpeedSuddenDisconnect",
                                            "haInvalid",
                                            "haLaneDeparture",
                                            "haMaskPolicy",
                                            "haNearCollision",
                                            "haOutwardObstructionPolicy",
                                            "haPassengerPolicy",
                                            "haPersonalProtectiveEquipment",
                                            "haPhonePolicy",
                                            "haPolicyDetector",
                                            "haRearCollisionWarning",
                                            "haRedLightViolation",
                                            "haReversing",
                                            "haRolledStopSign",
                                            "haRollover",
                                            "haRolloverProtectionBrakeControlActivated",
                                            "haRolloverProtectionEngineControlActivated",
                                            "haSeatbeltPolicy",
                                            "haSharpTurn",
                                            "haSignDetection",
                                            "haSmokingPolicy",
                                            "haSpeeding",
                                            "haTailgating",
                                            "haTileRollingRailroadCrossing",
                                            "haTileRollingStopSign",
                                            "haTrafficLightDetection",
                                            "haUnsafeParking",
                                            "haVehicleInBlindSpotWarning",
                                            "haVulnerableRoadUserCollisionWarning",
                                            "haYawControlBrakeControlActivated",
                                            "haYawControlEngineControlActivated"
                                          ],
                                          "example": "haSignDetection",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "required": [
                                      "types"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "HarshEventTriggerDetailsObjectResponseBody"
                                  },
                                  "hosViolation": {
                                    "description": "Details specific to HOS Violation",
                                    "properties": {
                                      "maxUntilViolationMilliseconds": {
                                        "description": "Alert if driver has this specified time until driving causes an HOS violation.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "violation": {
                                        "description": "The type of HOS violation.  Valid values: `CaliforniaMealbreakMissed`, `CycleHoursOn`, `DailyDrivingHours`, `DailyOnDutyHours`, `Invalid`, `RestbreakMissed`, `ShiftDrivingHours`, `ShiftHours`, `ShiftOnDutyHours`, `UnsubmittedLogs`",
                                        "enum": [
                                          "CaliforniaMealbreakMissed",
                                          "CycleHoursOn",
                                          "DailyDrivingHours",
                                          "DailyOnDutyHours",
                                          "Invalid",
                                          "RestbreakMissed",
                                          "ShiftDrivingHours",
                                          "ShiftHours",
                                          "ShiftOnDutyHours",
                                          "UnsubmittedLogs"
                                        ],
                                        "example": "CaliforniaMealbreakMissed",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "maxUntilViolationMilliseconds",
                                      "violation"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "HOSViolationTriggerDetailsObjectResponseBody"
                                  },
                                  "insideGeofence": {
                                    "description": "Details specific to Inside Geofence",
                                    "properties": {
                                      "location": {
                                        "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                        "properties": {
                                          "addressIds": {
                                            "description": "All locations with selected address IDs will trigger.",
                                            "example": [
                                              "Tenetur iste minima reprehenderit voluptas.",
                                              "Sit autem est.",
                                              "Praesentium eos facere."
                                            ],
                                            "items": {
                                              "description": "Id of the address.",
                                              "example": "Et adipisci.",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "addressTypes": {
                                            "description": "All locations with the selected address types will trigger.",
                                            "example": [
                                              "knownGPSJammingZone",
                                              "undefined",
                                              "agricultureSource"
                                            ],
                                            "items": {
                                              "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                              "enum": [
                                                "agricultureSource",
                                                "alertsOnly",
                                                "authorizedZone",
                                                "avoidanceZone",
                                                "industrialSite",
                                                "knownGPSJammingZone",
                                                "riskZone",
                                                "shortHaul",
                                                "unauthorizedZone",
                                                "undefined",
                                                "workforceSite",
                                                "yard"
                                              ],
                                              "example": "alertsOnly",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "circle": {
                                            "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                            "properties": {
                                              "latitude": {
                                                "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "name": {
                                                "description": "The name of the cirlce.",
                                                "example": "My Geofence Cirlce",
                                                "type": "string"
                                              },
                                              "radiusMeters": {
                                                "description": "The radius of the circular geofence in meters.",
                                                "example": 23,
                                                "format": "int64",
                                                "type": "integer"
                                              }
                                            },
                                            "required": [
                                              "name",
                                              "radiusMeters"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "CircleResponseBody"
                                          },
                                          "polygon": {
                                            "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                            "properties": {
                                              "name": {
                                                "description": "The name of the polygon.",
                                                "example": "My Geofence Polygon",
                                                "type": "string"
                                              },
                                              "vertices": {
                                                "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                "items": {
                                                  "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                  "properties": {
                                                    "latitude": {
                                                      "description": "The latitude of a geofence vertex in decimal degrees.",
                                                      "example": 37.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    },
                                                    "longitude": {
                                                      "description": "The longitude of a geofence vertex in decimal degrees.",
                                                      "example": 137.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    }
                                                  },
                                                  "required": [
                                                    "latitude",
                                                    "longitude"
                                                  ],
                                                  "type": "object",
                                                  "x-readme-ref-name": "VertexResponseBody"
                                                },
                                                "type": "array"
                                              }
                                            },
                                            "required": [
                                              "name"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "PolygonResponseBody"
                                          },
                                          "tagIds": {
                                            "description": "All locations with selected tag will trigger.",
                                            "example": [
                                              "4815",
                                              "4815",
                                              "4815"
                                            ],
                                            "items": {
                                              "description": "Id of the tag.",
                                              "example": "4815",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "LocationObjectResponseBody"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "location",
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "InsideGeofenceTriggerDetailsObjectResponseBody"
                                  },
                                  "outOfRoute": {
                                    "description": "Details specific to Out Of Route",
                                    "properties": {
                                      "maxOffRouteMeters": {
                                        "description": "The minimum distance in meters a vehicle has to be from its active route path to be considered out of its route.",
                                        "example": 100,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "maxOffRouteMeters",
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "OutOfRouteDetailsObjectResponseBody"
                                  },
                                  "outsideGeofence": {
                                    "description": "Details specific to Outside Geofence",
                                    "properties": {
                                      "location": {
                                        "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                        "properties": {
                                          "addressIds": {
                                            "description": "All locations with selected address IDs will trigger.",
                                            "example": [
                                              "Tenetur iste minima reprehenderit voluptas.",
                                              "Sit autem est.",
                                              "Praesentium eos facere."
                                            ],
                                            "items": {
                                              "description": "Id of the address.",
                                              "example": "Et adipisci.",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "addressTypes": {
                                            "description": "All locations with the selected address types will trigger.",
                                            "example": [
                                              "knownGPSJammingZone",
                                              "undefined",
                                              "agricultureSource"
                                            ],
                                            "items": {
                                              "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                              "enum": [
                                                "agricultureSource",
                                                "alertsOnly",
                                                "authorizedZone",
                                                "avoidanceZone",
                                                "industrialSite",
                                                "knownGPSJammingZone",
                                                "riskZone",
                                                "shortHaul",
                                                "unauthorizedZone",
                                                "undefined",
                                                "workforceSite",
                                                "yard"
                                              ],
                                              "example": "alertsOnly",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "circle": {
                                            "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                            "properties": {
                                              "latitude": {
                                                "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "name": {
                                                "description": "The name of the cirlce.",
                                                "example": "My Geofence Cirlce",
                                                "type": "string"
                                              },
                                              "radiusMeters": {
                                                "description": "The radius of the circular geofence in meters.",
                                                "example": 23,
                                                "format": "int64",
                                                "type": "integer"
                                              }
                                            },
                                            "required": [
                                              "name",
                                              "radiusMeters"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "CircleResponseBody"
                                          },
                                          "polygon": {
                                            "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                            "properties": {
                                              "name": {
                                                "description": "The name of the polygon.",
                                                "example": "My Geofence Polygon",
                                                "type": "string"
                                              },
                                              "vertices": {
                                                "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                "items": {
                                                  "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                  "properties": {
                                                    "latitude": {
                                                      "description": "The latitude of a geofence vertex in decimal degrees.",
                                                      "example": 37.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    },
                                                    "longitude": {
                                                      "description": "The longitude of a geofence vertex in decimal degrees.",
                                                      "example": 137.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    }
                                                  },
                                                  "required": [
                                                    "latitude",
                                                    "longitude"
                                                  ],
                                                  "type": "object",
                                                  "x-readme-ref-name": "VertexResponseBody"
                                                },
                                                "type": "array"
                                              }
                                            },
                                            "required": [
                                              "name"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "PolygonResponseBody"
                                          },
                                          "tagIds": {
                                            "description": "All locations with selected tag will trigger.",
                                            "example": [
                                              "4815",
                                              "4815",
                                              "4815"
                                            ],
                                            "items": {
                                              "description": "Id of the tag.",
                                              "example": "4815",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "LocationObjectResponseBody"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "location",
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "OutsideGeofenceTriggerDetailsObjectResponseBody"
                                  },
                                  "panicButton": {
                                    "description": "Details specific to Panic Button",
                                    "properties": {
                                      "isFilteringOutPowerLoss": {
                                        "description": "If true, only receive alerts when the panic button is pressed, otherwise receive alerts when the panic button is pressed or looses connection.",
                                        "example": true,
                                        "type": "boolean"
                                      }
                                    },
                                    "required": [
                                      "isFilteringOutPowerLoss"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "PanicButtonDetailsObjectResponseBody"
                                  },
                                  "reading": {
                                    "description": "Details specific to reading based Trigger, readings can be discovered through the Readings API.",
                                    "properties": {
                                      "continuousThreshold": {
                                        "description": "Threshold to alert on if reading is continuous, either enum or continuous threshold may be set.",
                                        "properties": {
                                          "operation": {
                                            "description": "The operation to use when comparing the value to the threshold.  Valid values: `GREATER`, `INSIDE_RANGE`, `LESS`, `OUTSIDE_RANGE`",
                                            "enum": [
                                              "GREATER",
                                              "INSIDE_RANGE",
                                              "LESS",
                                              "OUTSIDE_RANGE"
                                            ],
                                            "example": "GREATER",
                                            "type": "string"
                                          },
                                          "threshold": {
                                            "description": "The lower threshold of criticality.",
                                            "example": 20,
                                            "format": "int64",
                                            "type": "integer"
                                          },
                                          "unit": {
                                            "description": "The unit of the threshold defined by reading type. If not provided base unit of the reading will be used.  Valid values: `ampere`, `bar`, `cad`, `celsius`, `chf`, `day`, `decimaldegrees`, `eur`, `fahrenheit`, `foot`, `gallon`, `gallonperkilogram`, `gallonsperhour`, `galpermi`, `gbp`, `gforce`, `gperliter`, `gperm`, `hertz`, `hour`, `imperialgallonperkilogram`, `impgallon`, `impgallonsperhour`, `impgalpermi`, `inch`, `kelvin`, `kgper100kmgaseousfuel`, `kgpergallon`, `kgperkm`, `kgperliter`, `kgpermi`, `kilogram`, `kilogramgaseousfuel`, `kilometer`, `kilopascal`, `kilowatthour`, `kmperhr`, `kmperl`, `kmperlgaseousfuel`, `lbpermi`, `liter`, `litergaseousfuel`, `literperkilogram`, `literpertonne`, `litersperhour`, `lper100km`, `lper100kmgaseousfuel`, `lperkm`, `lperm`, `meter`, `meterspersec`, `mile`, `milliknot`, `millisecond`, `millivolt`, `minute`, `mipergal`, `miperhr`, `miperimpgal`, `month`, `mpgusgalgaseousfuel`, `mpkggaseousfuel`, `mxn`, `percent`, `pound`, `poundsPerSquareInch`, `poundspergallon`, `poundsperliter`, `rpm`, `second`, `usd`, `usgallongaseousfuel`, `volt`, `voltAmpere`, `voltAmpereReactive`, `watt`, `watthour`, `week`",
                                            "enum": [
                                              "ampere",
                                              "bar",
                                              "cad",
                                              "celsius",
                                              "chf",
                                              "day",
                                              "decimaldegrees",
                                              "eur",
                                              "fahrenheit",
                                              "foot",
                                              "gallon",
                                              "gallonperkilogram",
                                              "gallonsperhour",
                                              "galpermi",
                                              "gbp",
                                              "gforce",
                                              "gperliter",
                                              "gperm",
                                              "hertz",
                                              "hour",
                                              "imperialgallonperkilogram",
                                              "impgallon",
                                              "impgallonsperhour",
                                              "impgalpermi",
                                              "inch",
                                              "kelvin",
                                              "kgper100kmgaseousfuel",
                                              "kgpergallon",
                                              "kgperkm",
                                              "kgperliter",
                                              "kgpermi",
                                              "kilogram",
                                              "kilogramgaseousfuel",
                                              "kilometer",
                                              "kilopascal",
                                              "kilowatthour",
                                              "kmperhr",
                                              "kmperl",
                                              "kmperlgaseousfuel",
                                              "lbpermi",
                                              "liter",
                                              "litergaseousfuel",
                                              "literperkilogram",
                                              "literpertonne",
                                              "litersperhour",
                                              "lper100km",
                                              "lper100kmgaseousfuel",
                                              "lperkm",
                                              "lperm",
                                              "meter",
                                              "meterspersec",
                                              "mile",
                                              "milliknot",
                                              "millisecond",
                                              "millivolt",
                                              "minute",
                                              "mipergal",
                                              "miperhr",
                                              "miperimpgal",
                                              "month",
                                              "mpgusgalgaseousfuel",
                                              "mpkggaseousfuel",
                                              "mxn",
                                              "percent",
                                              "pound",
                                              "poundsPerSquareInch",
                                              "poundspergallon",
                                              "poundsperliter",
                                              "rpm",
                                              "second",
                                              "usd",
                                              "usgallongaseousfuel",
                                              "volt",
                                              "voltAmpere",
                                              "voltAmpereReactive",
                                              "watt",
                                              "watthour",
                                              "week"
                                            ],
                                            "example": "celsius",
                                            "type": "string"
                                          },
                                          "upperThreshold": {
                                            "description": "The upper threshold of criticality. Required for RANGE operations.",
                                            "example": 30,
                                            "format": "int64",
                                            "type": "integer"
                                          }
                                        },
                                        "required": [
                                          "operation",
                                          "threshold"
                                        ],
                                        "type": "object",
                                        "x-readme-ref-name": "ReadingTriggerContinuousValueObjectResponseBody"
                                      },
                                      "entityType": {
                                        "description": "The type of the entity associated with the reading.",
                                        "example": "Asset",
                                        "type": "string"
                                      },
                                      "enumThreshold": {
                                        "description": "Enum value to alert on if reading is discrete, either enum or continuous threshold may be set.",
                                        "properties": {
                                          "number": {
                                            "description": "The numeric representation of the enum value.",
                                            "example": 2,
                                            "format": "int64",
                                            "type": "integer"
                                          },
                                          "symbol": {
                                            "description": "The symbol representation of the enum value.",
                                            "example": "HIGH",
                                            "type": "string"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "ReadingTriggerEnumValueObjectResponseBody"
                                      },
                                      "id": {
                                        "description": "The ID of the reading.",
                                        "example": "engineTemperature",
                                        "type": "string"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "entityType",
                                      "id",
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "ReadingTriggerDetailsObjectResponseBody"
                                  },
                                  "routeStopEstimatedArrival": {
                                    "description": "Details specific to Route Stop Estimated Arrival",
                                    "properties": {
                                      "alertBeforeArrivalMilliseconds": {
                                        "description": "Time threshold for when to send an alert. Sends an alert when the ETA is less than the threshold.",
                                        "example": 300000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "hasLiveShareLink": {
                                        "description": "If true, will include a live sharing link in the alert. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "isAlertOnRouteStopOnly": {
                                        "description": "If true, will only alert if the vehicle is en-route to the stop. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "location": {
                                        "description": "A location. Polygon and Circle is deprecated, but may be set for old Alerts. At least one location must be selected.",
                                        "properties": {
                                          "addressIds": {
                                            "description": "All locations with selected address IDs will trigger.",
                                            "example": [
                                              "Tenetur iste minima reprehenderit voluptas.",
                                              "Sit autem est.",
                                              "Praesentium eos facere."
                                            ],
                                            "items": {
                                              "description": "Id of the address.",
                                              "example": "Et adipisci.",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "addressTypes": {
                                            "description": "All locations with the selected address types will trigger.",
                                            "example": [
                                              "knownGPSJammingZone",
                                              "undefined",
                                              "agricultureSource"
                                            ],
                                            "items": {
                                              "description": "Type of the address.  Valid values: `agricultureSource`, `alertsOnly`, `authorizedZone`, `avoidanceZone`, `industrialSite`, `knownGPSJammingZone`, `riskZone`, `shortHaul`, `unauthorizedZone`, `undefined`, `workforceSite`, `yard`",
                                              "enum": [
                                                "agricultureSource",
                                                "alertsOnly",
                                                "authorizedZone",
                                                "avoidanceZone",
                                                "industrialSite",
                                                "knownGPSJammingZone",
                                                "riskZone",
                                                "shortHaul",
                                                "unauthorizedZone",
                                                "undefined",
                                                "workforceSite",
                                                "yard"
                                              ],
                                              "example": "alertsOnly",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "circle": {
                                            "description": "Information about a circular geofence. This field is only needed if the geofence is a circle.",
                                            "properties": {
                                              "latitude": {
                                                "description": "Latitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 37.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "longitude": {
                                                "description": "Longitude of the address. Will be geocoded from formattedAddress if not provided.",
                                                "example": 137.7749,
                                                "format": "double",
                                                "type": "number"
                                              },
                                              "name": {
                                                "description": "The name of the cirlce.",
                                                "example": "My Geofence Cirlce",
                                                "type": "string"
                                              },
                                              "radiusMeters": {
                                                "description": "The radius of the circular geofence in meters.",
                                                "example": 23,
                                                "format": "int64",
                                                "type": "integer"
                                              }
                                            },
                                            "required": [
                                              "name",
                                              "radiusMeters"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "CircleResponseBody"
                                          },
                                          "polygon": {
                                            "description": "Information about a polygon geofence. This field is only needed if the geofence is a polygon.",
                                            "properties": {
                                              "name": {
                                                "description": "The name of the polygon.",
                                                "example": "My Geofence Polygon",
                                                "type": "string"
                                              },
                                              "vertices": {
                                                "description": "The vertices of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                "items": {
                                                  "description": "The vertex of the polygon geofence. These geofence vertices describe the perimeter of the polygon, and must consist of at least 3 vertices and less than 40.",
                                                  "properties": {
                                                    "latitude": {
                                                      "description": "The latitude of a geofence vertex in decimal degrees.",
                                                      "example": 37.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    },
                                                    "longitude": {
                                                      "description": "The longitude of a geofence vertex in decimal degrees.",
                                                      "example": 137.7749,
                                                      "format": "double",
                                                      "type": "number"
                                                    }
                                                  },
                                                  "required": [
                                                    "latitude",
                                                    "longitude"
                                                  ],
                                                  "type": "object",
                                                  "x-readme-ref-name": "VertexResponseBody"
                                                },
                                                "type": "array"
                                              }
                                            },
                                            "required": [
                                              "name"
                                            ],
                                            "type": "object",
                                            "x-readme-ref-name": "PolygonResponseBody"
                                          },
                                          "tagIds": {
                                            "description": "All locations with selected tag will trigger.",
                                            "example": [
                                              "4815",
                                              "4815",
                                              "4815"
                                            ],
                                            "items": {
                                              "description": "Id of the tag.",
                                              "example": "4815",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "LocationObjectResponseBody"
                                      }
                                    },
                                    "required": [
                                      "alertBeforeArrivalMilliseconds",
                                      "location"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "RouteStopEstimatedArrivalDetailsObjectResponseBody"
                                  },
                                  "safetyBehavior": {
                                    "description": "Details specific to Safety Behavior",
                                    "properties": {
                                      "behaviorCount": {
                                        "description": "Trigger when behavior count meets the specified condition.",
                                        "properties": {
                                          "comparison": {
                                            "description": "The comparison to use when comparing the value to the threshold.  Valid values: `EQUAL_TO`, `GREATER_THAN`, `GREATER_THAN_OR_EQUAL_TO`, `LESS_THAN`, `LESS_THAN_OR_EQUAL_TO`",
                                            "enum": [
                                              "EQUAL_TO",
                                              "GREATER_THAN",
                                              "GREATER_THAN_OR_EQUAL_TO",
                                              "LESS_THAN",
                                              "LESS_THAN_OR_EQUAL_TO"
                                            ],
                                            "example": "EQUAL_TO",
                                            "type": "string"
                                          },
                                          "numBehaviors": {
                                            "description": "The number of behaviors to compare to.",
                                            "example": 10,
                                            "minimum": 0,
                                            "type": "integer"
                                          },
                                          "numDays": {
                                            "description": "The number of days to compare to.",
                                            "example": 30,
                                            "maximum": 90,
                                            "minimum": 1,
                                            "type": "integer"
                                          }
                                        },
                                        "required": [
                                          "comparison",
                                          "numBehaviors",
                                          "numDays"
                                        ],
                                        "type": "object",
                                        "x-readme-ref-name": "BehaviorCountDetailsResponseBody"
                                      },
                                      "behaviors": {
                                        "description": "On which safety behaviors to trigger on.",
                                        "example": [
                                          "EdgeRailroadCrossingViolation",
                                          "EdgeDistractedDriving",
                                          "RollingStop",
                                          "UnsafeManeuver"
                                        ],
                                        "items": {
                                          "description": "The type of safety behavior.  Valid values: `Acceleration`, `AggressiveDriving`, `BluetoothHeadset`, `Braking`, `ContextConstructionOrWorkZone`, `ContextSnowyOrIcy`, `ContextVulnerableRoadUser`, `ContextWet`, `Crash`, `CustomerCustomEvent1`, `CustomerCustomEvent10`, `CustomerCustomEvent2`, `CustomerCustomEvent3`, `CustomerCustomEvent4`, `CustomerCustomEvent5`, `CustomerCustomEvent6`, `CustomerCustomEvent7`, `CustomerCustomEvent8`, `CustomerCustomEvent9`, `DefensiveDriving`, `DidNotYield`, `Drinking`, `Drowsy`, `Eating`, `EatingDrinking`, `EdgeDistractedDriving`, `EdgeRailroadCrossingViolation`, `FollowingDistance`, `FollowingDistanceModerate`, `FollowingDistanceSevere`, `ForwardCollisionWarning`, `GenericDistraction`, `GenericTailgating`, `HarshTurn`, `HeavySpeeding`, `HighSpeedSuddenDisconnect`, `HosViolation`, `Idling`, `Invalid`, `LaneDeparture`, `LateResponse`, `LeftTurn`, `LightSpeeding`, `MaxSpeed`, `MobileUsage`, `ModerateSpeeding`, `NearCollison`, `NearPedestrianCollision`, `NoSeatbelt`, `ObstructedCamera`, `OtherViolation`, `Passenger`, `PolicyViolationMask`, `ProtectiveEquipment`, `RanRedLight`, `Reversing`, `RollingStop`, `RolloverProtection`, `SamsaraCustomEvent1`, `SamsaraCustomEvent10`, `SamsaraCustomEvent2`, `SamsaraCustomEvent3`, `SamsaraCustomEvent4`, `SamsaraCustomEvent5`, `SamsaraCustomEvent6`, `SamsaraCustomEvent7`, `SamsaraCustomEvent8`, `SamsaraCustomEvent9`, `SevereSpeeding`, `Smoking`, `Speeding`, `UTurn`, `UnsafeManeuver`, `UnsafeParking`, `VehicleInBlindSpotWarning`, `VulnerableRoadUserCollisionWarning`, `YawControl`",
                                          "enum": [
                                            "Acceleration",
                                            "AggressiveDriving",
                                            "BluetoothHeadset",
                                            "Braking",
                                            "ContextConstructionOrWorkZone",
                                            "ContextSnowyOrIcy",
                                            "ContextVulnerableRoadUser",
                                            "ContextWet",
                                            "Crash",
                                            "CustomerCustomEvent1",
                                            "CustomerCustomEvent10",
                                            "CustomerCustomEvent2",
                                            "CustomerCustomEvent3",
                                            "CustomerCustomEvent4",
                                            "CustomerCustomEvent5",
                                            "CustomerCustomEvent6",
                                            "CustomerCustomEvent7",
                                            "CustomerCustomEvent8",
                                            "CustomerCustomEvent9",
                                            "DefensiveDriving",
                                            "DidNotYield",
                                            "Drinking",
                                            "Drowsy",
                                            "Eating",
                                            "EatingDrinking",
                                            "EdgeDistractedDriving",
                                            "EdgeRailroadCrossingViolation",
                                            "FollowingDistance",
                                            "FollowingDistanceModerate",
                                            "FollowingDistanceSevere",
                                            "ForwardCollisionWarning",
                                            "GenericDistraction",
                                            "GenericTailgating",
                                            "HarshTurn",
                                            "HeavySpeeding",
                                            "HighSpeedSuddenDisconnect",
                                            "HosViolation",
                                            "Idling",
                                            "Invalid",
                                            "LaneDeparture",
                                            "LateResponse",
                                            "LeftTurn",
                                            "LightSpeeding",
                                            "MaxSpeed",
                                            "MobileUsage",
                                            "ModerateSpeeding",
                                            "NearCollison",
                                            "NearPedestrianCollision",
                                            "NoSeatbelt",
                                            "ObstructedCamera",
                                            "OtherViolation",
                                            "Passenger",
                                            "PolicyViolationMask",
                                            "ProtectiveEquipment",
                                            "RanRedLight",
                                            "Reversing",
                                            "RollingStop",
                                            "RolloverProtection",
                                            "SamsaraCustomEvent1",
                                            "SamsaraCustomEvent10",
                                            "SamsaraCustomEvent2",
                                            "SamsaraCustomEvent3",
                                            "SamsaraCustomEvent4",
                                            "SamsaraCustomEvent5",
                                            "SamsaraCustomEvent6",
                                            "SamsaraCustomEvent7",
                                            "SamsaraCustomEvent8",
                                            "SamsaraCustomEvent9",
                                            "SevereSpeeding",
                                            "Smoking",
                                            "Speeding",
                                            "UTurn",
                                            "UnsafeManeuver",
                                            "UnsafeParking",
                                            "VehicleInBlindSpotWarning",
                                            "VulnerableRoadUserCollisionWarning",
                                            "YawControl"
                                          ],
                                          "example": "Drinking",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      },
                                      "drivers": {
                                        "description": "Trigger when driver or tag IDs meet the specified condition.",
                                        "properties": {
                                          "driverIds": {
                                            "description": "On which driver IDs to trigger on.",
                                            "example": [
                                              "12434",
                                              "12434",
                                              "12434"
                                            ],
                                            "items": {
                                              "description": "ID of the driver.",
                                              "example": "12434",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          },
                                          "tagIds": {
                                            "description": "On which tag IDs to trigger on.",
                                            "example": [
                                              "12434",
                                              "12434",
                                              "12434"
                                            ],
                                            "items": {
                                              "description": "ID of the tag.",
                                              "example": "12434",
                                              "type": "string"
                                            },
                                            "type": "array"
                                          }
                                        },
                                        "type": "object",
                                        "x-readme-ref-name": "DriverOrTagIdsDetailsResponseBody"
                                      },
                                      "safetyScore": {
                                        "description": "Trigger when safety score meets the specified condition.",
                                        "properties": {
                                          "comparison": {
                                            "description": "The comparison to use when comparing the value to the threshold.  Valid values: `EQUAL_TO`, `GREATER_THAN`, `GREATER_THAN_OR_EQUAL_TO`, `LESS_THAN`, `LESS_THAN_OR_EQUAL_TO`",
                                            "enum": [
                                              "EQUAL_TO",
                                              "GREATER_THAN",
                                              "GREATER_THAN_OR_EQUAL_TO",
                                              "LESS_THAN",
                                              "LESS_THAN_OR_EQUAL_TO"
                                            ],
                                            "example": "EQUAL_TO",
                                            "type": "string"
                                          },
                                          "score": {
                                            "description": "The score to compare to.",
                                            "example": 60,
                                            "maximum": 100,
                                            "minimum": 0,
                                            "type": "integer"
                                          }
                                        },
                                        "required": [
                                          "comparison",
                                          "score"
                                        ],
                                        "type": "object",
                                        "x-readme-ref-name": "SafetyScoreDetailsResponseBody"
                                      },
                                      "severities": {
                                        "description": "On which event severity to trigger on.",
                                        "example": [
                                          "medium",
                                          "low",
                                          "high",
                                          "low"
                                        ],
                                        "items": {
                                          "description": "The severity of the event.  Valid values: `low`, `medium`, `high`",
                                          "enum": [
                                            "low",
                                            "medium",
                                            "high"
                                          ],
                                          "example": "medium",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      },
                                      "statuses": {
                                        "description": "On which event status to trigger on.",
                                        "example": [
                                          "REVIEWED",
                                          "NEEDS_RECOGNITION"
                                        ],
                                        "items": {
                                          "description": "The status of the event.  Valid values: `NEEDS_COACHING`, `NEEDS_RECOGNITION`, `NEEDS_REVIEW`, `RECOGNIZED`, `REVIEWED`",
                                          "enum": [
                                            "NEEDS_COACHING",
                                            "NEEDS_RECOGNITION",
                                            "NEEDS_REVIEW",
                                            "RECOGNIZED",
                                            "REVIEWED"
                                          ],
                                          "example": "RECOGNIZED",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "required": [
                                      "behaviors"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "SafetyBehaviorTriggerDetailsObjectResponseBody"
                                  },
                                  "scheduledMaintenance": {
                                    "description": "Details specific to Scheduled Maintenance by Date",
                                    "properties": {
                                      "dueInDays": {
                                        "description": "Alert when maintenance is due in the specified number of days.",
                                        "example": 10,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "scheduleId": {
                                        "description": "The id of the maintenance schedule.",
                                        "example": "123",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "dueInDays",
                                      "scheduleId"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "ScheduledMaintenanceTriggerDetailsObjectResponseBody"
                                  },
                                  "scheduledMaintenanceByEngineHours": {
                                    "description": "Details specific to Scheduled Maintenance By Engine Hours",
                                    "properties": {
                                      "dueInHours": {
                                        "description": "Alert when maintenance is due in the specified number of hours.",
                                        "example": 5000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "scheduleId": {
                                        "description": "The id of the maintenance schedule.",
                                        "example": "123",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "dueInHours",
                                      "scheduleId"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "ScheduledMaintenanceByEngineHoursDetailsObjectResponseBody"
                                  },
                                  "scheduledMaintenanceOdometer": {
                                    "description": "Details specific to Scheduled Maintenance by Odometer",
                                    "properties": {
                                      "dueInMeters": {
                                        "description": "Alert when vehicle odometer has this many meters left until maintenance is due.",
                                        "example": 5000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "scheduleId": {
                                        "description": "The id of the maintenance schedule.",
                                        "example": "123",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "dueInMeters",
                                      "scheduleId"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "ScheduledMaintenanceOdometerTriggerDetailsObjectResponseBody"
                                  },
                                  "speed": {
                                    "description": "Details specific to Speed",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "operation": {
                                        "description": "How to evaluate the threshold.  Valid values: `GREATER`, `LESS`",
                                        "enum": [
                                          "GREATER",
                                          "LESS"
                                        ],
                                        "example": "GREATER",
                                        "type": "string"
                                      },
                                      "speedKilometersPerHour": {
                                        "description": "The speed threshold value.",
                                        "example": 120,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds",
                                      "operation",
                                      "speedKilometersPerHour"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "SpeedTriggerDetailsObjectResponseBody"
                                  },
                                  "suddenFuelLevelDrop": {
                                    "description": "Details specific to Sudden Fuel Level Drop",
                                    "properties": {
                                      "minFuelLevelChangeInPercents": {
                                        "description": "The minimum fuel level change in percents to trigger on. Need to be between 5 to 100.",
                                        "example": 6,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minFuelLevelChangeInPercents"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "SuddenFuelLevelDropTriggerDetailsObjectResponseBody"
                                  },
                                  "suddenFuelLevelRise": {
                                    "description": "Details specific to Sudden Fuel Level Rise",
                                    "properties": {
                                      "minFuelLevelChangeInPercents": {
                                        "description": "The minimum fuel level change in percents to trigger on. Need to be between 5 to 100.",
                                        "example": 6,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minFuelLevelChangeInPercents"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "SuddenFuelLevelRiseTriggerDetailsObjectResponseBody"
                                  },
                                  "tireFaultCode": {
                                    "description": "Details specific to Tire Fault Code. At least one fault code or fault code group must be selected.",
                                    "properties": {
                                      "hasCautionaryTireFaultCodes": {
                                        "description": "If true then alert over pressure, under pressure, across axle fault, or leak detected fault codes. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "hasCriticalTireFaultCodes": {
                                        "description": "If true then alert over temperature or extreme pressure over or under fault codes. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "manufacturer": {
                                        "description": "The tire manufacturer.  Valid values: `MANUFACTURER_BENDIX`, `MANUFACTURER_CONTINENTAL`, `MANUFACTURER_DORAN`, `MANUFACTURER_HENDRICKSON`, `MANUFACTURER_INVALID`, `MANUFACTURER_PRESSURE_PRO`, `MANUFACTURER_UNIVERSAL_J1939`, `MANUFACTURER_UNIVERSAL_R141`",
                                        "enum": [
                                          "MANUFACTURER_BENDIX",
                                          "MANUFACTURER_CONTINENTAL",
                                          "MANUFACTURER_DORAN",
                                          "MANUFACTURER_HENDRICKSON",
                                          "MANUFACTURER_INVALID",
                                          "MANUFACTURER_PRESSURE_PRO",
                                          "MANUFACTURER_UNIVERSAL_J1939",
                                          "MANUFACTURER_UNIVERSAL_R141"
                                        ],
                                        "example": "MANUFACTURER_BENDIX",
                                        "type": "string"
                                      },
                                      "specificTireFaultCodes": {
                                        "description": "The list of specific tire fault codes to be alerted on.",
                                        "example": [
                                          "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                          "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                          "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                          "TIRE_ALERT_ACROSS_AXLE_FAULT"
                                        ],
                                        "items": {
                                          "description": "The specific tire fault codes.  Valid values: `TIRE_ALERT_ACROSS_AXLE_FAULT`, `TIRE_ALERT_EXTREME_OVER_PRESSURE`, `TIRE_ALERT_EXTREME_UNDER_PRESSURE`, `TIRE_ALERT_FLAT_SPOT`, `TIRE_ALERT_IMBALANCE`, `TIRE_ALERT_INVALID`, `TIRE_ALERT_LEAK_DETECTED`, `TIRE_ALERT_OVER_PRESSURE`, `TIRE_ALERT_OVER_TEMPERATURE`, `TIRE_ALERT_SENSOR_DEFECT`, `TIRE_ALERT_SENSOR_LOOSE_OR_FLIPPED`, `TIRE_ALERT_SENSOR_LOW_BATTERY`, `TIRE_ALERT_SENSOR_MISSING`, `TIRE_ALERT_UNDER_PRESSURE`",
                                          "enum": [
                                            "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                            "TIRE_ALERT_EXTREME_OVER_PRESSURE",
                                            "TIRE_ALERT_EXTREME_UNDER_PRESSURE",
                                            "TIRE_ALERT_FLAT_SPOT",
                                            "TIRE_ALERT_IMBALANCE",
                                            "TIRE_ALERT_INVALID",
                                            "TIRE_ALERT_LEAK_DETECTED",
                                            "TIRE_ALERT_OVER_PRESSURE",
                                            "TIRE_ALERT_OVER_TEMPERATURE",
                                            "TIRE_ALERT_SENSOR_DEFECT",
                                            "TIRE_ALERT_SENSOR_LOOSE_OR_FLIPPED",
                                            "TIRE_ALERT_SENSOR_LOW_BATTERY",
                                            "TIRE_ALERT_SENSOR_MISSING",
                                            "TIRE_ALERT_UNDER_PRESSURE"
                                          ],
                                          "example": "TIRE_ALERT_ACROSS_AXLE_FAULT",
                                          "type": "string"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "required": [
                                      "manufacturer"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "TireFaultCodeDetailsObjectResponseBody"
                                  },
                                  "trainingAssignmentNearDueDate": {
                                    "description": "Details specific to Training Assignment Near Due Date",
                                    "properties": {
                                      "assignmentGroups": {
                                        "description": "The assignment groups the trigger is configured for.",
                                        "items": {
                                          "description": "An assignment group of a specific course or a category can be selected for an alert.",
                                          "properties": {
                                            "assignmentGroupType": {
                                              "description": "Assignment group type.  Valid values: `CATEGORY`, `COURSE`",
                                              "enum": [
                                                "CATEGORY",
                                                "COURSE"
                                              ],
                                              "example": "CATEGORY",
                                              "type": "string"
                                            },
                                            "assignmentGroupUuid": {
                                              "description": "The unique ID of the assignment group.",
                                              "format": "uuid",
                                              "type": "string"
                                            }
                                          },
                                          "required": [
                                            "assignmentGroupType",
                                            "assignmentGroupUuid"
                                          ],
                                          "type": "object",
                                          "x-readme-ref-name": "TrainingAssignmentNearDueDateTriggerAssignmentGroupObjectResponseBody"
                                        },
                                        "type": "array"
                                      },
                                      "conditionUnits": {
                                        "description": "Whether the trigger is configured in days or weeks.  Valid values: `DAYS`, `WEEKS`",
                                        "enum": [
                                          "DAYS",
                                          "WEEKS"
                                        ],
                                        "example": "DAYS",
                                        "type": "string"
                                      },
                                      "conditionValue": {
                                        "description": "The number of days or weeks near the due date to trigger on.",
                                        "example": 1,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "timezone": {
                                        "description": "The timezone that the alert will be set up in.",
                                        "example": "America/Los_Angeles",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "conditionUnits",
                                      "conditionValue",
                                      "timezone"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "TrainingAssignmentNearDueDateTriggerDetailsObjectResponseBody"
                                  },
                                  "unassignedDriving": {
                                    "description": "Details specific to Unassigned Driving",
                                    "properties": {
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      }
                                    },
                                    "required": [
                                      "minDurationMilliseconds"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "UnassignedDrivingTriggerDetailsObjectResponseBody"
                                  },
                                  "vehicleBatteryVoltage": {
                                    "description": "Details specific to Vehicle Battery Voltage",
                                    "properties": {
                                      "batteryVolts": {
                                        "description": "The battery volt threshold value.",
                                        "example": 100,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "operation": {
                                        "description": "How to evaluate the threshold.  Valid values: `GREATER`, `LESS`",
                                        "enum": [
                                          "GREATER",
                                          "LESS"
                                        ],
                                        "example": "GREATER",
                                        "type": "string"
                                      }
                                    },
                                    "required": [
                                      "batteryVolts",
                                      "minDurationMilliseconds",
                                      "operation"
                                    ],
                                    "type": "object",
                                    "x-readme-ref-name": "VehicleBatterVoltageDetailsObjectResponseBody"
                                  },
                                  "vehicleFaultCode": {
                                    "description": "Details specific to Vehicle Fault Code. At least one fault code or fault code group must be selected.",
                                    "properties": {
                                      "hasAnyAmberWarningLampCodes": {
                                        "description": "If true then alert on codes for less serious errors that do not warrant stopping. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "hasAnyFaultCodes": {
                                        "description": "If true this means that any code is alertable. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "hasAnyMalfunctionIndicatorLampCodes": {
                                        "description": "If true then alert on emission-related codes. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "hasAnyProtectionLampCodes": {
                                        "description": "If true then alert on codes for non-electric vehicle parts. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "hasAnyRedStopLampCodes": {
                                        "description": "If true then alert when the vehicle warrants stopping. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "hasAnyTrailerAbsLampCodes": {
                                        "description": "If true then alert when the ABS light is on. Defaults to false.",
                                        "example": true,
                                        "type": "boolean"
                                      },
                                      "minDurationMilliseconds": {
                                        "description": "The number of milliseconds the trigger needs to stay active before alerting.",
                                        "example": 600000,
                                        "format": "int64",
                                        "type": "integer"
                                      },
                                      "specificFaultCodes": {
                                        "description": "The list of specific fault codes to be alerted on.",
                                        "items": {
                                          "description": "A specific vehicle fault code.",
                                          "properties": {
                                            "faultCode": {
                                              "description": "The specific fault code name.",
                                              "example": "1067",
                                              "type": "string"
                                            },
                                            "type": {
                                              "description": "The specific fault code type.  Valid values: `INVALID_FAULT_CODE_TYPE`, `J1939_DTC`, `J1939_SPN`, `PASSENGER_DTC`",
                                              "enum": [
                                                "INVALID_FAULT_CODE_TYPE",
                                                "J1939_DTC",
                                                "J1939_SPN",
                                                "PASSENGER_DTC"
                                              ],
                                              "example": "J1939_SPN",
                                              "type": "string"
                                            }
                                          },
                                          "required": [
                                            "faultCode",
                                            "type"
                                          ],
                                          "type": "object",
                                          "x-readme-ref-name": "SpecificVehicleFaultCodeObjectResponseBody"
                                        },
                                        "type": "array"
                                      }
                                    },
                                    "type": "object",
                                    "x-readme-ref-name": "VehicleFaultCodeDetailsObjectResponseBody"
                                  }
                                },
                                "type": "object",
                                "x-readme-ref-name": "TriggerParamsObjectResponseBody"
                              },
                              "triggerTypeId": {
                                "description": "The id of the trigger type. Reference the following list for the ids:\n\nAmbient Temperature = 1003\nAsset Reading = 1062\nDVIR Submitted for Asset = 5005\nDriver Recorded = 5027\nSudden Fuel Level Rise = 5034\nSudden Fuel Level Drop = 5035\nTraining Assignment Due Soon = 8003\nTraining Assignment Past Due = 8004\nVehicle Speed = 1000\nFuel Level (Percentage) = 1005\nVehicle DEF Level (Percentage) = 1006\nVehicle Battery = 1007\nGateway Unplugged = 1009\nDashcam Disconnected = 1012\nCamera Connector Disconnected = 1046\nAsset starts moving = 1013\nInside Geofence = 1014\nOutside Geofence = 1020\nUnassigned Driving = 1016\nDriver HOS Violation = 1018\nVehicle Engine Idle = 1019\nAsset Engine On = 1021\nAsset Engine Off = 1022\nHarsh Event = 1023\nScheduled Maintenance = 1024\nScheduled Maintenance by Odometer = 1025\nScheduled Maintenance by Engine Hours = 1026\nOut of Route = 1027\nGPS Signal Loss = 1032\nCell Signal Loss = 1033\nFault Code = 1029\nTire Faults = 1043\nGateway Disconnected = 1030\nPanic Button = 1034\nTampering Detected = 1045\nIf vehicle is severely speeding (as defined by your organization) = 5022\nDriver Document Submitted = 5009\nDriver App Sign In = 5012\nDriver App Sign Out = 5013\nGeofence Entry = 5016\nGeofence Exit = 5017\nRoute Stop ETA Alert = 5018\nA safety event occurred with a driver assigned = 5033\nA safety event occurred = 5039\nScheduled Date And Time = 8001\n",
                                "example": 1000,
                                "format": "int32",
                                "type": "integer"
                              }
                            },
                            "required": [
                              "triggerTypeId"
                            ],
                            "type": "object",
                            "x-readme-ref-name": "WorkflowTriggerObjectResponseBody"
                          },
                          "type": "array"
                        }
                      },
                      "required": [
                        "actions",
                        "createdAtTime",
                        "id",
                        "isEnabled",
                        "lastModifiedAtTime",
                        "name",
                        "scope",
                        "triggers"
                      ],
                      "type": "object",
                      "x-readme-ref-name": "PatchResponseWorkflowConfigurationObjectResponseBody"
                    }
                  },
                  "required": [
                    "data"
                  ],
                  "type": "object",
                  "x-readme-ref-name": "AlertsPatchConfigurationsResponseBody"
                }
              }
            },
            "description": "OK response."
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsUnauthorizedErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsNotFoundErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsMethodNotAllowedErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsTooManyRequestsErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsInternalServerErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsNotImplementedErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsBadGatewayErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsServiceUnavailableErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsGatewayTimeoutErrorResponseBody"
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
                  "x-readme-ref-name": "AlertsPatchConfigurationsBadRequestErrorResponseBody"
                }
              }
            },
            "description": "Bad Request response."
          }
        },
        "summary": "Update alert configurations.",
        "tags": [
          "Alerts"
        ],
        "x-codegen-request-body-name": "PatchConfigurationsRequestBody"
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
