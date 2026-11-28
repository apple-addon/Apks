.class public final synthetic Landroidx/fragment/app/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Landroidx/fragment/app/d0$b;

.field public final synthetic c:Landroidx/fragment/app/i;


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;Landroidx/fragment/app/d0$b;Landroidx/fragment/app/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/d;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/d;->b:Landroidx/fragment/app/d0$b;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/fragment/app/d;->c:Landroidx/fragment/app/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/d;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/d;->b:Landroidx/fragment/app/d0$b;

    .line 4
    .line 5
    const-string v2, "this$0"

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/fragment/app/d;->c:Landroidx/fragment/app/i;

    .line 8
    .line 9
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object p0, v1, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 22
    .line 23
    iget-object p0, p0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 24
    .line 25
    iget-object v0, v1, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 26
    .line 27
    const-string v1, "view"

    .line 28
    .line 29
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Landroidx/fragment/app/d0$b$b;->a(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method
