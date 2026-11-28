.class public LJ4/p$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LR4/g$b;

.field public final synthetic b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/model/ItemModel;

.field public final synthetic d:LJ4/p;


# direct methods
.method public constructor <init>(LJ4/p;LR4/g$b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LJ4/p$b;->d:LJ4/p;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/p$b;->a:LR4/g$b;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/p$b;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    iput-object p4, p0, LJ4/p$b;->c:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/p$b;->d:LJ4/p;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/p$b;->a:LR4/g$b;

    .line 4
    .line 5
    invoke-static {v0, v1}, LJ4/p;->d(LJ4/p;LR4/g$b;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, LJ4/p$b;->d:LJ4/p;

    .line 13
    .line 14
    invoke-static {v0}, LJ4/p;->f(LJ4/p;)Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, LO2/c;->c:LO2/c;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/16 v1, 0x12c

    .line 39
    .line 40
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, LJ4/p$b;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, LJ4/p$b$a;

    .line 51
    .line 52
    invoke-direct {v1, p0}, LJ4/p$b$a;-><init>(LJ4/p$b;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 56
    .line 57
    .line 58
    return-void
.end method
