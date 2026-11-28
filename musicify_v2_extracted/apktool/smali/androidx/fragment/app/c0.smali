.class public final synthetic Landroidx/fragment/app/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/d0;

.field public final synthetic b:Landroidx/fragment/app/d0$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/d0;Landroidx/fragment/app/d0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/c0;->a:Landroidx/fragment/app/d0;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/d0$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/c0;->a:Landroidx/fragment/app/d0;

    .line 2
    .line 3
    const-string v1, "this$0"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/d0$a;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/fragment/app/d0;->b:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 19
    .line 20
    iget-object p0, p0, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 23
    .line 24
    const-string v1, "operation.fragment.mView"

    .line 25
    .line 26
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Landroidx/fragment/app/d0$b$b;->a(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
