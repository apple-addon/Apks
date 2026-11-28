.class public Lw4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lv4/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lv4/e;->a()Lv4/b;

    move-result-object v0

    invoke-direct {p0, v0}, Lw4/a;-><init>(Lv4/b;)V

    return-void
.end method

.method public constructor <init>(Lv4/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw4/a;->a:Lv4/b;

    return-void
.end method


# virtual methods
.method public a()Lv4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw4/a;->a:Lv4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    .line 2
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v16, Ljava/util/ArrayList;

    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    .line 4
    iget-object v14, v0, Lw4/a;->a:Lv4/b;

    const-string v13, "ArtistType"

    invoke-virtual {v14, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_0
    if-eqz v2, :cond_1

    .line 5
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 6
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 7
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 8
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 9
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 10
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 11
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 12
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 13
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 14
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 15
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p13

    if-eqz v1, :cond_c

    .line 16
    iget-object v2, v0, Lw4/a;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p14

    if-eqz v1, :cond_d

    .line 17
    iget-object v2, v0, Lw4/a;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p15

    move-object v2, v15

    if-eqz v1, :cond_e

    .line 18
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "LocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p16

    if-eqz v1, :cond_f

    .line 19
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ExcludeLocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p17

    if-eqz v1, :cond_10

    .line 20
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsMissing"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p18

    if-eqz v1, :cond_11

    .line 21
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsUnaired"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p19

    if-eqz v1, :cond_12

    .line 22
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinCommunityRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p20

    if-eqz v1, :cond_13

    .line 23
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinCriticRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p21

    if-eqz v1, :cond_14

    .line 24
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AiredDuringSeason"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p22

    if-eqz v1, :cond_15

    .line 25
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p23

    if-eqz v1, :cond_16

    .line 26
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinDateLastSaved"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p24

    if-eqz v1, :cond_17

    .line 27
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinDateLastSavedForUser"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p25

    if-eqz v1, :cond_18

    .line 28
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MaxPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p26

    if-eqz v1, :cond_19

    .line 29
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasOverview"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p27

    if-eqz v1, :cond_1a

    .line 30
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasImdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p28

    if-eqz v1, :cond_1b

    .line 31
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasTmdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p29

    if-eqz v1, :cond_1c

    .line 32
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasTvdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p30

    if-eqz v1, :cond_1d

    .line 33
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ExcludeItemIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p31

    if-eqz v1, :cond_1e

    .line 34
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "StartIndex"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p32

    if-eqz v1, :cond_1f

    .line 35
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Limit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p33

    if-eqz v1, :cond_20

    .line 36
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Recursive"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p34

    if-eqz v1, :cond_21

    .line 37
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SearchTerm"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p35

    if-eqz v1, :cond_22

    .line 38
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SortOrder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p36

    if-eqz v1, :cond_23

    .line 39
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ParentId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p37

    if-eqz v1, :cond_24

    .line 40
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Fields"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p38

    if-eqz v1, :cond_25

    .line 41
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ExcludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p39

    if-eqz v1, :cond_26

    .line 42
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IncludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p40

    if-eqz v1, :cond_27

    .line 43
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AnyProviderIdEquals"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p41

    if-eqz v1, :cond_28

    .line 44
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Filters"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p42

    if-eqz v1, :cond_29

    .line 45
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsFavorite"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p43

    if-eqz v1, :cond_2a

    .line 46
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsMovie"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p44

    if-eqz v1, :cond_2b

    .line 47
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsSeries"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p45

    if-eqz v1, :cond_2c

    .line 48
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsNews"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p46

    if-eqz v1, :cond_2d

    .line 49
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsKids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p47

    if-eqz v1, :cond_2e

    .line 50
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsSports"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p48

    if-eqz v1, :cond_2f

    .line 51
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MediaTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p49

    if-eqz v1, :cond_30

    .line 52
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p50

    if-eqz v1, :cond_31

    .line 53
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SortBy"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p51

    if-eqz v1, :cond_32

    .line 54
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsPlayed"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p52

    if-eqz v1, :cond_33

    .line 55
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Genres"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p53

    if-eqz v1, :cond_34

    .line 56
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "OfficialRatings"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p54

    if-eqz v1, :cond_35

    .line 57
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Tags"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p55

    if-eqz v1, :cond_36

    .line 58
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Years"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p56

    if-eqz v1, :cond_37

    .line 59
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "EnableImages"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p57

    if-eqz v1, :cond_38

    .line 60
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "EnableUserData"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p58

    if-eqz v1, :cond_39

    .line 61
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ImageTypeLimit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p59

    if-eqz v1, :cond_3a

    .line 62
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "EnableImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p60

    if-eqz v1, :cond_3b

    .line 63
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Person"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p61

    if-eqz v1, :cond_3c

    .line 64
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "PersonIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p62

    if-eqz v1, :cond_3d

    .line 65
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "PersonTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p63

    if-eqz v1, :cond_3e

    .line 66
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Studios"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p64

    if-eqz v1, :cond_3f

    .line 67
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "StudioIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p65

    if-eqz v1, :cond_40

    .line 68
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Artists"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p66

    if-eqz v1, :cond_41

    .line 69
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ArtistIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p67

    if-eqz v1, :cond_42

    .line 70
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Albums"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p68

    if-eqz v1, :cond_43

    .line 71
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Ids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p69

    if-eqz v1, :cond_44

    .line 72
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "VideoTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p70

    if-eqz v1, :cond_45

    .line 73
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Containers"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p71

    if-eqz v1, :cond_46

    .line 74
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AudioCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p72

    if-eqz v1, :cond_47

    .line 75
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "VideoCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p73

    if-eqz v1, :cond_48

    .line 76
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SubtitleCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p74

    if-eqz v1, :cond_49

    .line 77
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Path"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p75

    if-eqz v1, :cond_4a

    .line 78
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "UserId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p76

    if-eqz v1, :cond_4b

    .line 79
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p77

    if-eqz v1, :cond_4c

    .line 80
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsLocked"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p78

    if-eqz v1, :cond_4d

    .line 81
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsPlaceHolder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p79

    if-eqz v1, :cond_4e

    .line 82
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p80

    if-eqz v1, :cond_4f

    .line 83
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "GroupItemsIntoCollections"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p81

    if-eqz v1, :cond_50

    .line 84
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Is3D"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p82

    if-eqz v1, :cond_51

    .line 85
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SeriesStatus"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p83

    if-eqz v1, :cond_52

    .line 86
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "NameStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p84

    if-eqz v1, :cond_53

    .line 87
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p85

    if-eqz v1, :cond_54

    .line 88
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p86

    if-eqz v1, :cond_55

    .line 89
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "NameStartsWith"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p87

    if-eqz v1, :cond_56

    .line 90
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "NameLessThan"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 91
    :cond_56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 92
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 93
    const-string v4, "application/json"

    const-string v5, "application/xml"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    .line 94
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    invoke-virtual {v5, v4}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_57

    .line 95
    const-string v5, "Accept"

    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_57
    const/4 v4, 0x0

    .line 96
    new-array v4, v4, [Ljava/lang/String;

    .line 97
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    invoke-virtual {v5, v4}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 98
    const-string v5, "Content-Type"

    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v4, p88

    if-eqz v4, :cond_58

    .line 99
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    invoke-virtual {v5}, Lv4/b;->u()Lb9/w;

    move-result-object v5

    invoke-virtual {v5}, Lb9/w;->B()Ljava/util/List;

    move-result-object v5

    new-instance v6, Lw4/a$b;

    invoke-direct {v6, v0, v4}, Lw4/a$b;-><init>(Lw4/a;Lv4/i$b;)V

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    :cond_58
    const-string v4, "apikeyauth"

    const-string v5, "jellyfinauth"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    .line 101
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    const-string v6, "GET"

    const-string v7, "/Artists/AlbumArtists"

    const/4 v8, 0x0

    move-object/from16 p1, v5

    move-object/from16 p2, v7

    move-object/from16 p3, v6

    move-object/from16 p4, v2

    move-object/from16 p5, v16

    move-object/from16 p6, v8

    move-object/from16 p7, v1

    move-object/from16 p8, v3

    move-object/from16 p9, v4

    move-object/from16 p10, p89

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    .line 2
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v16, Ljava/util/ArrayList;

    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    .line 4
    iget-object v14, v0, Lw4/a;->a:Lv4/b;

    const-string v13, "ArtistType"

    invoke-virtual {v14, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_0
    if-eqz v2, :cond_1

    .line 5
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 6
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 7
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 8
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 9
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 10
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 11
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 12
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 13
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 14
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 15
    iget-object v1, v0, Lw4/a;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p13

    if-eqz v1, :cond_c

    .line 16
    iget-object v2, v0, Lw4/a;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p14

    if-eqz v1, :cond_d

    .line 17
    iget-object v2, v0, Lw4/a;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p15

    move-object v2, v15

    if-eqz v1, :cond_e

    .line 18
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "LocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p16

    if-eqz v1, :cond_f

    .line 19
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ExcludeLocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p17

    if-eqz v1, :cond_10

    .line 20
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsMissing"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p18

    if-eqz v1, :cond_11

    .line 21
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsUnaired"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p19

    if-eqz v1, :cond_12

    .line 22
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinCommunityRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p20

    if-eqz v1, :cond_13

    .line 23
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinCriticRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p21

    if-eqz v1, :cond_14

    .line 24
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AiredDuringSeason"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p22

    if-eqz v1, :cond_15

    .line 25
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p23

    if-eqz v1, :cond_16

    .line 26
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinDateLastSaved"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p24

    if-eqz v1, :cond_17

    .line 27
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinDateLastSavedForUser"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p25

    if-eqz v1, :cond_18

    .line 28
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MaxPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p26

    if-eqz v1, :cond_19

    .line 29
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasOverview"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p27

    if-eqz v1, :cond_1a

    .line 30
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasImdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p28

    if-eqz v1, :cond_1b

    .line 31
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasTmdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p29

    if-eqz v1, :cond_1c

    .line 32
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasTvdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p30

    if-eqz v1, :cond_1d

    .line 33
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ExcludeItemIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p31

    if-eqz v1, :cond_1e

    .line 34
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "StartIndex"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p32

    if-eqz v1, :cond_1f

    .line 35
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Limit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p33

    if-eqz v1, :cond_20

    .line 36
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Recursive"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p34

    if-eqz v1, :cond_21

    .line 37
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SearchTerm"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p35

    if-eqz v1, :cond_22

    .line 38
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SortOrder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p36

    if-eqz v1, :cond_23

    .line 39
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ParentId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p37

    if-eqz v1, :cond_24

    .line 40
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Fields"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p38

    if-eqz v1, :cond_25

    .line 41
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ExcludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p39

    if-eqz v1, :cond_26

    .line 42
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IncludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p40

    if-eqz v1, :cond_27

    .line 43
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AnyProviderIdEquals"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p41

    if-eqz v1, :cond_28

    .line 44
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Filters"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p42

    if-eqz v1, :cond_29

    .line 45
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsFavorite"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p43

    if-eqz v1, :cond_2a

    .line 46
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsMovie"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p44

    if-eqz v1, :cond_2b

    .line 47
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsSeries"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p45

    if-eqz v1, :cond_2c

    .line 48
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsNews"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p46

    if-eqz v1, :cond_2d

    .line 49
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsKids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p47

    if-eqz v1, :cond_2e

    .line 50
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsSports"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p48

    if-eqz v1, :cond_2f

    .line 51
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MediaTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p49

    if-eqz v1, :cond_30

    .line 52
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p50

    if-eqz v1, :cond_31

    .line 53
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SortBy"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p51

    if-eqz v1, :cond_32

    .line 54
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsPlayed"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p52

    if-eqz v1, :cond_33

    .line 55
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Genres"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p53

    if-eqz v1, :cond_34

    .line 56
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "OfficialRatings"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p54

    if-eqz v1, :cond_35

    .line 57
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Tags"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p55

    if-eqz v1, :cond_36

    .line 58
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Years"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p56

    if-eqz v1, :cond_37

    .line 59
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "EnableImages"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p57

    if-eqz v1, :cond_38

    .line 60
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "EnableUserData"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p58

    if-eqz v1, :cond_39

    .line 61
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ImageTypeLimit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p59

    if-eqz v1, :cond_3a

    .line 62
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "EnableImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p60

    if-eqz v1, :cond_3b

    .line 63
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Person"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p61

    if-eqz v1, :cond_3c

    .line 64
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "PersonIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p62

    if-eqz v1, :cond_3d

    .line 65
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "PersonTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p63

    if-eqz v1, :cond_3e

    .line 66
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Studios"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p64

    if-eqz v1, :cond_3f

    .line 67
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "StudioIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p65

    if-eqz v1, :cond_40

    .line 68
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Artists"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p66

    if-eqz v1, :cond_41

    .line 69
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ArtistIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p67

    if-eqz v1, :cond_42

    .line 70
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Albums"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p68

    if-eqz v1, :cond_43

    .line 71
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Ids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p69

    if-eqz v1, :cond_44

    .line 72
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "VideoTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p70

    if-eqz v1, :cond_45

    .line 73
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Containers"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p71

    if-eqz v1, :cond_46

    .line 74
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AudioCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p72

    if-eqz v1, :cond_47

    .line 75
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "VideoCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p73

    if-eqz v1, :cond_48

    .line 76
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SubtitleCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p74

    if-eqz v1, :cond_49

    .line 77
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Path"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p75

    if-eqz v1, :cond_4a

    .line 78
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "UserId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p76

    if-eqz v1, :cond_4b

    .line 79
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "MinOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p77

    if-eqz v1, :cond_4c

    .line 80
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsLocked"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p78

    if-eqz v1, :cond_4d

    .line 81
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "IsPlaceHolder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p79

    if-eqz v1, :cond_4e

    .line 82
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "HasOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p80

    if-eqz v1, :cond_4f

    .line 83
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "GroupItemsIntoCollections"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p81

    if-eqz v1, :cond_50

    .line 84
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "Is3D"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p82

    if-eqz v1, :cond_51

    .line 85
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "SeriesStatus"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p83

    if-eqz v1, :cond_52

    .line 86
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "NameStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p84

    if-eqz v1, :cond_53

    .line 87
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "ArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p85

    if-eqz v1, :cond_54

    .line 88
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p86

    if-eqz v1, :cond_55

    .line 89
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "NameStartsWith"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p87

    if-eqz v1, :cond_56

    .line 90
    iget-object v3, v0, Lw4/a;->a:Lv4/b;

    const-string v4, "NameLessThan"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 91
    :cond_56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 92
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 93
    const-string v4, "application/xml"

    const-string v5, "application/json"

    filled-new-array {v5, v4}, [Ljava/lang/String;

    move-result-object v4

    .line 94
    iget-object v6, v0, Lw4/a;->a:Lv4/b;

    invoke-virtual {v6, v4}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_57

    .line 95
    const-string v6, "Accept"

    invoke-interface {v1, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    :cond_57
    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v4

    .line 97
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    invoke-virtual {v5, v4}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 98
    const-string v5, "Content-Type"

    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v4, p88

    if-eqz v4, :cond_58

    .line 99
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    invoke-virtual {v5}, Lv4/b;->u()Lb9/w;

    move-result-object v5

    invoke-virtual {v5}, Lb9/w;->B()Ljava/util/List;

    move-result-object v5

    new-instance v6, Lw4/a$a;

    invoke-direct {v6, v0, v4}, Lw4/a$a;-><init>(Lw4/a;Lv4/i$b;)V

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    :cond_58
    const-string v4, "apikeyauth"

    const-string v5, "jellyfinauth"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    .line 101
    iget-object v5, v0, Lw4/a;->a:Lv4/b;

    const-string v6, "GET"

    const-string v7, "/Artists"

    const/4 v8, 0x0

    move-object/from16 p1, v5

    move-object/from16 p2, v7

    move-object/from16 p3, v6

    move-object/from16 p4, v2

    move-object/from16 p5, v16

    move-object/from16 p6, v8

    move-object/from16 p7, v1

    move-object/from16 p8, v3

    move-object/from16 p9, v4

    move-object/from16 p10, p89

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public d(Lv4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw4/a;->a:Lv4/b;

    .line 2
    .line 3
    return-void
.end method
