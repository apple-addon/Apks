.class public final synthetic Lx2/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Lx2/j;

.field public final synthetic b:Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;


# direct methods
.method public synthetic constructor <init>(Lx2/j;Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx2/i;->a:Lx2/j;

    .line 5
    .line 6
    iput-object p2, p0, Lx2/i;->b:Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lx2/i;->a:Lx2/j;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lx2/i;->b:Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lx2/j;->a(Lx2/k;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
