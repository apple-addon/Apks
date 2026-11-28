.class public LJ4/p$a;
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

.field public final synthetic b:Lcom/auraudio/music/smartplayer/model/ItemModel;

.field public final synthetic c:LJ4/p;


# direct methods
.method public constructor <init>(LJ4/p;LR4/g$b;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LJ4/p$a;->c:LJ4/p;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/p$a;->a:LR4/g$b;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/p$a;->b:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/p$a;->c:LJ4/p;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/p$a;->a:LR4/g$b;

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
    iget-object v0, p0, LJ4/p$a;->c:LJ4/p;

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
    iget-object v1, p0, LJ4/p$a;->b:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f08048d

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, LI2/b;->y0(I)LI2/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/16 v1, 0x12c

    .line 42
    .line 43
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, LJ4/p$a$a;

    .line 48
    .line 49
    invoke-direct {v1, p0}, LJ4/p$a$a;-><init>(LJ4/p$a;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 53
    .line 54
    .line 55
    return-void
.end method
