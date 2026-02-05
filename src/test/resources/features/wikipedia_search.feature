Feature: Search on Wikipedia

  Scenario Outline: Search for a term
    Given Ana opens Wikipedia
    When Ana searches for "<term>"
    Then Ana should see a heading containing "<expected>"

    Examples:
      | term                       | expected |
      | Selenium (software)        | Selenium |
      | Java (programming language)| Java     |

  Scenario: Search for an unknown term
    Given Ana opens Wikipedia
    When Ana searches for "qazwsxedcrfvtgbyhnujmikolp"
    Then Ana should see a heading containing "Search results"
