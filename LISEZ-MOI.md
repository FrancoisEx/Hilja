# Hilja — v04b_2026-12-13

**v04b remplace la v04 et la v04a**, jamais envoyées sur GitHub : supprimez les
archives `hilja-complet-v04_…` et `hilja-complet-v04a_…`. Seule différence avec
elles : l'ensō est tourné vers la gauche, départ à 9 h, pour que le trait parte à
la verticale, monte, puis redescende.

*Hilja s'est appelée Olauncher+ jusqu'à la v03, puis Yksi de la v03a à la v03d.*

Version **majeure** (nouveau nom, nouvelle icône) : à lire en entier. Elle
s'installe **par-dessus** la version actuelle, sans rien perdre (favoris,
dossiers, icônes, réglages). Rien à supprimer à la main. Archive **complète**
(`hilja-complet-v04b_…`).

## Le nom : Hilja

*Hilja* est un mot finnois : « calme, tranquille ; lent, détendu ». C'est aussi un
prénom finnois et estonien ; en estonien, *hilja* veut dire « tard ». Choisi après
une revue sémiotique multilingue (aucun sens fâcheux ni aucune collision trouvés ;
non vérifié formellement : grec, arabe, hindi, japonais, chinois, swahili). Écartés :
*Yksi* (sonorité jugée acide), *Selea* (homonyme d'un fabricant de caméras de
surveillance), *Enso* (deux applis anti-distraction portent déjà ce nom), *Ensa*
(se lit comme un sigle d'école).

Le nom apparaît sous l'icône, dans le choix du lanceur, en titre des Réglages
(« Hilja, un fork de Olauncher »), sur la ligne de version et dans les messages ;
le fichier téléchargé s'appelle **`hilja-v…apk`** et chaque version GitHub
« Hilja v… ».

## L'icône : un ensō à départ rond

Un cercle d'un seul coup de pinceau, blanc cassé sur fond presque noir (#16181A) :
départ en demi-cercle parfait à 9 h (le trait part à la verticale, passe par le haut et redescend), tracé dans le sens des aiguilles d'une
montre, léger renflement en bas à gauche, effilement qui garde assez de matière pour
rester lisible en petit, ouverture à gauche, vers 8-9 h (pour ne pas évoquer une flèche
« actualiser » ni un bouton marche/arrêt). Vectorielle, avec version monochrome pour
les icônes à thème d'Android 13+.

## Inchangés volontairement

L'identifiant technique `app.olauncher.plus` (le changer ferait une nouvelle appli :
tout serait perdu), le dépôt GitHub `OLauncher-plus` (renommable par vous dans
Settings › Repository name), et les noms des fichiers internes
`ic_launcher_yksi_*.xml` et `olauncher-plus.yml` (les renommer laisserait les anciens
fichiers sur le Mac).

### Fichiers changés depuis la v03d

```
LISEZ-MOI.md
app/build.gradle                         VERSION v04b, versionCode 130
.github/workflows/olauncher-plus.yml     APK « hilja-v…apk », titre « Hilja v… »
scripts/verifier_version.sh              (commentaire)
app/src/main/res/drawable/ic_launcher_yksi_foreground.xml   (nouvel ensō)
app/src/main/res/drawable/ic_launcher_yksi_monochrome.xml   (nouvel ensō)
app/src/main/res/mipmap-*/ic_launcher*.webp                 (redessinés)
app/src/main/res/values/strings.xml      (nom)
app/src/main/res/values-fr/strings.xml   (nom)
```

---

## v03d (s'installe par-dessus la v03b ou la v03c, rien d'autre à faire)

Le nom Yksi remplace Olauncher+ partout où c'est possible :
- le fichier téléchargé s'appelle désormais **`yksi-v…apk`** (avant :
  `olauncher-plus-v…apk`) ;
- la page de chaque version sur GitHub s'intitule « Yksi v… », et la compilation
  « Yksi APK » ;
- les archives livrées s'appellent `yksi-complet-…zip` / `yksi-diff-…zip`.

Volontairement inchangés : l'identifiant technique `app.olauncher.plus` (le
changer ferait d'Yksi une nouvelle appli : favoris, dossiers et réglages perdus),
le nom du fichier `.github/workflows/olauncher-plus.yml` (le renommer laisserait
l'ancien fichier sur le Mac, et l'APK serait construit deux fois), et le dépôt
GitHub `OLauncher-plus`, que vous pouvez renommer vous-même (Settings › Repository
name : GitHub redirige les anciens liens).

Fichiers changés depuis la v03c : `LISEZ-MOI.md`, `app/build.gradle`,
`.github/workflows/olauncher-plus.yml`, `scripts/verifier_version.sh`.

---


## v03c (s'installe par-dessus la v03b, rien d'autre à faire)

- Nouveau pictogramme **crayon** (✏️, Material Symbols « stylus ») dans la grille
  PICTOGRAMME, juste après « notes » : le pack passe à 32 pictogrammes.
- Choix automatique : un raccourci dont le nom contient « QuickAdd », « saisie » ou
  « capture » (ou venant de HTTP Shortcuts) reçoit le crayon ; « note » garde le
  pictogramme notes. Un pictogramme choisi à la main n'est pas modifié.

Fichiers changés depuis la v03b : `LISEZ-MOI.md`, `app/build.gradle`,
`app/src/main/java/app/olauncher/helper/QuickIcons.kt`,
`app/src/main/res/drawable/ic_quick_pencil.xml` (nouveau).

---


**v03b remplace la v03 et la v03a**, jamais installées : supprimez les archives
`olauncher-plus-complet-v03_2026-12-12.zip` et
`olauncher-plus-complet-v03a_2026-12-12.zip` si vous les avez téléchargées.

## Nouvelle icône : un ensō

Un cercle tracé d'un seul coup de pinceau, qui ne se referme pas tout à fait :
simplicité et ouverture. Le pinceau se pose net, en biseau, puis s'effile jusqu'à
l'ouverture, en haut à droite. Blanc cassé sur fond presque noir (#16181A).
Dessin vectoriel (net à toutes les tailles), avec une version monochrome pour les
icônes à thème d'Android 13+.

Fichiers de l'icône : `res/drawable/ic_launcher_yksi_foreground.xml` et
`ic_launcher_yksi_monochrome.xml` (nouveaux), `res/mipmap-anydpi-v26/ic_launcher*.xml`,
`res/values/ic_launcher_background.xml`, et les `res/mipmap-*/ic_launcher*.webp`
(mêmes noms, redessinés).

## Nouveau nom : Yksi

« Yksi » veut dire « un » en finnois : une seule chose à la fois, l'essentiel.
Le nom apparaît sous l'icône de l'appli, dans le choix du lanceur par défaut, en
titre des Réglages (« Yksi, un fork de Olauncher ») et sur la ligne de version
(« Yksi v03b_2026-12-12 »).

Ce qui ne change **pas**, volontairement : l'identifiant technique
(`app.olauncher.plus`), pour que la mise à jour s'installe par-dessus sans rien
perdre ; le dépôt GitHub et, jusqu'à la v03c, le nom des fichiers APK (renommés `yksi-v…apk` en v03d).

Version **majeure** : à lire en entier. Elle s'installe **par-dessus** la v02c
(ou toute version précédente) sans rien perdre. Rien à supprimer à la main.
Archive **complète** (`olauncher-plus-complet-v03b_…`).

Principe retenu après revue ergonomique : **un appui long sur un élément le
modifie, avec le même écran, que l'on parte de l'accueil ou des Réglages** ; et
**un raccourci se traite comme une appli, partout**.

## 1. Icônes rapides : un seul éditeur (appli + pictogramme)

- **Appui long sur une icône de l'accueil** : la liste des applis (et des
  raccourcis) s'ouvre pour choisir ce qu'elle lance ; en haut, **PICTOGRAMME**
  (avec le pictogramme actuel) ouvre la grille, et **▲ ▼** la déplacent.
- **Réglages › Personnaliser les icônes** : toucher le **nom** d'une ligne
  (suivi de « › ») ouvre ce même écran ; toucher le pictogramme ouvre directement
  la grille. Une astuce rappelle l'appui long. La fenêtre se rouvre au retour.

## 2. Raccourcis « Ajouter à l'écran d'accueil » (Obsidian via HTTP Shortcuts, sites Firefox…)

- Avant, le raccourci était accepté mais rangé seulement dans la liste des applis
  (balayer vers le haut), sans rien sur l'accueil.
- Désormais, Olauncher+ revient à l'accueil et demande :
  **En favori › · En icône rapide › · Liste des applis seulement** (le nom est
  modifiable en haut de la fenêtre).
  - Une place visible est libre : le raccourci s'y met.
  - Tout est occupé mais le maximum n'est pas atteint : « Ajouter en 6ᵉ position »
    (le nombre affiché augmente, et c'est dit) ou « Remplacer… ».
  - Maximum atteint (8 favoris, 5 icônes) : « Remplacer lequel ? ». Un dossier
    n'est jamais proposé au remplacement (son contenu serait perdu).
  - Un message confirme : « Ajouté en icône rapide · appui long pour la modifier ».
- **Dans un dossier** : choisir « Liste des applis seulement », puis appui long
  sur le dossier › « + Ajouter une appli ou un site ».
- **Les icônes rapides acceptent les raccourcis.** Leur pictogramme automatique
  se lit d'abord dans le nom du raccourci (« note », « saisie », « QuickAdd »… →
  crayon/note) ; il reste modifiable par PICTOGRAMME.

### Fichiers changés depuis la v02c

```
LISEZ-MOI.md
app/build.gradle                         VERSION v03b, versionCode 125
app/src/main/java/app/olauncher/MainViewModel.kt
app/src/main/java/app/olauncher/data/Prefs.kt
app/src/main/java/app/olauncher/helper/PinItemActivity.kt
app/src/main/java/app/olauncher/helper/QuickIconPicker.kt   (nouveau)
app/src/main/java/app/olauncher/helper/QuickIcons.kt
app/src/main/java/app/olauncher/ui/AppDrawerFragment.kt
app/src/main/java/app/olauncher/ui/HomeFragment.kt
app/src/main/java/app/olauncher/ui/SettingsFragment.kt
app/src/main/res/layout/fragment_app_drawer.xml      (+ layout-land/)
app/src/main/res/values/strings.xml
app/src/main/res/values-fr/strings.xml
```

---

## Correctifs v02a à v02c (s'installent par-dessus la v02, rien d'autre à faire)

- Réglages › « Applis sur l'accueil » et « Icônes rapides » : le menu déroulant
  des nombres débordait de l'écran (8 inaccessible). Il est remplacé par une
  petite fenêtre où tous les nombres sont visibles, l'actuel entouré (v02c).

- Fenêtre d'un dossier : le **clavier ne s'ouvrait pas** en touchant le nom du
  dossier ou d'un élément (le texte se sélectionnait seulement : « copier,
  coller »). La v02a visait une mauvaise cause ; la v02b corrige la vraie : les
  champs, construits avec le style texte d'Olauncher, ne pouvaient pas prendre le
  focus au toucher.
- Une petite légende « Nom du dossier (toucher pour modifier) » signale que la
  première ligne se modifie (v02a).

Fichiers changés depuis la v02 : `LISEZ-MOI.md`, `app/build.gradle`,
`app/src/main/java/app/olauncher/ui/HomeFragment.kt`,
`app/src/main/java/app/olauncher/ui/SettingsFragment.kt` (v02c),
`app/src/main/res/values/strings.xml`, `app/src/main/res/values-fr/strings.xml`.

---


Version **majeure** : à lire en entier. Elle s'installe toujours **par-dessus**
la v01, v01a, v01b ou v01c, sans rien perdre (favoris, icônes, réglages).
Rien à supprimer à la main, aucune resynchronisation.

Cette archive est **complète** (`olauncher-plus-complet-v02_…`) : elle contient
tout le code, et peut aussi servir à repartir de zéro.

## Nouveauté de la v02 : les dossiers

Un favori de l'accueil peut devenir un **dossier** : un mot (par exemple
« Infos ») qui ouvre une liste d'applis et de sites, jusqu'à 10. Un dossier
**prend la place d'un favori** : il n'ajoute aucune ligne à l'accueil. Plusieurs
dossiers sont possibles.

- **Créer** : appui long sur un favori › bouton **DOSSIER** en haut, à côté de
  ▲ ▼. Si vous avez tapé un mot dans la recherche, il devient le nom du dossier
  (sinon « Dossier »). La fenêtre du dossier s'ouvre aussitôt pour le remplir.
- **Remplir** : « + Ajouter une appli ou un site ». La liste proposée comprend les
  applis et les **raccourcis de sites** : dans Firefox, menu ⋮ › « Ajouter à
  l'écran d'accueil » crée un raccourci qu'Olauncher+ range parmi les applis.
- **Ouvrir** : toucher le nom du dossier (suivi d'un discret « › »). Son contenu
  remplace la liste des favoris, au même endroit et dans le même style, sous une
  petite ligne « ‹ Infos ». Pour le refermer : Retour, toucher la ligne
  « ‹ Infos », toucher une zone vide, ou quitter l'accueil.
- **Tenir à l'écran** : si les lignes ne tiennent pas, l'espacement se resserre,
  puis le texte rapetisse.
- **Gérer** : appui long sur le dossier (fermé ou ouvert). On y renomme le
  dossier et chaque élément (toucher le nom pour le modifier : utile pour les
  titres de sites trop longs), on réordonne (▲ ▼), on retire (✕), on ajoute.
  « Défaire ce dossier » (deux touchers) rend un favori vide ; le contenu est perdu.
- Un dossier se déplace comme un favori (▲ ▼, « Réorganiser les favoris »),
  avec son contenu.

### Fichiers changés depuis la v01c

```
LISEZ-MOI.md
app/build.gradle                         VERSION v02, versionCode 119
app/src/main/java/app/olauncher/MainViewModel.kt
app/src/main/java/app/olauncher/data/Constants.kt
app/src/main/java/app/olauncher/data/Prefs.kt
app/src/main/java/app/olauncher/ui/AppDrawerFragment.kt
app/src/main/java/app/olauncher/ui/HomeFragment.kt
app/src/main/res/layout/fragment_app_drawer.xml      (+ layout-land/)
app/src/main/res/values/strings.xml
app/src/main/res/values-fr/strings.xml
```

## Nouveautés de la v01c

- **Trait plus épais** : les pictogrammes passent en Material Symbols *Rounded*,
  graisse 500 (au lieu de *Outlined* 300) : plus lisibles, bouts arrondis.
- **Navigateur** : globe plein à la place du globe quadrillé.
- **Choisir soi-même le pictogramme** : Réglages › Écran d'accueil ›
  « Personnaliser les icônes » (anciennement « Réorganiser les icônes »).
  Chaque ligne commence par son pictogramme : le toucher ouvre la grille du pack
  (31 pictogrammes), avec « Auto » en premier pour revenir au choix automatique.
  Changer l'appli d'un emplacement remet son pictogramme en « Auto ».

### Fichiers changés depuis la v01b

```
LISEZ-MOI.md
app/build.gradle                         VERSION v01c, versionCode 118
app/src/main/java/app/olauncher/data/Prefs.kt
app/src/main/java/app/olauncher/helper/QuickIcons.kt
app/src/main/java/app/olauncher/ui/HomeFragment.kt
app/src/main/java/app/olauncher/ui/SettingsFragment.kt
app/src/main/res/drawable/ic_quick_*.xml               (32, redessinés)
app/src/main/res/values/strings.xml
app/src/main/res/values-fr/strings.xml
```

## Nouveautés de la v01b

- **Icônes rapides homogènes** : chaque icône est désormais un pictogramme au
  trait d'un même jeu (Material Symbols, licence Apache 2.0), dans la couleur du
  texte, choisi selon le rôle de l'appli : téléphone, messages, appareil photo,
  navigateur, mail, galerie, musique, météo, enregistreur, cartes, agenda…
  (31 pictogrammes). Une appli non reconnue reçoit son initiale dans un cercle,
  au même trait. Le pas vertical des icônes (48 dp) diffère volontairement de
  celui des favoris : les deux colonnes ne tombent plus sur les mêmes lignes.
- **Position verticale** : Réglages › Écran d'accueil › « Position verticale » :
  Haut, Milieu ou Bas. Elle s'applique aux favoris et aux icônes rapides. En
  position Haut, la liste commence juste sous l'heure. L'ancien choix « Bas » du
  menu Alignement est repris automatiquement, puis retiré de ce menu.
- **Nom dans les Réglages** : le titre devient « Olauncher+, un fork de
  Olauncher », pour ne pas confondre ce lanceur avec l'original.
- **Réorganiser les icônes** : même fenêtre ▲ / ▼ que pour les favoris
  (devenue « Personnaliser les icônes » en v01c).

### Fichiers changés depuis la v01a

```
LISEZ-MOI.md
app/build.gradle                         VERSION v01b, versionCode 117
app/src/main/java/app/olauncher/data/Constants.kt
app/src/main/java/app/olauncher/data/Prefs.kt
app/src/main/java/app/olauncher/helper/QuickIcons.kt   (nouveau)
app/src/main/java/app/olauncher/ui/HomeFragment.kt
app/src/main/java/app/olauncher/ui/SettingsFragment.kt
app/src/main/res/drawable/ic_quick_*.xml               (32 nouveaux)
app/src/main/res/layout/fragment_home.xml            (+ layout-land/)
app/src/main/res/layout/fragment_settings.xml        (+ layout-land/)
app/src/main/res/menu/alignment.xml
app/src/main/res/menu/vertical_position.xml            (nouveau)
app/src/main/res/values/dimens_plus.xml
app/src/main/res/values/strings.xml
app/src/main/res/values-fr/strings.xml
```

## Nouveautés de la v01a (installation par-dessus la v01, réglages conservés)

- **Réorganiser les favoris** : Réglages › Écran d'accueil › « Réorganiser les
  favoris ». Toute la liste s'affiche ; ▲ / ▼ déplacent un favori sans fermer la
  fenêtre. Les ▲ / ▼ de l'appui long restent disponibles.
- **Points de notification** : Réglages › Écran d'accueil › « Points de
  notification ». Un petit point apparaît à côté des favoris, et sur les icônes
  rapides, des applis qui ont une notification non lue (les notifications
  permanentes — musique, recharge — sont ignorées). Désactivé par défaut ;
  l'activer demande l'**accès aux notifications** (fenêtre d'Android). Si
  l'interrupteur est grisé : Paramètres › Applications › Olauncher+ › ⋮ ›
  « Autoriser les paramètres restreints ». Seul le nom de l'appli émettrice est
  utilisé, en mémoire ; le contenu des notifications n'est jamais lu.

Rien à supprimer à la main, aucune resynchronisation.

Olauncher+ est une version personnelle d'Olauncher (logiciel libre, licence GPL-3.0,
auteur d'origine : Tanuj M., https://github.com/tanujnotes/Olauncher), basée sur
Olauncher v6.10.27. Elle s'installe **à côté** d'Olauncher (identifiant
`app.olauncher.plus`) et apparaît sous le nom « Olauncher+ ».

## Ce qui change par rapport à Olauncher

1. **Réordonner les favoris** — appui long sur un favori de l'écran d'accueil :
   en haut de la liste qui s'ouvre, deux boutons **▲** et **▼** le font monter ou
   descendre d'un cran. (Le renommage et le changement d'appli restent possibles
   comme avant.)
2. **Icônes rapides** — une colonne de 0 à 5 petites icônes au trait sur le
   bord opposé aux favoris : à droite si les favoris sont à gauche ou centrés, à
   gauche s'ils sont à droite.
   - Au premier lancement : Téléphone, Messages, Appareil photo.
   - Toucher : ouvre l'appli. Appui long : choisir une autre appli.
   - Nombre d'icônes : Réglages (appui long sur l'accueil) › Écran d'accueil ›
     « Icônes rapides » (0 = désactivé).
3. La version installée s'affiche dans les Réglages, à la place de « À propos
   d'Olauncher ».

Le fond d'écran quotidien d'Olauncher est conservé (Réglages › Fond d'écran du jour).

## Obtenir l'APK

L'APK se construit automatiquement sur GitHub (gratuit) grâce au fichier
`.github/workflows/olauncher-plus.yml` :

1. Créer un compte sur https://github.com et un dépôt nommé `olauncher-plus`
   (public : le lien de téléchargement fonctionnera sans connexion).
2. Y envoyer le contenu de cette archive (dossier caché `.github` compris), sur
   la branche principale `main`.
3. Onglet **Actions** : la construction démarre seule (environ 5 minutes).
4. Section **Releases** du dépôt : télécharger le fichier `hilja-v…apk` le plus récent
   depuis le téléphone, l'ouvrir, autoriser l'installation, puis choisir
   Olauncher+ comme lanceur par défaut.

Les versions suivantes porteront la même signature : elles s'installeront
par-dessus sans perdre vos réglages.

## Fichiers changés depuis la v01 (contenu de l'archive différentielle v01a)

```
LISEZ-MOI.md
app/build.gradle                         VERSION v01a, versionCode 116
app/src/main/AndroidManifest.xml         service des points de notification
app/src/main/java/app/olauncher/data/Prefs.kt
app/src/main/java/app/olauncher/helper/DotDrawable.kt            (nouveau)
app/src/main/java/app/olauncher/helper/NotificationDotService.kt (nouveau)
app/src/main/java/app/olauncher/ui/HomeFragment.kt
app/src/main/java/app/olauncher/ui/SettingsFragment.kt
app/src/main/res/layout/fragment_settings.xml        (+ layout-land/)
app/src/main/res/values/strings.xml
app/src/main/res/values-fr/strings.xml
```

## Fichiers modifiés ou ajoutés par rapport à Olauncher v6.10.27 (v01)

```
app/build.gradle                         identifiant, VERSION, signature
app/olauncher-plus.keystore              (nouveau) clé de signature du fork
app/src/main/java/app/olauncher/data/Constants.kt
app/src/main/java/app/olauncher/data/Prefs.kt
app/src/main/java/app/olauncher/MainViewModel.kt
app/src/main/java/app/olauncher/ui/AppDrawerFragment.kt
app/src/main/java/app/olauncher/ui/HomeFragment.kt
app/src/main/java/app/olauncher/ui/SettingsFragment.kt
app/src/main/res/layout/fragment_app_drawer.xml      (+ layout-land/)
app/src/main/res/layout/fragment_home.xml            (+ layout-land/)
app/src/main/res/layout/fragment_settings.xml        (+ layout-land/)
app/src/main/res/values/strings.xml
app/src/main/res/values-fr/strings.xml
app/src/main/res/values/dimens_plus.xml  (nouveau)
scripts/verifier_version.sh              (nouveau) contrôle de version
.github/workflows/olauncher-plus.yml     (nouveau) construction de l'APK
LISEZ-MOI.md                             (nouveau) ce fichier
```

Aucun fichier à supprimer à la main. Aucune resynchronisation.

## Contrôles passés avant envoi

- VERSION `v04b_2026-12-13` (versionName de `app/build.gradle`) conforme à la forme
  `vnn[lettre]_AAAA-MM-JJ` ; le nom de l'archive la reprend (script
  `scripts/verifier_version.sh`, rejoué aussi par GitHub sur le nom de l'APK).
- Relecture complète du code ajouté.
- v01 compilée avec succès par GitHub et testée sur téléphone par François.
- v01a compilée par GitHub et testée sur téléphone par François.
- v01b compilée par GitHub et installée sur téléphone par François.
- v01c compilée par GitHub et installée sur téléphone par François.
- v02 compilée par GitHub et essayée sur téléphone par François.
- v02a compilée par GitHub ; essai : le clavier ne s'ouvrait toujours pas.
- v02b compilée par GitHub et validée sur téléphone par François (clavier).
- v02c compilée par GitHub et utilisée plusieurs semaines par François.
- v03b compilée par GitHub et installée par François (« ça semble bien fonctionner »).
- v03c (crayon) compilée par GitHub.
- v03d compilée par GitHub et installée par François.
- v04b (Hilja, ensō à départ rond à 9 h, vertical) : nom et logo revus par un expert en sémiotique ; relue avec une revue ergonomique ; compilation faite par GitHub à l'envoi (l'environnement de rédaction
  n'a pas accès aux serveurs Android) ; en cas d'échec, l'onglet Actions affiche
  l'erreur.

## À savoir

- La clé de signature est dans le dépôt : pratique pour un usage personnel, mais
  quiconque y a accès pourrait signer une appli « compatible ». Garder le dépôt
  privé si cela vous gêne (le téléchargement de l'APK demandera alors d'être
  connecté à GitHub).
- Licence GPL-3.0 conservée, comme l'exige le code d'origine.
