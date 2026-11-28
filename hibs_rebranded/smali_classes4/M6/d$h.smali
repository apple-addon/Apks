.class public LM6/d$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LM6/d;",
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
            "LM6/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/d$h;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a([BI[B)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM6/d$h;->b([BI[B)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic b([BI[B)Landroid/graphics/Bitmap;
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

    .line 1
    return-void
.end method

.method public outputStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public outputStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public updataCurrentPlayingMusicIcon([BILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/d$h;->a:Ljava/lang/ref/WeakReference;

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
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p3, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    new-instance v0, LM6/f;

    .line 28
    .line 29
    invoke-direct {v0, p1, p2}, LM6/f;-><init>([BI)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance p2, LM6/d$h$a;

    .line 45
    .line 46
    invoke-direct {p2, p0}, LM6/d$h$a;-><init>(LM6/d$h;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lja/I;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object p1, p0, LM6/d$h;->a:Ljava/lang/ref/WeakReference;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, LM6/d;

    .line 60
    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-static {p1, p2}, LM6/d;->B1(LM6/d;Landroid/graphics/Bitmap;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    :goto_0
    return-void
.end method

.method public updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public updataPlaySeiingsInfomation(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public updataStreamFomatInfomation(Ljava/lang/String;III)V
    .locals 0

    .line 1
    return-void
.end method
