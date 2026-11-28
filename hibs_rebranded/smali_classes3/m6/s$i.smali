.class public Lm6/s$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm6/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$i;->a:Lm6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 3
    .param p1    # Landroid/os/Message;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v1, p0, Lm6/s$i;->a:Lm6/s;

    .line 11
    .line 12
    invoke-static {v1}, Lm6/s;->T1(Lm6/s;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, Lm6/s$i$a;

    .line 17
    .line 18
    invoke-direct {v2, p0}, Lm6/s$i$a;-><init>(Lm6/s$i;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getToken(Ljava/lang/String;Lc6/a;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lm6/s$i;->a:Lm6/s;

    .line 32
    .line 33
    invoke-static {v1}, Lm6/s;->T1(Lm6/s;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lm6/s$i$b;

    .line 38
    .line 39
    invoke-direct {v2, p0}, Lm6/s$i$b;-><init>(Lm6/s$i;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getToken(Ljava/lang/String;Lc6/a;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return v0
.end method
