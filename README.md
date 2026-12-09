
# Modeling the Spread of Gene Editing in Bacterial Populations

**A Monte Carlo computational simulation investigating the propagation of engineered genetic modifications in bacterial populations under varying environmental conditions.**

---

## Overview

Computational models of bacterial population genetics traditionally focus on natural genetic inheritance and mutation. However, fewer models specifically investigate how engineered genetic modifications propagate throughout bacterial populations under varying environmental conditions.

This project addresses this gap by developing a **Monte Carlo simulation** that models and compares the spread of two types of engineered genetic modifications: **plasmid-based edits and chromosomal edits**.

The simulation tracks a bacterial population of 100 individuals over 100 generations, with each experimental scenario repeated across 100 independent trials. By adjusting environmental parameters, including mutation rate, temperature, and nutrient availability, the model investigates how different conditions influence the propagation and persistence of engineered genetic traits.

Through a direct comparison of both inheritance mechanisms under identical experimental conditions, this research aims to identify patterns in gene-spread efficiency and provide computational insights that may inform future genetic engineering applications, particularly in environmental biotechnology.

## Research Objectives

The simulation was developed to investigate three primary research questions:

1. How do plasmid-based and chromosomal genetic modifications differ in their ability to spread throughout a bacterial population?
2. How do environmental conditions, including temperature and nutrient availability, influence the propagation and persistence of engineered genes?
3. Which combinations of environmental parameters produce the greatest gene-spread efficiency and probability of fixation?

## Model Design

The simulation incorporates two distinct genetic inheritance systems to compare how different types of engineered modifications spread across bacterial populations.

### 1. Plasmid-Based Genetic Edits

Plasmids are small, circular, double-stranded DNA molecules that exist separately from bacterial chromosomal DNA.

- Plasmid edits can be inherited during cell division.
- Plasmids can also undergo horizontal gene transfer between bacteria.
- Their independent replication and transfer mechanisms provide additional pathways for engineered traits to spread throughout a population.
- Plasmid-based modifications are generally useful for introducing traits without permanently modifying the organism's chromosome.

### 2. Chromosomal Genetic Edits

Chromosomal edits modify the organism's primary genomic DNA.

- Edits are incorporated into the bacterial chromosome.
- During cell division, modified genetic material is inherited by daughter cells.
- Chromosomal edits are passed vertically from parent to offspring.
- These modifications provide a model for studying the inheritance and persistence of engineered traits across generations.

Both inheritance systems are evaluated separately under equivalent environmental conditions to allow direct comparisons.

## Simulation Methodology

The model uses a **Monte Carlo approach** to account for the stochastic nature of bacterial reproduction, inheritance, and genetic spread.

Each simulation run tracks changes in the bacterial population and the proportion of individuals carrying engineered genetic modifications over successive generations.

### Experimental Configuration

| Parameter | Configuration |
|:---|:---|
| Initial population | 100 bacteria |
| Initial edited population | 10 bacteria |
| Simulation duration | 100 generations |
| Trials per scenario | 100 |
| Mutation rate | 0.005–0.05 |
| Temperature | 20–30°C |
| Nutrient availability | 0.5–1.0 |
| Genetic modification types | Plasmid and chromosomal |

Each experimental scenario is repeated 100 times, and the resulting data is averaged across trials to reduce the influence of random variation and improve the reliability of comparisons.

The plasmid and chromosomal inheritance systems are tested using equivalent parameter configurations to maintain consistency across experiments.

### Adjustable Parameters

The simulation incorporates several adjustable parameters to investigate their influence on genetic propagation:

- **Temperature:** Examines how environmental temperature influences bacterial population dynamics and genetic spread.
- **Nutrient Availability:** Investigates how differences in available resources affect population growth and the persistence of edited bacteria.
- **Mutation Rate:** Examines how changes in mutation frequency influence the distribution of genetic modifications.

These variables represent environmental and genetic factors that may influence the propagation and persistence of engineered traits.

## Data Collection and Analysis

The simulation records population and genetic-spread statistics across successive generations. Multiple metrics are used to evaluate the effectiveness and stability of each genetic inheritance system.

| Metric | Description |
|:---|:---|
| Edited Population Percentage | Proportion of the population carrying the engineered genetic modification. |
| Fixation Rate | Frequency of trials in which the edited trait reaches the entire surviving population. |
| Time to Fixation | Number of generations required for the edited trait to reach fixation. |
| Standard Deviation | Measures variation in outcomes across repeated simulation trials. |
| Extinction Rate | Frequency of trials in which the bacterial population becomes extinct. |
| Final Population Size | Number of surviving bacteria at the end of the simulation. |

These measurements allow the model to evaluate not only how efficiently engineered genes spread, but also the stability and consistency of that spread under different environmental conditions.

## Experimental Results

The simulation demonstrated that both plasmid-based and chromosomal genetic modifications were capable of spreading throughout the modeled bacterial population across all tested scenarios.

Several notable observations emerged from the experimental results:

- **Plasmid-Based Edits:** Achieved final edited population percentages of approximately 80–85% in the tested scenarios.
- **Temperature Variation:** Conditions further from the 25°C baseline sometimes produced higher edited percentages, but also increased variability and population instability.
- **Population Stability:** More extreme environmental conditions were associated with greater variation between trials, including increased extinction frequency and smaller final population sizes.

These findings demonstrate that a higher percentage of edited bacteria does not necessarily indicate a more stable or reliable outcome.

Overall, the results highlight the importance of evaluating genetic-spread efficiency alongside population stability and variation between simulation trials.

## Model Limitations

This simulation represents a simplified computational model of bacterial population dynamics and genetic inheritance. Its results are dependent on the assumptions, parameters, and mathematical relationships incorporated into the model.

Although the simulation provides insights into the potential behavior of engineered genetic modifications, its results should not be interpreted as direct predictions of real-world bacterial populations.

Future improvements could incorporate additional environmental variables, more complex population dynamics, and further mechanisms influencing genetic inheritance and gene transfer.

## Technologies Used

- **Java** — Core programming language used to develop the computational simulation.
- **Monte Carlo Simulation** — Repeated stochastic trials for analyzing genetic-spread outcomes.
- **Object-Oriented Programming (OOP)** — Represents individual bacteria and their associated genetic and population attributes.
- **Data Visualization** — Graphical analysis of simulation outputs and experimental comparisons.

## Project Significance

Genetic engineering has significant potential in addressing real-world challenges, from developing medical technologies to creating organisms capable of detecting environmental pollutants.

This project explores how computational modeling can contribute to understanding the behavior of engineered genetic modifications.

By comparing plasmid-based and chromosomal inheritance mechanisms across different environmental conditions, the simulation provides a framework for investigating the factors that influence engineered gene propagation.

Potential applications of this research include informing the development of engineered organisms for environmental monitoring, biotechnology, and medical research.

**Importantly, this project is entirely computational.** It does not involve biological materials, laboratory experiments, or the actual genetic modification of organisms. Its findings represent outcomes within a simplified mathematical model rather than experimentally validated predictions of real-world bacterial behavior.

## Repository Structure

The repository contains the simulation source code, experimental configurations, and data analysis materials.

```text
├── src/                  # Simulation source code
├── results/              # Experimental results and output data
├── graphs/               # Data visualizations
└── README.md             # Project documentation
```

*Note: The repository structure above is illustrative and should be updated to reflect the actual organization of the project files.*

## Acknowledgements

This project was developed for the Synopsis Science Fair. Special thanks to Mr. Stavis and Cupertino High School for their guidance, support, and resources throughout the research process.

## Authors

**Anna Chuang

---

*Computational Biology | Population Genetics | Genetic Engineering*
