.class public final LR4/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Landroid/os/Bundle;

.field public final d:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(LO4/s;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object v0, p1, LO4/s;->f:Ljava/lang/String;

    iput-object v0, p0, LR4/d;->a:Ljava/lang/String;

    .line 3
    iput p2, p0, LR4/d;->b:I

    .line 4
    iget-object p1, p1, LO4/s;->h:LR4/c;

    invoke-virtual {p1}, LR4/c;->a()Landroid/os/Bundle;

    move-result-object p2

    .line 5
    iput-object p2, p0, LR4/d;->c:Landroid/os/Bundle;

    const/4 p2, 0x0

    .line 6
    new-array v0, p2, [Lkotlin/Pair;

    .line 7
    invoke-static {v0, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lkotlin/Pair;

    invoke-static {p2}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p2

    .line 8
    iput-object p2, p0, LR4/d;->d:Landroid/os/Bundle;

    .line 9
    iget-object p0, p1, LR4/c;->h:Lk5/d;

    invoke-virtual {p0, p2}, Lk5/d;->b(Landroid/os/Bundle;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 2

    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    const-string v0, "nav-entry-state:id"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 12
    iput-object v1, p0, LR4/d;->a:Ljava/lang/String;

    .line 13
    const-string v0, "nav-entry-state:destination-id"

    invoke-static {v0, p1}, Lk5/b;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    move-result v0

    iput v0, p0, LR4/d;->b:I

    .line 14
    const-string v0, "nav-entry-state:args"

    invoke-static {v0, p1}, Lk5/b;->b(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0

    iput-object v0, p0, LR4/d;->c:Landroid/os/Bundle;

    .line 15
    const-string v0, "nav-entry-state:saved-state"

    invoke-static {v0, p1}, Lk5/b;->b(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    iput-object p1, p0, LR4/d;->d:Landroid/os/Bundle;

    return-void

    .line 16
    :cond_0
    invoke-static {v0}, LB3/h;->n(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method
