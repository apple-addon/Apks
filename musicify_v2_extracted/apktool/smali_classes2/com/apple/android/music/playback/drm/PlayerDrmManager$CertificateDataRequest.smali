.class final Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;
.super Lcom/apple/android/music/playback/drm/model/DrmRequest;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/drm/PlayerDrmManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "CertificateDataRequest"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u000cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u0008\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;",
        "Lcom/apple/android/music/playback/drm/model/DrmRequest;",
        "certificateUrl",
        "",
        "keyFormatVersion",
        "<init>",
        "(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;)V",
        "getCertificateUrl",
        "()Ljava/lang/String;",
        "getKeyFormatVersion",
        "run",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final certificateUrl:Ljava/lang/String;

.field private final keyFormatVersion:Ljava/lang/String;

.field final synthetic this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "certificateUrl"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "keyFormatVersion"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 12
    .line 13
    const-string p1, "0"

    .line 14
    .line 15
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->certificateUrl:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p3, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->keyFormatVersion:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final getCertificateUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->certificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyFormatVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->keyFormatVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public run(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    sget-object p1, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->RUNNING:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V

    .line 65
    .line 66
    .line 67
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmSession$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->certificateUrl:Ljava/lang/String;

    .line 79
    .line 80
    iget-object v4, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->keyFormatVersion:Ljava/lang/String;

    .line 81
    .line 82
    iput-object p0, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->L$0:Ljava/lang/Object;

    .line 83
    .line 84
    iput v3, v0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest$run$1;->label:I

    .line 85
    .line 86
    invoke-interface {p1, v2, v4, v0}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;->provisionCertificate(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p1, v1, :cond_3

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_3
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getCoroutineScope$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)LNj/G;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, LNj/H;->f(LNj/G;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmHandler$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Landroid/os/Handler;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 114
    .line 115
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getMESSAGE_INITIALIZATION_COMPLETE$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 120
    .line 121
    .line 122
    sget-object p1, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->COMPLETE:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 123
    .line 124
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 125
    .line 126
    .line 127
    goto :goto_3

    .line 128
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->getErrorCount()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    add-int/2addr v0, v3

    .line 133
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setErrorCount(I)V

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$CertificateDataRequest;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 137
    .line 138
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setErrorCause(Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;->ERROR:Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;

    .line 148
    .line 149
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/drm/model/DrmRequest;->setRequestStatus(Lcom/apple/android/music/playback/drm/model/DrmRequest$Status;)V

    .line 150
    .line 151
    .line 152
    instance-of p0, p1, Ljava/util/concurrent/CancellationException;

    .line 153
    .line 154
    if-nez p0, :cond_4

    .line 155
    .line 156
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0

    .line 159
    :cond_4
    throw p1
.end method
