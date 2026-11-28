.class public final Lcom/apple/android/music/utils/I0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/utils/I0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/I0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 7
    .line 8
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final b(Lcom/apple/android/music/utils/StoreLoc;Lcom/apple/android/music/utils/O0$a;Ljava/lang/String;Z)Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 6
    .line 7
    invoke-static {p2}, Lcom/apple/android/music/utils/O0;->b(Ljava/lang/String;)Lcom/apple/android/music/utils/O0$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_1
    iget-wide v0, p1, Lcom/apple/android/music/utils/O0$a;->a:J

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long p2, v0, v2

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    const-string p1, "Finance.Duration.Years"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget-wide v0, p1, Lcom/apple/android/music/utils/O0$a;->b:J

    .line 23
    .line 24
    cmp-long p2, v0, v2

    .line 25
    .line 26
    if-eqz p2, :cond_3

    .line 27
    .line 28
    const-string p1, "Finance.Duration.Months"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_3
    iget-wide v0, p1, Lcom/apple/android/music/utils/O0$a;->c:J

    .line 32
    .line 33
    cmp-long p2, v0, v2

    .line 34
    .line 35
    if-eqz p2, :cond_4

    .line 36
    .line 37
    const-string p1, "Finance.Duration.Weeks"

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_4
    iget-wide v0, p1, Lcom/apple/android/music/utils/O0$a;->d:J

    .line 41
    .line 42
    cmp-long p1, v0, v2

    .line 43
    .line 44
    if-eqz p1, :cond_5

    .line 45
    .line 46
    const-string p1, "Finance.Duration.Days"

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_5
    const-string p1, "Finance.Duration"

    .line 50
    .line 51
    move-wide v0, v2

    .line 52
    :goto_0
    if-eqz p3, :cond_6

    .line 53
    .line 54
    const-string p2, ".Cap"

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :cond_6
    const-wide/16 p2, 0x1

    .line 61
    .line 62
    cmp-long p2, v0, p2

    .line 63
    .line 64
    if-nez p2, :cond_7

    .line 65
    .line 66
    const-string p2, ".One"

    .line 67
    .line 68
    invoke-static {p1, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :cond_7
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    new-instance p3, Lkotlin/Pair;

    .line 77
    .line 78
    const-string v0, "num"

    .line 79
    .line 80
    invoke-direct {p3, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    filled-new-array {p3}, [Lkotlin/Pair;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-static {p2}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    sget-object p3, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 92
    .line 93
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/utils/I0;->d(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method public static final c(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/utils/I0;->e()Lcom/apple/android/music/utils/StoreLoc;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0}, Lcom/apple/android/music/utils/O0;->b(Ljava/lang/String;)Lcom/apple/android/music/utils/O0$a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1, p0, p1}, Lcom/apple/android/music/utils/I0;->b(Lcom/apple/android/music/utils/StoreLoc;Lcom/apple/android/music/utils/O0$a;Ljava/lang/String;Z)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static d(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/StoreLoc;->Companion:Lcom/apple/android/music/utils/StoreLoc$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/StoreLoc$b;->a(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :cond_0
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ljava/util/Map$Entry;

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/String;

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/String;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-static {v1, v0, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    if-eqz v2, :cond_1

    .line 65
    .line 66
    new-instance v2, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    const-string v3, "@@"

    .line 69
    .line 70
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v1, v0, p1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    return-object v1
.end method

.method public static e()Lcom/apple/android/music/utils/StoreLoc;
    .locals 3

    .line 1
    sget-object v0, Lja/c;->a:Lja/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lja/c;->s:LO2/e$a;

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/CharSequence;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    :cond_0
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->p(Ljava/lang/String;)Lcom/apple/android/music/utils/StoreLoc;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public static final f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/utils/I0;->e()Lcom/apple/android/music/utils/StoreLoc;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/utils/I0;->d(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static g(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Offer;Ljava/util/HashMap;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {p3}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-static {p4}, Lcom/apple/android/music/utils/O0;->b(Ljava/lang/String;)Lcom/apple/android/music/utils/O0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p0, p4, v0, v1}, Lcom/apple/android/music/utils/I0;->b(Lcom/apple/android/music/utils/StoreLoc;Lcom/apple/android/music/utils/O0$a;Ljava/lang/String;Z)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, ""

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    move-object v1, v2

    .line 20
    :cond_0
    const-string v3, "intropricingduration"

    .line 21
    .line 22
    invoke-interface {p3, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-static {p0, p4, v0, v1}, Lcom/apple/android/music/utils/I0;->b(Lcom/apple/android/music/utils/StoreLoc;Lcom/apple/android/music/utils/O0$a;Ljava/lang/String;Z)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    move-object v1, v2

    .line 33
    :cond_1
    const-string v3, "introPricingDuration"

    .line 34
    .line 35
    invoke-interface {p3, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPriceForDisplay()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move-object v2, v1

    .line 46
    :goto_0
    const-string v1, "introPrice"

    .line 47
    .line 48
    invoke-interface {p3, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    iget-wide v1, p4, Lcom/apple/android/music/utils/O0$a;->a:J

    .line 52
    .line 53
    const-wide/16 v3, 0x0

    .line 54
    .line 55
    cmp-long v5, v1, v3

    .line 56
    .line 57
    if-eqz v5, :cond_3

    .line 58
    .line 59
    const-string p4, ".PXY"

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    iget-wide v1, p4, Lcom/apple/android/music/utils/O0$a;->b:J

    .line 63
    .line 64
    cmp-long v5, v1, v3

    .line 65
    .line 66
    if-eqz v5, :cond_4

    .line 67
    .line 68
    const-string p4, ".PXM"

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    iget-wide v1, p4, Lcom/apple/android/music/utils/O0$a;->c:J

    .line 72
    .line 73
    cmp-long v5, v1, v3

    .line 74
    .line 75
    if-eqz v5, :cond_5

    .line 76
    .line 77
    const-string p4, ".PXW"

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    iget-wide v1, p4, Lcom/apple/android/music/utils/O0$a;->d:J

    .line 81
    .line 82
    cmp-long p4, v1, v3

    .line 83
    .line 84
    if-eqz p4, :cond_6

    .line 85
    .line 86
    const-string p4, ".PXD"

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    const-string p4, ".PX"

    .line 90
    .line 91
    move-wide v1, v3

    .line 92
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPrice()Ljava/lang/Float;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-eqz v3, :cond_7

    .line 97
    .line 98
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPrice()Ljava/lang/Float;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    const/4 v3, 0x0

    .line 103
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->b(Ljava/lang/Float;F)Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-nez p2, :cond_7

    .line 108
    .line 109
    const-string p2, "Y"

    .line 110
    .line 111
    invoke-virtual {p4, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p4

    .line 115
    :cond_7
    invoke-static {p1, p4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    const-wide/16 v3, 0x1

    .line 120
    .line 121
    cmp-long p2, v1, v3

    .line 122
    .line 123
    if-nez p2, :cond_8

    .line 124
    .line 125
    const-string p2, ".One"

    .line 126
    .line 127
    invoke-static {p1, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    sget-object p4, Lcom/apple/android/music/utils/StoreLoc;->Companion:Lcom/apple/android/music/utils/StoreLoc$b;

    .line 132
    .line 133
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {p0, p2}, Lcom/apple/android/music/utils/StoreLoc$b;->a(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result p4

    .line 140
    if-eqz p4, :cond_8

    .line 141
    .line 142
    move-object p1, p2

    .line 143
    :cond_8
    invoke-interface {p3}, Ljava/util/Map;->size()I

    .line 144
    .line 145
    .line 146
    invoke-static {p0, p1, p3}, Lcom/apple/android/music/utils/I0;->d(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-nez p1, :cond_a

    .line 151
    .line 152
    if-eqz p0, :cond_9

    .line 153
    .line 154
    const-string p1, "FUSE.UpsellBanner.Subscribe.Long"

    .line 155
    .line 156
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0

    .line 161
    :cond_9
    return-object v0

    .line 162
    :cond_a
    return-object p1
.end method

.method public static j(Landroid/content/Context;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Offer;Ljava/util/HashMap;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/I0;->e()Lcom/apple/android/music/utils/StoreLoc;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getIntroOfferPeriod()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const-string v1, "0"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {p0, p1, p2, p3, v0}, Lcom/apple/android/music/utils/I0;->g(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Offer;Ljava/util/HashMap;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getFreeTrialPeriod()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {p0, p1, p2, p3, v0}, Lcom/apple/android/music/utils/I0;->g(Lcom/apple/android/music/utils/StoreLoc;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Offer;Ljava/util/HashMap;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_2
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static final k(Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/utils/F0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/F0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/F0;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/F0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/F0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/utils/F0;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/utils/F0;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    sget-object v5, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 34
    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/utils/F0;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-boolean p1, v0, Lcom/apple/android/music/utils/F0;->b:Z

    .line 56
    .line 57
    iget-object p0, v0, Lcom/apple/android/music/utils/F0;->a:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sget-object p2, Lja/c;->a:Lja/c;

    .line 67
    .line 68
    iput-object p0, v0, Lcom/apple/android/music/utils/F0;->a:Ljava/lang/String;

    .line 69
    .line 70
    iput-boolean p1, v0, Lcom/apple/android/music/utils/F0;->b:Z

    .line 71
    .line 72
    iput v4, v0, Lcom/apple/android/music/utils/F0;->d:I

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    sget-object v2, Lja/c;->s:LO2/e$a;

    .line 82
    .line 83
    invoke-virtual {p2, v2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-ne p2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    :goto_1
    check-cast p2, Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {p2}, Lcom/apple/android/music/utils/B0;->p(Ljava/lang/String;)Lcom/apple/android/music/utils/StoreLoc;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    if-eqz p2, :cond_6

    .line 97
    .line 98
    if-nez p1, :cond_6

    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, p0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-nez p0, :cond_5

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_5
    return-object p0

    .line 111
    :cond_6
    iput-object p0, v0, Lcom/apple/android/music/utils/F0;->a:Ljava/lang/String;

    .line 112
    .line 113
    iput v3, v0, Lcom/apple/android/music/utils/F0;->d:I

    .line 114
    .line 115
    invoke-virtual {v5, v0}, Lcom/apple/android/music/utils/I0;->a(Lgi/c;)Ljava/io/Serializable;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    if-ne p2, v1, :cond_7

    .line 120
    .line 121
    :goto_2
    return-object v1

    .line 122
    :cond_7
    :goto_3
    check-cast p2, Lcom/apple/android/music/utils/StoreLoc;

    .line 123
    .line 124
    if-eqz p2, :cond_9

    .line 125
    .line 126
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, p0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-nez p0, :cond_8

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_8
    return-object p0

    .line 137
    :cond_9
    :goto_4
    const-string p0, ""

    .line 138
    .line 139
    return-object p0
.end method

.method public static final l(Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;
    .locals 7

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/utils/G0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/G0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/G0;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/G0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/G0;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/utils/G0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/utils/G0;->c:I

    .line 30
    .line 31
    sget-object v3, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 32
    .line 33
    const/4 v4, 0x3

    .line 34
    const/4 v5, 0x2

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v6, :cond_3

    .line 39
    .line 40
    if-eq v2, v5, :cond_2

    .line 41
    .line 42
    if-ne v2, v4, :cond_1

    .line 43
    .line 44
    iget-object v0, v0, Lcom/apple/android/music/utils/G0;->a:Lcom/apple/android/music/utils/StoreLoc;

    .line 45
    .line 46
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_5

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/utils/G0;->a:Lcom/apple/android/music/utils/StoreLoc;

    .line 59
    .line 60
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lja/c;->a:Lja/c;

    .line 72
    .line 73
    iput v6, v0, Lcom/apple/android/music/utils/G0;->c:I

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    sget-object v2, Lja/c;->s:LO2/e$a;

    .line 83
    .line 84
    invoke-virtual {p0, v2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-ne p0, v1, :cond_5

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->p(Ljava/lang/String;)Lcom/apple/android/music/utils/StoreLoc;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    if-eqz v2, :cond_8

    .line 98
    .line 99
    iput-object v2, v0, Lcom/apple/android/music/utils/G0;->a:Lcom/apple/android/music/utils/StoreLoc;

    .line 100
    .line 101
    iput v5, v0, Lcom/apple/android/music/utils/G0;->c:I

    .line 102
    .line 103
    invoke-virtual {v3, v0}, Lcom/apple/android/music/utils/I0;->m(Lgi/c;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-ne p0, v1, :cond_6

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_6
    :goto_2
    check-cast p0, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_7

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_7
    return-object v2

    .line 120
    :cond_8
    :goto_3
    iput-object v2, v0, Lcom/apple/android/music/utils/G0;->a:Lcom/apple/android/music/utils/StoreLoc;

    .line 121
    .line 122
    iput v4, v0, Lcom/apple/android/music/utils/G0;->c:I

    .line 123
    .line 124
    invoke-virtual {v3, v0}, Lcom/apple/android/music/utils/I0;->a(Lgi/c;)Ljava/io/Serializable;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-ne p0, v1, :cond_9

    .line 129
    .line 130
    :goto_4
    return-object v1

    .line 131
    :cond_9
    move-object v0, v2

    .line 132
    :goto_5
    check-cast p0, Lcom/apple/android/music/utils/StoreLoc;

    .line 133
    .line 134
    if-nez p0, :cond_a

    .line 135
    .line 136
    return-object v0

    .line 137
    :cond_a
    return-object p0
.end method

.method public static n(Lcom/apple/android/music/utils/StoreLoc;)V
    .locals 3

    .line 1
    const-string v0, "FUSE.ForYou.NotSubscribed.FreeTrial.CTA"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lja/a1;->a:Lja/a1;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lja/a1;->p:LO2/e$a;

    .line 17
    .line 18
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "FUSE.ForYou.NotSubscribed.NonTrial.CTA"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v2, Lja/a1;->o:LO2/e$a;

    .line 32
    .line 33
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "FUSE.UpsellBanner.Subscribe.Long"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v2, Lja/a1;->q:LO2/e$a;

    .line 47
    .line 48
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "FUSE.UpsellBanner.Subscribe.NonTrial.Short"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    sget-object v2, Lja/a1;->r:LO2/e$a;

    .line 62
    .line 63
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->v(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object v0, Lja/c;->a:Lja/c;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v1, Lja/c;->s:LO2/e$a;

    .line 80
    .line 81
    invoke-virtual {v0, v1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sget-object v1, Lja/c;->U:LO2/e$a;

    .line 97
    .line 98
    invoke-virtual {p0, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/utils/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/C0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/C0;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/C0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/C0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/utils/C0;-><init>(Lcom/apple/android/music/utils/I0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/utils/C0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/utils/C0;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 52
    .line 53
    .line 54
    iput v2, v0, Lcom/apple/android/music/utils/C0;->c:I

    .line 55
    .line 56
    invoke-static {v0}, LLb/g;->a(Lgi/c;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-ne p0, p1, :cond_3

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->p(Ljava/lang/String;)Lcom/apple/android/music/utils/StoreLoc;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-eqz p0, :cond_4

    .line 70
    .line 71
    sget-object p1, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {p0}, Lcom/apple/android/music/utils/I0;->n(Lcom/apple/android/music/utils/StoreLoc;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    .line 78
    .line 79
    return-object p0

    .line 80
    :catch_0
    :cond_4
    const/4 p0, 0x0

    .line 81
    return-object p0

    .line 82
    :catch_1
    move-exception p0

    .line 83
    throw p0
.end method

.method public final h(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/utils/D0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/D0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/D0;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/D0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/D0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/utils/D0;-><init>(Lcom/apple/android/music/utils/I0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/utils/D0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/utils/D0;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/apple/android/music/utils/D0;->a:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, v0, Lcom/apple/android/music/utils/D0;->a:Ljava/lang/String;

    .line 54
    .line 55
    iput v2, v0, Lcom/apple/android/music/utils/D0;->d:I

    .line 56
    .line 57
    invoke-static {v0}, Lcom/apple/android/music/utils/I0;->l(Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-ne p0, p2, :cond_3

    .line 62
    .line 63
    return-object p2

    .line 64
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/utils/StoreLoc;

    .line 65
    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :cond_4
    const/4 p0, 0x0

    .line 74
    return-object p0
.end method

.method public final i(Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/utils/E0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/E0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/E0;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/E0;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/E0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/utils/E0;-><init>(Lcom/apple/android/music/utils/I0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/utils/E0;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/utils/E0;->e:I

    .line 30
    .line 31
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 32
    .line 33
    const/4 v4, 0x3

    .line 34
    const/4 v5, 0x2

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v6, :cond_3

    .line 39
    .line 40
    if-eq v2, v5, :cond_2

    .line 41
    .line 42
    if-ne v2, v4, :cond_1

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/utils/E0;->b:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v2, v0, Lcom/apple/android/music/utils/E0;->a:Lcom/apple/android/music/utils/I0;

    .line 60
    .line 61
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/utils/E0;->a:Lcom/apple/android/music/utils/I0;

    .line 66
    .line 67
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    sget-object p1, Lja/c;->a:Lja/c;

    .line 75
    .line 76
    iput-object p0, v0, Lcom/apple/android/music/utils/E0;->a:Lcom/apple/android/music/utils/I0;

    .line 77
    .line 78
    iput v6, v0, Lcom/apple/android/music/utils/E0;->e:I

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    sget-object v2, Lja/c;->s:LO2/e$a;

    .line 88
    .line 89
    invoke-virtual {p1, v2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_5

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 97
    .line 98
    if-eqz p1, :cond_8

    .line 99
    .line 100
    iput-object p0, v0, Lcom/apple/android/music/utils/E0;->a:Lcom/apple/android/music/utils/I0;

    .line 101
    .line 102
    iput-object p1, v0, Lcom/apple/android/music/utils/E0;->b:Ljava/lang/String;

    .line 103
    .line 104
    iput v5, v0, Lcom/apple/android/music/utils/E0;->e:I

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/I0;->m(Lgi/c;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-ne v2, v1, :cond_6

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_6
    move-object v7, v2

    .line 114
    move-object v2, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v7

    .line 117
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_7

    .line 124
    .line 125
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->p(Ljava/lang/String;)Lcom/apple/android/music/utils/StoreLoc;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_b

    .line 130
    .line 131
    iget-object p0, p0, Lcom/apple/android/music/utils/StoreLoc;->loc:Ljava/util/Map;

    .line 132
    .line 133
    if-eqz p0, :cond_b

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_7
    move-object p0, v2

    .line 137
    :cond_8
    const/4 p1, 0x0

    .line 138
    iput-object p1, v0, Lcom/apple/android/music/utils/E0;->a:Lcom/apple/android/music/utils/I0;

    .line 139
    .line 140
    iput-object p1, v0, Lcom/apple/android/music/utils/E0;->b:Ljava/lang/String;

    .line 141
    .line 142
    iput v4, v0, Lcom/apple/android/music/utils/E0;->e:I

    .line 143
    .line 144
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/I0;->a(Lgi/c;)Ljava/io/Serializable;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-ne p1, v1, :cond_9

    .line 149
    .line 150
    :goto_3
    return-object v1

    .line 151
    :cond_9
    :goto_4
    check-cast p1, Lcom/apple/android/music/utils/StoreLoc;

    .line 152
    .line 153
    if-eqz p1, :cond_b

    .line 154
    .line 155
    iget-object p0, p1, Lcom/apple/android/music/utils/StoreLoc;->loc:Ljava/util/Map;

    .line 156
    .line 157
    if-nez p0, :cond_a

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_a
    return-object p0

    .line 161
    :cond_b
    :goto_5
    return-object v3
.end method

.method public final m(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/utils/H0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/H0;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/H0;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/H0;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/H0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/utils/H0;-><init>(Lcom/apple/android/music/utils/I0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/utils/H0;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/utils/H0;->c:I

    .line 30
    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v4, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lja/c;->a:Lja/c;

    .line 54
    .line 55
    iput v4, v0, Lcom/apple/android/music/utils/H0;->c:I

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance v1, Ljava/lang/Long;

    .line 65
    .line 66
    invoke-direct {v1, v2, v3}, Ljava/lang/Long;-><init>(J)V

    .line 67
    .line 68
    .line 69
    sget-object v5, Lja/c;->U:LO2/e$a;

    .line 70
    .line 71
    invoke-virtual {p0, v5, v1, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, p1, :cond_3

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 81
    .line 82
    .line 83
    move-result-wide p0

    .line 84
    cmp-long v0, p0, v2

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 89
    .line 90
    .line 91
    move-result-wide v0

    .line 92
    sub-long/2addr v0, p0

    .line 93
    const-wide/32 p0, 0x5265c00

    .line 94
    .line 95
    .line 96
    cmp-long p0, v0, p0

    .line 97
    .line 98
    if-lez p0, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    const/4 v4, 0x0

    .line 102
    :cond_5
    :goto_2
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0
.end method
