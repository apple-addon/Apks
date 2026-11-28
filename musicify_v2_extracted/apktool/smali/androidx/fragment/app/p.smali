.class public final synthetic Landroidx/fragment/app/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk5/c$b;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/t;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/p;->a:Landroidx/fragment/app/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 2

    .line 1
    sget v0, Landroidx/fragment/app/t;->b0:I

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/p;->a:Landroidx/fragment/app/t;

    .line 4
    .line 5
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroidx/fragment/app/t;->N(Landroidx/fragment/app/G;Landroidx/lifecycle/u$b;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Landroidx/fragment/app/t;->X:Landroidx/lifecycle/D;

    .line 18
    .line 19
    sget-object v0, Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method
