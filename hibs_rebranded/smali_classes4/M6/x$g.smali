.class public LM6/x$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation


# instance fields
.field public a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LM6/x;",
            ">;"
        }
    .end annotation
.end field

.field public b:Loa/c;


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "LM6/x;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/x$g;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LM6/x$g;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x$g;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LM6/x$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/x$g;->c()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/x$g;->b:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/x$g;->b:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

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
    .locals 0

    .line 1
    return-void
.end method

.method public updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 8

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
    new-instance v7, LM6/x$g$a;

    .line 19
    .line 20
    move-object v1, v7

    .line 21
    move-object v2, p0

    .line 22
    move-object v3, p1

    .line 23
    move-object v4, p2

    .line 24
    move-object v5, p3

    .line 25
    move v6, p4

    .line 26
    invoke-direct/range {v1 .. v6}, LM6/x$g$a;-><init>(LM6/x$g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v7}, Lja/B;->subscribe(Lja/I;)V

    .line 30
    .line 31
    .line 32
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
    iget-object p2, p0, LM6/x$g;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p2, 0x0

    .line 13
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p2, p3}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    new-instance p3, LM6/x$g$b;

    .line 30
    .line 31
    invoke-direct {p3, p0, p1, p4}, LM6/x$g$b;-><init>(LM6/x$g;Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p3}, Lja/B;->subscribe(Lja/I;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method
