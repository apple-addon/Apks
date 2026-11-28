.class public final LO4/t;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LR4/d;


# direct methods
.method public constructor <init>(LO4/s;)V
    .locals 2

    const-string v0, "entry"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LR4/d;

    .line 3
    iget-object v1, p1, LO4/s;->b:LO4/G;

    .line 4
    iget-object v1, v1, LO4/G;->b:LR4/o;

    .line 5
    iget v1, v1, LR4/o;->e:I

    .line 6
    invoke-direct {v0, p1, v1}, LR4/d;-><init>(LO4/s;I)V

    iput-object v0, p0, LO4/t;->a:LR4/d;

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    const-class v0, LO4/t;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 9
    new-instance v0, LR4/d;

    invoke-direct {v0, p1}, LR4/d;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, LO4/t;->a:LR4/d;

    return-void
.end method
