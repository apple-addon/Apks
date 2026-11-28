.class public abstract Lb9/Z;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lb9/Z;",
        "LYb/f;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:Lai/t;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lb9/Z$c;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lb9/Z$c;-><init>(Lb9/Z;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lb9/Z$d;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lb9/Z$d;-><init>(Lb9/Z;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lb9/Z$e;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lb9/Z$e;-><init>(Lb9/Z;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lb9/Z;->a:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    new-instance v0, LSa/t;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-direct {v0, p0, v1}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lb9/Z;->b:Lai/t;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 1

    .line 1
    const v0, -0x6231a6df

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p2, p2, 0xe

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lb9/Z;->s1(Lz0/n;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Lz0/n;->J()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onDestroyView()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LYb/f;->dismissAlertDialog()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "getViewLifecycleOwner(...)"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Lb9/Z$b;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p2, p0, v0}, Lb9/Z$b;-><init>(Lb9/Z;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public abstract s1(Lz0/n;I)V
.end method

.method public final t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lb9/Z;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 7

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    instance-of v0, p1, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p1, Lcom/apple/android/music/common/viewmodel/a$g;

    .line 14
    .line 15
    new-instance v0, Lb9/Z$a;

    .line 16
    .line 17
    const-string v5, "onErrorDialogDismissed()V"

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v1, 0x0

    .line 21
    const-class v3, Lb9/Z;

    .line 22
    .line 23
    const-string v4, "onErrorDialogDismissed"

    .line 24
    .line 25
    move-object v2, p0

    .line 26
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p1, Lcom/apple/android/music/common/viewmodel/a$g;->a:Ljava/lang/String;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/apple/android/music/common/viewmodel/a$g;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, p0, p1, v0}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 0

    .line 1
    const-string p0, "error"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/ui/modal/a;

    .line 2
    .line 3
    new-instance v1, Lb9/Y;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p3, v2}, Lb9/Y;-><init>(Ljava/lang/Object;Loi/a;I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p1, p2, v1}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
