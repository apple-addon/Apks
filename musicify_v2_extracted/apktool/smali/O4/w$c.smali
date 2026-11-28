.class public final LO4/w$c;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO4/w;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic d:LO4/w;


# direct methods
.method public constructor <init>(LO4/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/w$c;->d:LO4/w;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object p0, p0, LO4/w$c;->d:LO4/w;

    .line 2
    .line 3
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 4
    .line 5
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 6
    .line 7
    invoke-virtual {v0}, Lbi/l;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, LR4/m;->f()LO4/G;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LO4/G;->b:LR4/o;

    .line 22
    .line 23
    iget v0, v0, LR4/o;->e:I

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {p0, v0, v1}, LR4/m;->l(IZ)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method
