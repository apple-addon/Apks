.class public final Lee/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg7/e;Landroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lee/j;->a:Ljava/lang/Object;

    iput-object p2, p0, Lee/j;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lme/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lme/a;->b:Landroid/net/Uri;

    :goto_0
    iput-object p1, p0, Lee/j;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a([B)[B
    .locals 8

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    iget-object v1, p0, Lee/j;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lg7/e;

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lee/j;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Landroid/content/Context;

    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 21
    .line 22
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;

    .line 26
    .line 27
    new-instance v4, LY9/h;

    .line 28
    .line 29
    const/4 v5, 0x3

    .line 30
    invoke-direct {v4, v2, v5, v0}, LY9/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v3, p0, p1, v4}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;-><init>(Landroid/content/Context;[BLoi/l;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->generateChallenge()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->acquire()V

    .line 40
    .line 41
    .line 42
    iget-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    check-cast v0, [B

    .line 47
    .line 48
    array-length v0, v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

    .line 52
    .line 53
    new-instance v4, Ljava/lang/Exception;

    .line 54
    .line 55
    iget-object v5, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v5, [B

    .line 58
    .line 59
    if-eqz v5, :cond_1

    .line 60
    .line 61
    array-length v5, v5

    .line 62
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/4 v5, 0x0

    .line 68
    :goto_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v7, "Invalid license challenge size: "

    .line 71
    .line 72
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->getLastFailure()Ljava/lang/Exception;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-direct {v4, v5, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Lrg/b$a;

    .line 90
    .line 91
    invoke-direct {v3}, Lrg/b$a;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, LGj/w;->w([B)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v5, "pssh"

    .line 103
    .line 104
    invoke-virtual {v3, v5, p1}, Lrg/b$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, p0, v4, v3}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;->recordNonFatal(Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    iget-object p0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 111
    .line 112
    if-eqz p0, :cond_3

    .line 113
    .line 114
    move-object p1, p0

    .line 115
    check-cast p1, [B

    .line 116
    .line 117
    array-length p1, p1

    .line 118
    :cond_3
    check-cast p0, [B

    .line 119
    .line 120
    if-eqz p0, :cond_4

    .line 121
    .line 122
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-static {p1}, LGj/w;->w([B)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    return-object p0

    .line 130
    :cond_4
    new-array p0, v1, [B

    .line 131
    .line 132
    return-object p0
.end method
