.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RoonPositionAndCoverLiseter"
.end annotation


# instance fields
.field mWeak:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a([BI[B)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->lambda$updataCurrentPlayingMusicIcon$0([BI[B)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic lambda$updataCurrentPlayingMusicIcon$0([BI[B)Landroid/graphics/Bitmap;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 p2, 0x0

    .line 2
    invoke-static {p0, p2, p1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method


# virtual methods
.method public notifyPosiiotn(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$3;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$3;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public outputStart()V
    .locals 0

    return-void
.end method

.method public outputStop()V
    .locals 0

    return-void
.end method

.method public updataCurrentPlayingMusicIcon([BILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    if-eqz p3, :cond_1

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p3, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    new-instance v0, Lcom/auraudio/music/Presenter/I0;

    .line 29
    .line 30
    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/Presenter/I0;-><init>([BI)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$2;

    .line 46
    .line 47
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$2;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lja/I;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 61
    .line 62
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 69
    .line 70
    iget-object p2, p2, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const p3, 0x7f080492

    .line 77
    .line 78
    .line 79
    invoke-static {p2, p3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateCover(Landroid/graphics/Bitmap;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updataRoonSampleInfpmation()V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_1
    return-void
.end method

.method public updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 3

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz p3, :cond_1

    .line 4
    .line 5
    invoke-virtual {p3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-virtual {p3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    check-cast p3, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 19
    .line 20
    invoke-static {p3, p4}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1502(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I

    .line 21
    .line 22
    .line 23
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    check-cast p3, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 30
    .line 31
    new-instance v0, Ljava/math/BigInteger;

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v2, ""

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-direct {v0, v1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p3, v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1602(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 54
    .line 55
    .line 56
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-static {p3}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p3, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;

    .line 73
    .line 74
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$1;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;Ljava/lang/String;Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    :goto_0
    return-void
.end method

.method public updataPlaySeiingsInfomation(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$4;

    .line 30
    .line 31
    invoke-direct {v1, p0, p2, p1, p3}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$4;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method

.method public updataStreamFomatInfomation(Ljava/lang/String;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;->mWeak:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p1, p3}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance p3, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;

    .line 30
    .line 31
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter$5;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p3}, Lja/B;->subscribe(Lja/I;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method
