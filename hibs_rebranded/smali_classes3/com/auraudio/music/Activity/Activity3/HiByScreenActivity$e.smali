.class public Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->a:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a([BI[B)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b([BI[B)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b([BI[B)Landroid/graphics/Bitmap;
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
    .locals 0

    return-void
.end method

.method public outputStart()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;-><init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public outputStop()V
    .locals 0

    return-void
.end method

.method public updataCurrentPlayingMusicIcon([BILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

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
    goto :goto_0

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
    new-instance v0, LB4/H1;

    .line 29
    .line 30
    invoke-direct {v0, p1, p2}, LB4/H1;-><init>([BI)V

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
    new-instance p2, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$c;

    .line 46
    .line 47
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$c;-><init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;)V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 61
    .line 62
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 69
    .line 70
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->z3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const p3, 0x7f080492

    .line 79
    .line 80
    .line 81
    invoke-static {p2, p3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->v3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Landroid/graphics/Bitmap;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_0
    return-void
.end method

.method public updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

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
    iput p4, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->a:I

    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-static {p3}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object p4

    .line 27
    invoke-virtual {p3, p4}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    new-instance p4, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;

    .line 32
    .line 33
    invoke-direct {p4, p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$b;-><init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3, p4}, Lja/B;->subscribe(Lja/I;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    return-void
.end method

.method public updataPlaySeiingsInfomation(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 19
    .line 20
    const-string p3, "playing"

    .line 21
    .line 22
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->D3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public updataStreamFomatInfomation(Ljava/lang/String;III)V
    .locals 0

    return-void
.end method
