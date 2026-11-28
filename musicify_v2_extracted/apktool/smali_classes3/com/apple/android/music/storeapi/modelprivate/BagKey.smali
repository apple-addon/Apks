.class public final Lcom/apple/android/music/storeapi/modelprivate/BagKey;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;,
        Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\'\u001a\u00020(H\u0016J\u0013\u0010)\u001a\u00020\u00182\u0008\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010+\u001a\u00020\u0007H\u0016R\u0018\u0010\u0006\u001a\n \u0008*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\u0011\u0010#\u001a\u00020$\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008%\u0010&\u00a8\u0006."
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey;",
        "",
        "builder",
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;",
        "<init>",
        "(Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;)V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "accountId",
        "",
        "getAccountId",
        "()Ljava/lang/Long;",
        "setAccountId",
        "(Ljava/lang/Long;)V",
        "Ljava/lang/Long;",
        "type",
        "Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;",
        "getType",
        "()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;",
        "setType",
        "(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V",
        "customBag",
        "",
        "getCustomBag",
        "()Ljava/lang/Boolean;",
        "setCustomBag",
        "(Ljava/lang/Boolean;)V",
        "Ljava/lang/Boolean;",
        "storeIdentifier",
        "getStoreIdentifier",
        "()Ljava/lang/String;",
        "setStoreIdentifier",
        "(Ljava/lang/String;)V",
        "varyHeaders",
        "Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "getVaryHeaders",
        "()Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "hashCode",
        "",
        "equals",
        "other",
        "toString",
        "Companion",
        "Builder",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private accountId:Ljava/lang/Long;

.field private customBag:Ljava/lang/Boolean;

.field private storeIdentifier:Ljava/lang/String;

.field private type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

.field private final varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->Companion:Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;)V
    .locals 2

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v0, "BagKey"

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 14
    .line 15
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->getAccountId$StoreApi_musicRelease()Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->getType$StoreApi_musicRelease()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->getCustomBag$StoreApi_musicRelease()Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->getStoreIdentifier$StoreApi_musicRelease()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->getVaryHeaders$StoreApi_musicRelease()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public static synthetic a(Lkotlin/Pair;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->hashCode$lambda$0(Lkotlin/Pair;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final hashCode$lambda$0(Lkotlin/Pair;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "{it.first}{it.second}"

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_5

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    goto/16 :goto_5

    .line 11
    .line 12
    :cond_1
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_a

    .line 23
    .line 24
    iget-object v1, p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_a

    .line 33
    .line 34
    iget-object v1, p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-static {v1, v2, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_a

    .line 44
    .line 45
    iget-object v1, p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 48
    .line 49
    if-ne v1, v2, :cond_a

    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_9

    .line 62
    .line 63
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Lkotlin/Pair;

    .line 68
    .line 69
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget-object v4, p1, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 80
    .line 81
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    move v5, v0

    .line 86
    :cond_3
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_8

    .line 91
    .line 92
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    check-cast v6, Lkotlin/Pair;

    .line 97
    .line 98
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    check-cast v7, Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {v7, v2}, LGj/w;->t(Ljava/lang/String;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-nez v7, :cond_4

    .line 109
    .line 110
    move v7, v3

    .line 111
    goto :goto_1

    .line 112
    :cond_4
    move v7, v0

    .line 113
    :goto_1
    if-eqz v7, :cond_7

    .line 114
    .line 115
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    instance-of v9, v8, Ljava/lang/String;

    .line 120
    .line 121
    if-eqz v9, :cond_5

    .line 122
    .line 123
    check-cast v8, Ljava/lang/String;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_5
    const/4 v8, 0x0

    .line 127
    :goto_2
    if-eqz v8, :cond_6

    .line 128
    .line 129
    const-string v9, "null cannot be cast to non-null type kotlin.String"

    .line 130
    .line 131
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    move-object v9, v1

    .line 135
    check-cast v9, Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {v8, v9}, LGj/w;->t(Ljava/lang/String;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-nez v8, :cond_6

    .line 142
    .line 143
    move v8, v3

    .line 144
    goto :goto_3

    .line 145
    :cond_6
    move v8, v0

    .line 146
    :goto_3
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_7
    move v8, v0

    .line 158
    :goto_4
    if-eqz v7, :cond_3

    .line 159
    .line 160
    if-nez v8, :cond_3

    .line 161
    .line 162
    move v5, v3

    .line 163
    goto :goto_0

    .line 164
    :cond_8
    if-eqz v5, :cond_2

    .line 165
    .line 166
    :goto_5
    return v0

    .line 167
    :cond_9
    return v3

    .line 168
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    return v0
.end method

.method public final getAccountId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCustomBag()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVaryHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 10
    .line 11
    new-instance v8, Lb0/A;

    .line 12
    .line 13
    const/4 p0, 0x5

    .line 14
    invoke-direct {v8, p0}, Lb0/A;-><init>(I)V

    .line 15
    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/16 v9, 0x1f

    .line 21
    .line 22
    invoke-static/range {v4 .. v9}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    filled-new-array {v0, v1, v2, v3, p0}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public final setAccountId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setCustomBag(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setStoreIdentifier(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setType(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->accountId:Ljava/lang/Long;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->customBag:Ljava/lang/Boolean;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->storeIdentifier:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 14
    .line 15
    new-instance v5, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, " accountId: "

    .line 24
    .line 25
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, " type: "

    .line 32
    .line 33
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, " customBag: "

    .line 40
    .line 41
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, " storeIdentifier: "

    .line 48
    .line 49
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, " varyHeaders: "

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method
