.class public Lw4/d;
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

    invoke-direct {p0, v0}, Lw4/d;-><init>(Lv4/b;)V

    return-void
.end method

.method public constructor <init>(Lv4/b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw4/d;->a:Lv4/b;

    return-void
.end method

.method public static synthetic a(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lw4/d;->l(Lv4/i$b;Lb9/t$a;)Lb9/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lv4/i$b;Lb9/t$a;)Lb9/A;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lb9/A;->y()Lb9/A$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lv4/i;

    .line 14
    .line 15
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p1, p0}, Lv4/i;-><init>(Lb9/B;Lv4/i$b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lb9/A$b;->m()Lb9/A;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method


# virtual methods
.method public b(Ljava/lang/String;Ljava/lang/String;)Lb9/e;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw4/d;->a:Lv4/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "/Items/{itemId}"

    .line 8
    .line 9
    const-string v1, "\\{itemId\\}"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v5, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v6, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lw4/d;->a:Lv4/b;

    .line 28
    .line 29
    const-string v0, "userId"

    .line 30
    .line 31
    invoke-virtual {p1, v0, p2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {v5, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    new-instance v8, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v9, Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string p1, "application/xml"

    .line 49
    .line 50
    const-string p2, "application/json"

    .line 51
    .line 52
    filled-new-array {p2, p1}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v0, p0, Lw4/d;->a:Lv4/b;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    const-string v0, "Accept"

    .line 65
    .line 66
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_1
    filled-new-array {p2}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object p2, p0, Lw4/d;->a:Lv4/b;

    .line 74
    .line 75
    invoke-virtual {p2, p1}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string p2, "Content-Type"

    .line 80
    .line 81
    invoke-interface {v8, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    const-string p1, "apikeyauth"

    .line 85
    .line 86
    const-string p2, "jellyfinauth"

    .line 87
    .line 88
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    iget-object v2, p0, Lw4/d;->a:Lv4/b;

    .line 93
    .line 94
    const-string v4, "DELETE"

    .line 95
    .line 96
    const/4 v11, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-virtual/range {v2 .. v11}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    return-object p1
.end method

.method public c()Lv4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw4/d;->a:Lv4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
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
    iget-object v14, v0, Lw4/d;->a:Lv4/b;

    const-string v13, "ArtistType"

    invoke-virtual {v14, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_0
    if-eqz v2, :cond_1

    .line 5
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 6
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 7
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 8
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 9
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 10
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 11
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 12
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 13
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 14
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 15
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p13

    if-eqz v1, :cond_c

    .line 16
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p14

    if-eqz v1, :cond_d

    .line 17
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v15, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p15

    move-object v2, v15

    if-eqz v1, :cond_e

    .line 18
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "LocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p16

    if-eqz v1, :cond_f

    .line 19
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ExcludeLocationTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p17

    if-eqz v1, :cond_10

    .line 20
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsMissing"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p18

    if-eqz v1, :cond_11

    .line 21
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsUnaired"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p19

    if-eqz v1, :cond_12

    .line 22
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MinCommunityRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p20

    if-eqz v1, :cond_13

    .line 23
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MinCriticRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p21

    if-eqz v1, :cond_14

    .line 24
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "AiredDuringSeason"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p22

    if-eqz v1, :cond_15

    .line 25
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MinPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p23

    if-eqz v1, :cond_16

    .line 26
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MinDateLastSaved"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p24

    if-eqz v1, :cond_17

    .line 27
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MinDateLastSavedForUser"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p25

    if-eqz v1, :cond_18

    .line 28
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MaxPremiereDate"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p26

    if-eqz v1, :cond_19

    .line 29
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "HasOverview"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p27

    if-eqz v1, :cond_1a

    .line 30
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "HasImdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p28

    if-eqz v1, :cond_1b

    .line 31
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "HasTmdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p29

    if-eqz v1, :cond_1c

    .line 32
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "HasTvdbId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p30

    if-eqz v1, :cond_1d

    .line 33
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ExcludeItemIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p31

    if-eqz v1, :cond_1e

    .line 34
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "StartIndex"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p32

    if-eqz v1, :cond_1f

    .line 35
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Limit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p33

    if-eqz v1, :cond_20

    .line 36
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Recursive"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p34

    if-eqz v1, :cond_21

    .line 37
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "SearchTerm"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p35

    if-eqz v1, :cond_22

    .line 38
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "SortOrder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p36

    if-eqz v1, :cond_23

    .line 39
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ParentId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p37

    if-eqz v1, :cond_24

    .line 40
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Fields"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p38

    if-eqz v1, :cond_25

    .line 41
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ExcludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p39

    if-eqz v1, :cond_26

    .line 42
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IncludeItemTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p40

    if-eqz v1, :cond_27

    .line 43
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "AnyProviderIdEquals"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p41

    if-eqz v1, :cond_28

    .line 44
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Filters"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p42

    if-eqz v1, :cond_29

    .line 45
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsFavorite"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p43

    if-eqz v1, :cond_2a

    .line 46
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsMovie"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p44

    if-eqz v1, :cond_2b

    .line 47
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsSeries"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p45

    if-eqz v1, :cond_2c

    .line 48
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsNews"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p46

    if-eqz v1, :cond_2d

    .line 49
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsKids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p47

    if-eqz v1, :cond_2e

    .line 50
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsSports"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p48

    if-eqz v1, :cond_2f

    .line 51
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MediaTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p49

    if-eqz v1, :cond_30

    .line 52
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p50

    if-eqz v1, :cond_31

    .line 53
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "SortBy"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p51

    if-eqz v1, :cond_32

    .line 54
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsPlayed"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p52

    if-eqz v1, :cond_33

    .line 55
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Genres"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p53

    if-eqz v1, :cond_34

    .line 56
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "OfficialRatings"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p54

    if-eqz v1, :cond_35

    .line 57
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Tags"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p55

    if-eqz v1, :cond_36

    .line 58
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Years"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p56

    if-eqz v1, :cond_37

    .line 59
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "EnableImages"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p57

    if-eqz v1, :cond_38

    .line 60
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "EnableUserData"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p58

    if-eqz v1, :cond_39

    .line 61
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ImageTypeLimit"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p59

    if-eqz v1, :cond_3a

    .line 62
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "EnableImageTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p60

    if-eqz v1, :cond_3b

    .line 63
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Person"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p61

    if-eqz v1, :cond_3c

    .line 64
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "PersonIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p62

    if-eqz v1, :cond_3d

    .line 65
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "PersonTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p63

    if-eqz v1, :cond_3e

    .line 66
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Studios"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p64

    if-eqz v1, :cond_3f

    .line 67
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "StudioIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p65

    if-eqz v1, :cond_40

    .line 68
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Artists"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p66

    if-eqz v1, :cond_41

    .line 69
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ArtistIds"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p67

    if-eqz v1, :cond_42

    .line 70
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Albums"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p68

    if-eqz v1, :cond_43

    .line 71
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Ids"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p69

    if-eqz v1, :cond_44

    .line 72
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "VideoTypes"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p70

    if-eqz v1, :cond_45

    .line 73
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Containers"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p71

    if-eqz v1, :cond_46

    .line 74
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "AudioCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p72

    if-eqz v1, :cond_47

    .line 75
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "VideoCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p73

    if-eqz v1, :cond_48

    .line 76
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "SubtitleCodecs"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p74

    if-eqz v1, :cond_49

    .line 77
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Path"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p75

    if-eqz v1, :cond_4a

    .line 78
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "UserId"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p76

    if-eqz v1, :cond_4b

    .line 79
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "MinOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p77

    if-eqz v1, :cond_4c

    .line 80
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsLocked"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p78

    if-eqz v1, :cond_4d

    .line 81
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "IsPlaceHolder"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p79

    if-eqz v1, :cond_4e

    .line 82
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "HasOfficialRating"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p80

    if-eqz v1, :cond_4f

    .line 83
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "GroupItemsIntoCollections"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p81

    if-eqz v1, :cond_50

    .line 84
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "Is3D"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p82

    if-eqz v1, :cond_51

    .line 85
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "SeriesStatus"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p83

    if-eqz v1, :cond_52

    .line 86
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "NameStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p84

    if-eqz v1, :cond_53

    .line 87
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "ArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p85

    if-eqz v1, :cond_54

    .line 88
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p86

    if-eqz v1, :cond_55

    .line 89
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

    const-string v4, "NameStartsWith"

    invoke-virtual {v3, v4, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p87

    if-eqz v1, :cond_56

    .line 90
    iget-object v3, v0, Lw4/d;->a:Lv4/b;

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
    iget-object v6, v0, Lw4/d;->a:Lv4/b;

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
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v5, v4}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 98
    const-string v5, "Content-Type"

    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v4, p88

    if-eqz v4, :cond_58

    .line 99
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v5}, Lv4/b;->u()Lb9/w;

    move-result-object v5

    invoke-virtual {v5}, Lb9/w;->B()Ljava/util/List;

    move-result-object v5

    new-instance v6, Lw4/d$a;

    invoke-direct {v6, v0, v4}, Lw4/d$a;-><init>(Lw4/d;Lv4/i$b;)V

    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    :cond_58
    const-string v4, "apikeyauth"

    const-string v5, "jellyfinauth"

    filled-new-array {v4, v5}, [Ljava/lang/String;

    move-result-object v4

    .line 101
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    const-string v6, "GET"

    const-string v7, "/Items"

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

.method public e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    move-object/from16 v14, p15

    move-object/from16 v15, p16

    move-object/from16 v1, p17

    .line 2
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v15, p1

    invoke-virtual {v1, v15}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v15, "/Items/{itemId}/similar"

    const-string v14, "\\{itemId\\}"

    invoke-virtual {v15, v14, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 3
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    if-eqz v2, :cond_0

    move-object/from16 v16, v15

    .line 5
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v17, v1

    const-string v1, "ArtistType"

    invoke-virtual {v15, v1, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    move-object/from16 v17, v1

    move-object/from16 v16, v15

    :goto_0
    if-eqz v3, :cond_1

    .line 6
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MaxOfficialRating"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v4, :cond_2

    .line 7
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v5, :cond_3

    .line 8
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v6, :cond_4

    .line 9
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v7, :cond_5

    .line 10
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v8, :cond_6

    .line 11
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v9, :cond_7

    .line 12
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v10, :cond_8

    .line 13
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v11, :cond_9

    .line 14
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v12, :cond_a

    .line 15
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v13, :cond_b

    .line 16
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v13}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p15

    if-eqz v1, :cond_c

    .line 17
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p16

    if-eqz v1, :cond_d

    .line 18
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p17

    if-eqz v1, :cond_e

    .line 19
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "LocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p18

    if-eqz v1, :cond_f

    .line 20
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeLocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p19

    if-eqz v1, :cond_10

    .line 21
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMissing"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p20

    if-eqz v1, :cond_11

    .line 22
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsUnaired"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p21

    if-eqz v1, :cond_12

    .line 23
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCommunityRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p22

    if-eqz v1, :cond_13

    .line 24
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCriticRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p23

    if-eqz v1, :cond_14

    .line 25
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AiredDuringSeason"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p24

    if-eqz v1, :cond_15

    .line 26
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p25

    if-eqz v1, :cond_16

    .line 27
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSaved"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p26

    if-eqz v1, :cond_17

    .line 28
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSavedForUser"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p27

    if-eqz v1, :cond_18

    .line 29
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MaxPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p28

    if-eqz v1, :cond_19

    .line 30
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOverview"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p29

    if-eqz v1, :cond_1a

    .line 31
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasImdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p30

    if-eqz v1, :cond_1b

    .line 32
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTmdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p31

    if-eqz v1, :cond_1c

    .line 33
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTvdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p32

    if-eqz v1, :cond_1d

    .line 34
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p33

    if-eqz v1, :cond_1e

    .line 35
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StartIndex"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p34

    if-eqz v1, :cond_1f

    .line 36
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Limit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p35

    if-eqz v1, :cond_20

    .line 37
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Recursive"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p36

    if-eqz v1, :cond_21

    .line 38
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SearchTerm"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p37

    if-eqz v1, :cond_22

    .line 39
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortOrder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p38

    if-eqz v1, :cond_23

    .line 40
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ParentId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p39

    if-eqz v1, :cond_24

    .line 41
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Fields"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p40

    if-eqz v1, :cond_25

    .line 42
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p41

    if-eqz v1, :cond_26

    .line 43
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IncludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p42

    if-eqz v1, :cond_27

    .line 44
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AnyProviderIdEquals"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p43

    if-eqz v1, :cond_28

    .line 45
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Filters"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p44

    if-eqz v1, :cond_29

    .line 46
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsFavorite"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p45

    if-eqz v1, :cond_2a

    .line 47
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMovie"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p46

    if-eqz v1, :cond_2b

    .line 48
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSeries"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p47

    if-eqz v1, :cond_2c

    .line 49
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsNews"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p48

    if-eqz v1, :cond_2d

    .line 50
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsKids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p49

    if-eqz v1, :cond_2e

    .line 51
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSports"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p50

    if-eqz v1, :cond_2f

    .line 52
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MediaTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p51

    if-eqz v1, :cond_30

    .line 53
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p52

    if-eqz v1, :cond_31

    .line 54
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortBy"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p53

    if-eqz v1, :cond_32

    .line 55
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlayed"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p54

    if-eqz v1, :cond_33

    .line 56
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Genres"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p55

    if-eqz v1, :cond_34

    .line 57
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GenreIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p56

    if-eqz v1, :cond_35

    .line 58
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "OfficialRatings"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p57

    if-eqz v1, :cond_36

    .line 59
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Tags"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p58

    if-eqz v1, :cond_37

    .line 60
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Years"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p59

    if-eqz v1, :cond_38

    .line 61
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImages"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p60

    if-eqz v1, :cond_39

    .line 62
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableUserData"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p61

    if-eqz v1, :cond_3a

    .line 63
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypeLimit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p62

    if-eqz v1, :cond_3b

    .line 64
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p63

    if-eqz v1, :cond_3c

    .line 65
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Person"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p64

    if-eqz v1, :cond_3d

    .line 66
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p65

    if-eqz v1, :cond_3e

    .line 67
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p66

    if-eqz v1, :cond_3f

    .line 68
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Studios"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p67

    if-eqz v1, :cond_40

    .line 69
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StudioIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p68

    if-eqz v1, :cond_41

    .line 70
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Artists"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p69

    if-eqz v1, :cond_42

    .line 71
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p70

    if-eqz v1, :cond_43

    .line 72
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Albums"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p71

    if-eqz v1, :cond_44

    .line 73
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Ids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p72

    if-eqz v1, :cond_45

    .line 74
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p73

    if-eqz v1, :cond_46

    .line 75
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Containers"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p74

    if-eqz v1, :cond_47

    .line 76
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AudioCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p75

    if-eqz v1, :cond_48

    .line 77
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p76

    if-eqz v1, :cond_49

    .line 78
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SubtitleCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p77

    if-eqz v1, :cond_4a

    .line 79
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Path"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p78

    if-eqz v1, :cond_4b

    .line 80
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p79

    if-eqz v1, :cond_4c

    .line 81
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsLocked"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p80

    if-eqz v1, :cond_4d

    .line 82
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlaceHolder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p81

    if-eqz v1, :cond_4e

    .line 83
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p82

    if-eqz v1, :cond_4f

    .line 84
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GroupItemsIntoCollections"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p83

    if-eqz v1, :cond_50

    .line 85
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Is3D"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p84

    if-eqz v1, :cond_51

    .line 86
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SeriesStatus"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p85

    if-eqz v1, :cond_52

    .line 87
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p86

    if-eqz v1, :cond_53

    .line 88
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p87

    if-eqz v1, :cond_54

    .line 89
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p88

    if-eqz v1, :cond_55

    .line 90
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWith"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p89

    if-eqz v1, :cond_56

    .line 91
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameLessThan"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_56
    move-object/from16 v1, p2

    if-eqz v1, :cond_57

    .line 92
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "userId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 93
    :cond_57
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 94
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 95
    const-string v3, "application/xml"

    const-string v4, "application/json"

    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v3

    .line 96
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v5, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_58

    .line 97
    const-string v5, "Accept"

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    :cond_58
    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v3

    .line 99
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 100
    const-string v4, "Content-Type"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v3, p90

    if-eqz v3, :cond_59

    .line 101
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4}, Lv4/b;->u()Lb9/w;

    move-result-object v4

    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    move-result-object v4

    new-instance v5, Lw4/d$e;

    invoke-direct {v5, v0, v3}, Lw4/d$e;-><init>(Lw4/d;Lv4/i$b;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    :cond_59
    const-string v3, "apikeyauth"

    const-string v4, "jellyfinauth"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 103
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    const-string v5, "GET"

    const/4 v6, 0x0

    move-object/from16 p1, v4

    move-object/from16 p2, v17

    move-object/from16 p3, v5

    move-object/from16 p4, v14

    move-object/from16 p5, v16

    move-object/from16 p6, v6

    move-object/from16 p7, v1

    move-object/from16 p8, v2

    move-object/from16 p9, v3

    move-object/from16 p10, p91

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    move-object/from16 v14, p15

    move-object/from16 v15, p16

    .line 2
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v14, p1

    invoke-virtual {v15, v14}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "/Users/{UserId}/Items"

    const-string v13, "\\{UserId\\}"

    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 3
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    move-object/from16 v16, v15

    .line 5
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v17, v13

    const-string v13, "ArtistType"

    invoke-virtual {v15, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    move-object/from16 v17, v13

    move-object/from16 v16, v15

    :goto_0
    if-eqz v2, :cond_1

    .line 6
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 7
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 8
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 9
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 10
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 11
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 12
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 13
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 14
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 15
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 16
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p14

    if-eqz v1, :cond_c

    .line 17
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p15

    if-eqz v1, :cond_d

    .line 18
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p16

    if-eqz v1, :cond_e

    .line 19
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "LocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p17

    if-eqz v1, :cond_f

    .line 20
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeLocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p18

    if-eqz v1, :cond_10

    .line 21
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMissing"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p19

    if-eqz v1, :cond_11

    .line 22
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsUnaired"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p20

    if-eqz v1, :cond_12

    .line 23
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCommunityRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p21

    if-eqz v1, :cond_13

    .line 24
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCriticRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p22

    if-eqz v1, :cond_14

    .line 25
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AiredDuringSeason"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p23

    if-eqz v1, :cond_15

    .line 26
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p24

    if-eqz v1, :cond_16

    .line 27
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSaved"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p25

    if-eqz v1, :cond_17

    .line 28
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSavedForUser"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p26

    if-eqz v1, :cond_18

    .line 29
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MaxPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p27

    if-eqz v1, :cond_19

    .line 30
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOverview"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p28

    if-eqz v1, :cond_1a

    .line 31
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasImdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p29

    if-eqz v1, :cond_1b

    .line 32
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTmdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p30

    if-eqz v1, :cond_1c

    .line 33
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTvdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p31

    if-eqz v1, :cond_1d

    .line 34
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p32

    if-eqz v1, :cond_1e

    .line 35
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StartIndex"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p33

    if-eqz v1, :cond_1f

    .line 36
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Limit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p34

    if-eqz v1, :cond_20

    .line 37
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Recursive"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p35

    if-eqz v1, :cond_21

    .line 38
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SearchTerm"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p36

    if-eqz v1, :cond_22

    .line 39
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortOrder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p37

    if-eqz v1, :cond_23

    .line 40
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ParentId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p38

    if-eqz v1, :cond_24

    .line 41
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Fields"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p39

    if-eqz v1, :cond_25

    .line 42
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p40

    if-eqz v1, :cond_26

    .line 43
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IncludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p41

    if-eqz v1, :cond_27

    .line 44
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AnyProviderIdEquals"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p42

    if-eqz v1, :cond_28

    .line 45
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Filters"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p43

    if-eqz v1, :cond_29

    .line 46
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsFavorite"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p44

    if-eqz v1, :cond_2a

    .line 47
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMovie"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p45

    if-eqz v1, :cond_2b

    .line 48
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSeries"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p46

    if-eqz v1, :cond_2c

    .line 49
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsNews"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p47

    if-eqz v1, :cond_2d

    .line 50
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsKids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p48

    if-eqz v1, :cond_2e

    .line 51
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSports"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p49

    if-eqz v1, :cond_2f

    .line 52
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MediaTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p50

    if-eqz v1, :cond_30

    .line 53
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p51

    if-eqz v1, :cond_31

    .line 54
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortBy"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p52

    if-eqz v1, :cond_32

    .line 55
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlayed"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p53

    if-eqz v1, :cond_33

    .line 56
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Genres"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p54

    if-eqz v1, :cond_34

    .line 57
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GenreIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p55

    if-eqz v1, :cond_35

    .line 58
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "OfficialRatings"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p56

    if-eqz v1, :cond_36

    .line 59
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Tags"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p57

    if-eqz v1, :cond_37

    .line 60
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Years"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p58

    if-eqz v1, :cond_38

    .line 61
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImages"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p59

    if-eqz v1, :cond_39

    .line 62
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableUserData"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p60

    if-eqz v1, :cond_3a

    .line 63
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypeLimit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p61

    if-eqz v1, :cond_3b

    .line 64
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p62

    if-eqz v1, :cond_3c

    .line 65
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Person"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p63

    if-eqz v1, :cond_3d

    .line 66
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p64

    if-eqz v1, :cond_3e

    .line 67
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p65

    if-eqz v1, :cond_3f

    .line 68
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Studios"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p66

    if-eqz v1, :cond_40

    .line 69
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StudioIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p67

    if-eqz v1, :cond_41

    .line 70
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Artists"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p68

    if-eqz v1, :cond_42

    .line 71
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p69

    if-eqz v1, :cond_43

    .line 72
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Albums"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p70

    if-eqz v1, :cond_44

    .line 73
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Ids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p71

    if-eqz v1, :cond_45

    .line 74
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p72

    if-eqz v1, :cond_46

    .line 75
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Containers"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p73

    if-eqz v1, :cond_47

    .line 76
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AudioCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p74

    if-eqz v1, :cond_48

    .line 77
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p75

    if-eqz v1, :cond_49

    .line 78
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SubtitleCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p76

    if-eqz v1, :cond_4a

    .line 79
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Path"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p77

    if-eqz v1, :cond_4b

    .line 80
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p78

    if-eqz v1, :cond_4c

    .line 81
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsLocked"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p79

    if-eqz v1, :cond_4d

    .line 82
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlaceHolder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p80

    if-eqz v1, :cond_4e

    .line 83
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p81

    if-eqz v1, :cond_4f

    .line 84
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GroupItemsIntoCollections"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p82

    if-eqz v1, :cond_50

    .line 85
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Is3D"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p83

    if-eqz v1, :cond_51

    .line 86
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SeriesStatus"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p84

    if-eqz v1, :cond_52

    .line 87
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p85

    if-eqz v1, :cond_53

    .line 88
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p86

    if-eqz v1, :cond_54

    .line 89
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p87

    if-eqz v1, :cond_55

    .line 90
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWith"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p88

    if-eqz v1, :cond_56

    .line 91
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameLessThan"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 92
    :cond_56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 93
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 94
    const-string v3, "application/xml"

    const-string v4, "application/json"

    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v3

    .line 95
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v5, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_57

    .line 96
    const-string v5, "Accept"

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    :cond_57
    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v3

    .line 98
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 99
    const-string v4, "Content-Type"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v3, p89

    if-eqz v3, :cond_58

    .line 100
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4}, Lv4/b;->u()Lb9/w;

    move-result-object v4

    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    move-result-object v4

    new-instance v5, Lw4/d$c;

    invoke-direct {v5, v0, v3}, Lw4/d$c;-><init>(Lw4/d;Lv4/i$b;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    :cond_58
    const-string v3, "apikeyauth"

    const-string v4, "jellyfinauth"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 102
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    const-string v5, "GET"

    const/4 v6, 0x0

    move-object/from16 p1, v4

    move-object/from16 p2, v17

    move-object/from16 p3, v5

    move-object/from16 p4, v14

    move-object/from16 p5, v16

    move-object/from16 p6, v6

    move-object/from16 p7, v1

    move-object/from16 p8, v2

    move-object/from16 p9, v3

    move-object/from16 p10, p90

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    move-object/from16 v14, p15

    move-object/from16 v15, p16

    .line 2
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v14, p1

    invoke-virtual {v15, v14}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "/Users/{UserId}/Items/Latest"

    const-string v13, "\\{UserId\\}"

    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 3
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    move-object/from16 v16, v15

    .line 5
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v17, v13

    const-string v13, "ArtistType"

    invoke-virtual {v15, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    move-object/from16 v17, v13

    move-object/from16 v16, v15

    :goto_0
    if-eqz v2, :cond_1

    .line 6
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 7
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 8
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 9
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 10
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 11
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 12
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 13
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 14
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 15
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 16
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p14

    if-eqz v1, :cond_c

    .line 17
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p15

    if-eqz v1, :cond_d

    .line 18
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p16

    if-eqz v1, :cond_e

    .line 19
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "LocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p17

    if-eqz v1, :cond_f

    .line 20
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeLocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p18

    if-eqz v1, :cond_10

    .line 21
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMissing"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p19

    if-eqz v1, :cond_11

    .line 22
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsUnaired"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p20

    if-eqz v1, :cond_12

    .line 23
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCommunityRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p21

    if-eqz v1, :cond_13

    .line 24
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCriticRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p22

    if-eqz v1, :cond_14

    .line 25
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AiredDuringSeason"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p23

    if-eqz v1, :cond_15

    .line 26
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p24

    if-eqz v1, :cond_16

    .line 27
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSaved"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p25

    if-eqz v1, :cond_17

    .line 28
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSavedForUser"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p26

    if-eqz v1, :cond_18

    .line 29
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MaxPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p27

    if-eqz v1, :cond_19

    .line 30
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOverview"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p28

    if-eqz v1, :cond_1a

    .line 31
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasImdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p29

    if-eqz v1, :cond_1b

    .line 32
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTmdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p30

    if-eqz v1, :cond_1c

    .line 33
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTvdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p31

    if-eqz v1, :cond_1d

    .line 34
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p32

    if-eqz v1, :cond_1e

    .line 35
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StartIndex"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p33

    if-eqz v1, :cond_1f

    .line 36
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Limit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p34

    if-eqz v1, :cond_20

    .line 37
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Recursive"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p35

    if-eqz v1, :cond_21

    .line 38
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SearchTerm"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p36

    if-eqz v1, :cond_22

    .line 39
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortOrder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p37

    if-eqz v1, :cond_23

    .line 40
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ParentId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p38

    if-eqz v1, :cond_24

    .line 41
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Fields"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p39

    if-eqz v1, :cond_25

    .line 42
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p40

    if-eqz v1, :cond_26

    .line 43
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IncludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p41

    if-eqz v1, :cond_27

    .line 44
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AnyProviderIdEquals"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p42

    if-eqz v1, :cond_28

    .line 45
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Filters"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p43

    if-eqz v1, :cond_29

    .line 46
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsFavorite"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p44

    if-eqz v1, :cond_2a

    .line 47
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMovie"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p45

    if-eqz v1, :cond_2b

    .line 48
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSeries"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p46

    if-eqz v1, :cond_2c

    .line 49
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsNews"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p47

    if-eqz v1, :cond_2d

    .line 50
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsKids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p48

    if-eqz v1, :cond_2e

    .line 51
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSports"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p49

    if-eqz v1, :cond_2f

    .line 52
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MediaTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p50

    if-eqz v1, :cond_30

    .line 53
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p51

    if-eqz v1, :cond_31

    .line 54
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortBy"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p52

    if-eqz v1, :cond_32

    .line 55
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlayed"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p53

    if-eqz v1, :cond_33

    .line 56
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Genres"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p54

    if-eqz v1, :cond_34

    .line 57
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GenreIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p55

    if-eqz v1, :cond_35

    .line 58
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "OfficialRatings"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p56

    if-eqz v1, :cond_36

    .line 59
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Tags"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p57

    if-eqz v1, :cond_37

    .line 60
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Years"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p58

    if-eqz v1, :cond_38

    .line 61
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImages"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p59

    if-eqz v1, :cond_39

    .line 62
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableUserData"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p60

    if-eqz v1, :cond_3a

    .line 63
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypeLimit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p61

    if-eqz v1, :cond_3b

    .line 64
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p62

    if-eqz v1, :cond_3c

    .line 65
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Person"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p63

    if-eqz v1, :cond_3d

    .line 66
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p64

    if-eqz v1, :cond_3e

    .line 67
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p65

    if-eqz v1, :cond_3f

    .line 68
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Studios"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p66

    if-eqz v1, :cond_40

    .line 69
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StudioIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p67

    if-eqz v1, :cond_41

    .line 70
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Artists"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p68

    if-eqz v1, :cond_42

    .line 71
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p69

    if-eqz v1, :cond_43

    .line 72
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Albums"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p70

    if-eqz v1, :cond_44

    .line 73
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Ids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p71

    if-eqz v1, :cond_45

    .line 74
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p72

    if-eqz v1, :cond_46

    .line 75
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Containers"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p73

    if-eqz v1, :cond_47

    .line 76
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AudioCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p74

    if-eqz v1, :cond_48

    .line 77
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p75

    if-eqz v1, :cond_49

    .line 78
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SubtitleCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p76

    if-eqz v1, :cond_4a

    .line 79
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Path"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p77

    if-eqz v1, :cond_4b

    .line 80
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p78

    if-eqz v1, :cond_4c

    .line 81
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsLocked"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p79

    if-eqz v1, :cond_4d

    .line 82
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlaceHolder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p80

    if-eqz v1, :cond_4e

    .line 83
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p81

    if-eqz v1, :cond_4f

    .line 84
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GroupItemsIntoCollections"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p82

    if-eqz v1, :cond_50

    .line 85
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Is3D"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p83

    if-eqz v1, :cond_51

    .line 86
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SeriesStatus"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p84

    if-eqz v1, :cond_52

    .line 87
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p85

    if-eqz v1, :cond_53

    .line 88
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p86

    if-eqz v1, :cond_54

    .line 89
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p87

    if-eqz v1, :cond_55

    .line 90
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWith"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p88

    if-eqz v1, :cond_56

    .line 91
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameLessThan"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 92
    :cond_56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 93
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 94
    const-string v3, "application/xml"

    const-string v4, "application/json"

    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v3

    .line 95
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v5, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_57

    .line 96
    const-string v5, "Accept"

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    :cond_57
    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v3

    .line 98
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 99
    const-string v4, "Content-Type"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v3, p89

    if-eqz v3, :cond_58

    .line 100
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4}, Lv4/b;->u()Lb9/w;

    move-result-object v4

    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    move-result-object v4

    new-instance v5, Lw4/d$b;

    invoke-direct {v5, v0, v3}, Lw4/d$b;-><init>(Lw4/d;Lv4/i$b;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    :cond_58
    const-string v3, "apikeyauth"

    const-string v4, "jellyfinauth"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 102
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    const-string v5, "GET"

    const/4 v6, 0x0

    move-object/from16 p1, v4

    move-object/from16 p2, v17

    move-object/from16 p3, v5

    move-object/from16 p4, v14

    move-object/from16 p5, v16

    move-object/from16 p6, v6

    move-object/from16 p7, v1

    move-object/from16 p8, v2

    move-object/from16 p9, v3

    move-object/from16 p10, p90

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ly4/r;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p88}, Lw4/d;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lv4/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lv4/d;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ly4/r;

    .line 10
    .line 11
    return-object v0
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    move-object/from16 v9, p10

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    move-object/from16 v14, p15

    move-object/from16 v15, p16

    .line 2
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v14, p1

    invoke-virtual {v15, v14}, Lv4/b;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "/Users/{UserId}/Items"

    const-string v13, "\\{UserId\\}"

    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 3
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_0

    move-object/from16 v16, v15

    .line 5
    iget-object v15, v0, Lw4/d;->a:Lv4/b;

    move-object/from16 v17, v13

    const-string v13, "ArtistType"

    invoke-virtual {v15, v13, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    move-object/from16 v17, v13

    move-object/from16 v16, v15

    :goto_0
    if-eqz v2, :cond_1

    .line 6
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v13, "MaxOfficialRating"

    invoke-virtual {v1, v13, v2}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
    if-eqz v3, :cond_2

    .line 7
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeSong"

    invoke-virtual {v1, v2, v3}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2
    if-eqz v4, :cond_3

    .line 8
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasThemeVideo"

    invoke-virtual {v1, v2, v4}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3
    if-eqz v5, :cond_4

    .line 9
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSubtitles"

    invoke-virtual {v1, v2, v5}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4
    if-eqz v6, :cond_5

    .line 10
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasSpecialFeature"

    invoke-virtual {v1, v2, v6}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_5
    if-eqz v7, :cond_6

    .line 11
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "HasTrailer"

    invoke-virtual {v1, v2, v7}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_6
    if-eqz v8, :cond_7

    .line 12
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "AdjacentTo"

    invoke-virtual {v1, v2, v8}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_7
    if-eqz v9, :cond_8

    .line 13
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinIndexNumber"

    invoke-virtual {v1, v2, v9}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_8
    if-eqz v10, :cond_9

    .line 14
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MinPlayers"

    invoke-virtual {v1, v2, v10}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_9
    if-eqz v11, :cond_a

    .line 15
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "MaxPlayers"

    invoke-virtual {v1, v2, v11}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    if-eqz v12, :cond_b

    .line 16
    iget-object v1, v0, Lw4/d;->a:Lv4/b;

    const-string v2, "ParentIndexNumber"

    invoke-virtual {v1, v2, v12}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_b
    move-object/from16 v1, p14

    if-eqz v1, :cond_c

    .line 17
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasParentalRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_c
    move-object/from16 v1, p15

    if-eqz v1, :cond_d

    .line 18
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsHD"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_d
    move-object/from16 v1, p16

    if-eqz v1, :cond_e

    .line 19
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "LocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_e
    move-object/from16 v1, p17

    if-eqz v1, :cond_f

    .line 20
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeLocationTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_f
    move-object/from16 v1, p18

    if-eqz v1, :cond_10

    .line 21
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMissing"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_10
    move-object/from16 v1, p19

    if-eqz v1, :cond_11

    .line 22
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsUnaired"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_11
    move-object/from16 v1, p20

    if-eqz v1, :cond_12

    .line 23
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCommunityRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_12
    move-object/from16 v1, p21

    if-eqz v1, :cond_13

    .line 24
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinCriticRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_13
    move-object/from16 v1, p22

    if-eqz v1, :cond_14

    .line 25
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AiredDuringSeason"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_14
    move-object/from16 v1, p23

    if-eqz v1, :cond_15

    .line 26
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_15
    move-object/from16 v1, p24

    if-eqz v1, :cond_16

    .line 27
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSaved"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_16
    move-object/from16 v1, p25

    if-eqz v1, :cond_17

    .line 28
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinDateLastSavedForUser"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_17
    move-object/from16 v1, p26

    if-eqz v1, :cond_18

    .line 29
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MaxPremiereDate"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_18
    move-object/from16 v1, p27

    if-eqz v1, :cond_19

    .line 30
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOverview"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_19
    move-object/from16 v1, p28

    if-eqz v1, :cond_1a

    .line 31
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasImdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1a
    move-object/from16 v1, p29

    if-eqz v1, :cond_1b

    .line 32
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTmdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1b
    move-object/from16 v1, p30

    if-eqz v1, :cond_1c

    .line 33
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasTvdbId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1c
    move-object/from16 v1, p31

    if-eqz v1, :cond_1d

    .line 34
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1d
    move-object/from16 v1, p32

    if-eqz v1, :cond_1e

    .line 35
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StartIndex"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1e
    move-object/from16 v1, p33

    if-eqz v1, :cond_1f

    .line 36
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Limit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1f
    move-object/from16 v1, p34

    if-eqz v1, :cond_20

    .line 37
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Recursive"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_20
    move-object/from16 v1, p35

    if-eqz v1, :cond_21

    .line 38
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SearchTerm"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_21
    move-object/from16 v1, p36

    if-eqz v1, :cond_22

    .line 39
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortOrder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_22
    move-object/from16 v1, p37

    if-eqz v1, :cond_23

    .line 40
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ParentId"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_23
    move-object/from16 v1, p38

    if-eqz v1, :cond_24

    .line 41
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Fields"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_24
    move-object/from16 v1, p39

    if-eqz v1, :cond_25

    .line 42
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ExcludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_25
    move-object/from16 v1, p40

    if-eqz v1, :cond_26

    .line 43
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IncludeItemTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_26
    move-object/from16 v1, p41

    if-eqz v1, :cond_27

    .line 44
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AnyProviderIdEquals"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_27
    move-object/from16 v1, p42

    if-eqz v1, :cond_28

    .line 45
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Filters"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_28
    move-object/from16 v1, p43

    if-eqz v1, :cond_29

    .line 46
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsFavorite"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_29
    move-object/from16 v1, p44

    if-eqz v1, :cond_2a

    .line 47
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsMovie"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2a
    move-object/from16 v1, p45

    if-eqz v1, :cond_2b

    .line 48
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSeries"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2b
    move-object/from16 v1, p46

    if-eqz v1, :cond_2c

    .line 49
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsNews"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2c
    move-object/from16 v1, p47

    if-eqz v1, :cond_2d

    .line 50
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsKids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2d
    move-object/from16 v1, p48

    if-eqz v1, :cond_2e

    .line 51
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsSports"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2e
    move-object/from16 v1, p49

    if-eqz v1, :cond_2f

    .line 52
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MediaTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_2f
    move-object/from16 v1, p50

    if-eqz v1, :cond_30

    .line 53
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_30
    move-object/from16 v1, p51

    if-eqz v1, :cond_31

    .line 54
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SortBy"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_31
    move-object/from16 v1, p52

    if-eqz v1, :cond_32

    .line 55
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlayed"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_32
    move-object/from16 v1, p53

    if-eqz v1, :cond_33

    .line 56
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Genres"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_33
    move-object/from16 v1, p54

    if-eqz v1, :cond_34

    .line 57
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GenreIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_34
    move-object/from16 v1, p55

    if-eqz v1, :cond_35

    .line 58
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "OfficialRatings"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_35
    move-object/from16 v1, p56

    if-eqz v1, :cond_36

    .line 59
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Tags"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_36
    move-object/from16 v1, p57

    if-eqz v1, :cond_37

    .line 60
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Years"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_37
    move-object/from16 v1, p58

    if-eqz v1, :cond_38

    .line 61
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImages"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_38
    move-object/from16 v1, p59

    if-eqz v1, :cond_39

    .line 62
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableUserData"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_39
    move-object/from16 v1, p60

    if-eqz v1, :cond_3a

    .line 63
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ImageTypeLimit"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3a
    move-object/from16 v1, p61

    if-eqz v1, :cond_3b

    .line 64
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "EnableImageTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3b
    move-object/from16 v1, p62

    if-eqz v1, :cond_3c

    .line 65
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Person"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3c
    move-object/from16 v1, p63

    if-eqz v1, :cond_3d

    .line 66
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3d
    move-object/from16 v1, p64

    if-eqz v1, :cond_3e

    .line 67
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "PersonTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3e
    move-object/from16 v1, p65

    if-eqz v1, :cond_3f

    .line 68
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Studios"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_3f
    move-object/from16 v1, p66

    if-eqz v1, :cond_40

    .line 69
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "StudioIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_40
    move-object/from16 v1, p67

    if-eqz v1, :cond_41

    .line 70
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Artists"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_41
    move-object/from16 v1, p68

    if-eqz v1, :cond_42

    .line 71
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistIds"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_42
    move-object/from16 v1, p69

    if-eqz v1, :cond_43

    .line 72
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Albums"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_43
    move-object/from16 v1, p70

    if-eqz v1, :cond_44

    .line 73
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Ids"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_44
    move-object/from16 v1, p71

    if-eqz v1, :cond_45

    .line 74
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoTypes"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_45
    move-object/from16 v1, p72

    if-eqz v1, :cond_46

    .line 75
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Containers"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_46
    move-object/from16 v1, p73

    if-eqz v1, :cond_47

    .line 76
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AudioCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_47
    move-object/from16 v1, p74

    if-eqz v1, :cond_48

    .line 77
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "VideoCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_48
    move-object/from16 v1, p75

    if-eqz v1, :cond_49

    .line 78
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SubtitleCodecs"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_49
    move-object/from16 v1, p76

    if-eqz v1, :cond_4a

    .line 79
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Path"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4a
    move-object/from16 v1, p77

    if-eqz v1, :cond_4b

    .line 80
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "MinOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4b
    move-object/from16 v1, p78

    if-eqz v1, :cond_4c

    .line 81
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsLocked"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4c
    move-object/from16 v1, p79

    if-eqz v1, :cond_4d

    .line 82
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "IsPlaceHolder"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4d
    move-object/from16 v1, p80

    if-eqz v1, :cond_4e

    .line 83
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "HasOfficialRating"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4e
    move-object/from16 v1, p81

    if-eqz v1, :cond_4f

    .line 84
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "GroupItemsIntoCollections"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_4f
    move-object/from16 v1, p82

    if-eqz v1, :cond_50

    .line 85
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "Is3D"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_50
    move-object/from16 v1, p83

    if-eqz v1, :cond_51

    .line 86
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "SeriesStatus"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_51
    move-object/from16 v1, p84

    if-eqz v1, :cond_52

    .line 87
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_52
    move-object/from16 v1, p85

    if-eqz v1, :cond_53

    .line 88
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "ArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_53
    move-object/from16 v1, p86

    if-eqz v1, :cond_54

    .line 89
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "AlbumArtistStartsWithOrGreater"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_54
    move-object/from16 v1, p87

    if-eqz v1, :cond_55

    .line 90
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameStartsWith"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_55
    move-object/from16 v1, p88

    if-eqz v1, :cond_56

    .line 91
    iget-object v2, v0, Lw4/d;->a:Lv4/b;

    const-string v3, "NameLessThan"

    invoke-virtual {v2, v3, v1}, Lv4/b;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 92
    :cond_56
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 93
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 94
    const-string v3, "application/xml"

    const-string v4, "application/json"

    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object v3

    .line 95
    iget-object v5, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v5, v3}, Lv4/b;->N([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_57

    .line 96
    const-string v5, "Accept"

    invoke-interface {v1, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    :cond_57
    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v3

    .line 98
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4, v3}, Lv4/b;->O([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 99
    const-string v4, "Content-Type"

    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v3, p89

    if-eqz v3, :cond_58

    .line 100
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    invoke-virtual {v4}, Lv4/b;->u()Lb9/w;

    move-result-object v4

    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    move-result-object v4

    new-instance v5, Lw4/c;

    invoke-direct {v5, v3}, Lw4/c;-><init>(Lv4/i$b;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 101
    :cond_58
    const-string v3, "apikeyauth"

    const-string v4, "jellyfinauth"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    .line 102
    iget-object v4, v0, Lw4/d;->a:Lv4/b;

    const-string v5, "GET"

    const/4 v6, 0x0

    move-object/from16 p1, v4

    move-object/from16 p2, v17

    move-object/from16 p3, v5

    move-object/from16 p4, v14

    move-object/from16 p5, v16

    move-object/from16 p6, v6

    move-object/from16 p7, v1

    move-object/from16 p8, v2

    move-object/from16 p9, v3

    move-object/from16 p10, p90

    invoke-virtual/range {p1 .. p10}, Lv4/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lv4/h$b;)Lb9/e;

    move-result-object v1

    return-object v1
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p90}, Lw4/d;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Lv4/c;

    .line 9
    .line 10
    const-string v1, "Missing the required parameter \'userId\' when calling getUsersByUseridItems(Async)"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lv4/c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lv4/d;
    .locals 91
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Double;",
            "Ljava/lang/Double;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lv4/d<",
            "Ly4/r;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lv4/c;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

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

    move-object/from16 v16, p16

    move-object/from16 v17, p17

    move-object/from16 v18, p18

    move-object/from16 v19, p19

    move-object/from16 v20, p20

    move-object/from16 v21, p21

    move-object/from16 v22, p22

    move-object/from16 v23, p23

    move-object/from16 v24, p24

    move-object/from16 v25, p25

    move-object/from16 v26, p26

    move-object/from16 v27, p27

    move-object/from16 v28, p28

    move-object/from16 v29, p29

    move-object/from16 v30, p30

    move-object/from16 v31, p31

    move-object/from16 v32, p32

    move-object/from16 v33, p33

    move-object/from16 v34, p34

    move-object/from16 v35, p35

    move-object/from16 v36, p36

    move-object/from16 v37, p37

    move-object/from16 v38, p38

    move-object/from16 v39, p39

    move-object/from16 v40, p40

    move-object/from16 v41, p41

    move-object/from16 v42, p42

    move-object/from16 v43, p43

    move-object/from16 v44, p44

    move-object/from16 v45, p45

    move-object/from16 v46, p46

    move-object/from16 v47, p47

    move-object/from16 v48, p48

    move-object/from16 v49, p49

    move-object/from16 v50, p50

    move-object/from16 v51, p51

    move-object/from16 v52, p52

    move-object/from16 v53, p53

    move-object/from16 v54, p54

    move-object/from16 v55, p55

    move-object/from16 v56, p56

    move-object/from16 v57, p57

    move-object/from16 v58, p58

    move-object/from16 v59, p59

    move-object/from16 v60, p60

    move-object/from16 v61, p61

    move-object/from16 v62, p62

    move-object/from16 v63, p63

    move-object/from16 v64, p64

    move-object/from16 v65, p65

    move-object/from16 v66, p66

    move-object/from16 v67, p67

    move-object/from16 v68, p68

    move-object/from16 v69, p69

    move-object/from16 v70, p70

    move-object/from16 v71, p71

    move-object/from16 v72, p72

    move-object/from16 v73, p73

    move-object/from16 v74, p74

    move-object/from16 v75, p75

    move-object/from16 v76, p76

    move-object/from16 v77, p77

    move-object/from16 v78, p78

    move-object/from16 v79, p79

    move-object/from16 v80, p80

    move-object/from16 v81, p81

    move-object/from16 v82, p82

    move-object/from16 v83, p83

    move-object/from16 v84, p84

    move-object/from16 v85, p85

    move-object/from16 v86, p86

    move-object/from16 v87, p87

    move-object/from16 v88, p88

    const/16 v89, 0x0

    const/16 v90, 0x0

    .line 2
    invoke-virtual/range {v0 .. v90}, Lw4/d;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/i$b;Lv4/h$b;)Lb9/e;

    move-result-object v0

    .line 3
    new-instance v1, Lw4/d$d;

    move-object/from16 v2, p0

    invoke-direct {v1, v2}, Lw4/d$d;-><init>(Lw4/d;)V

    .line 4
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    move-result-object v1

    .line 5
    iget-object v3, v2, Lw4/d;->a:Lv4/b;

    invoke-virtual {v3, v0, v1}, Lv4/b;->l(Lb9/e;Ljava/lang/reflect/Type;)Lv4/d;

    move-result-object v0

    return-object v0
.end method

.method public m(Lv4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw4/d;->a:Lv4/b;

    .line 2
    .line 3
    return-void
.end method
