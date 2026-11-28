.class public final LXa/p;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LXa/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LXa/p;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LXa/p;->a:LXa/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lgi/c;)Ljava/lang/Enum;
    .locals 4

    .line 1
    instance-of v0, p2, LXa/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LXa/m;

    .line 7
    .line 8
    iget v1, v0, LXa/m;->d:I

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
    iput v1, v0, LXa/m;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LXa/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LXa/m;-><init>(LXa/p;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LXa/m;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LXa/m;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LXa/m;->a:LXa/p;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iput-object p0, v0, LXa/m;->a:LXa/p;

    .line 72
    .line 73
    iput v3, v0, LXa/m;->d:I

    .line 74
    .line 75
    invoke-interface {v2, p1, p2, v0}, Lw9/a;->u(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-ne p2, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 83
    .line 84
    if-eqz p2, :cond_4

    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_4

    .line 91
    .line 92
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 97
    .line 98
    if-eqz p1, :cond_4

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-eqz p1, :cond_4

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getFollowState()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    const/4 p1, 0x0

    .line 112
    :goto_2
    if-nez p1, :cond_5

    .line 113
    .line 114
    const-string p1, "<this>"

    .line 115
    .line 116
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 120
    .line 121
    return-object p0

    .line 122
    :cond_5
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/model/SocialProfileStatus;->fromString(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    .line 128
    .line 129
    return-object p2

    .line 130
    :catch_0
    new-instance p2, LCk/G;

    .line 131
    .line 132
    const/4 v0, 0x3

    .line 133
    invoke-direct {p2, p1, v0}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0, p2}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 140
    .line 141
    return-object p0
.end method
