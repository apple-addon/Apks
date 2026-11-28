.class public Landroidx/fragment/app/i$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Landroidx/fragment/app/d0$b;

.field public final b:Lr2/d;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/d0$b;Lr2/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/i$b;->b:Lr2/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/i$b;->b:Lr2/d;

    .line 4
    .line 5
    iget-object v1, v0, Landroidx/fragment/app/d0$b;->e:Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-interface {v1, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/d0$b;->b()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final b()Z
    .locals 3

    .line 1
    sget-object v0, Landroidx/fragment/app/d0$b$b;->Companion:Landroidx/fragment/app/d0$b$b$a;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/i$b;->a:Landroidx/fragment/app/d0$b;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 6
    .line 7
    iget-object v1, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 8
    .line 9
    const-string v2, "operation.fragment.mView"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {v1}, Landroidx/fragment/app/d0$b$b$a;->a(Landroid/view/View;)Landroidx/fragment/app/d0$b$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object p0, p0, Landroidx/fragment/app/d0$b;->a:Landroidx/fragment/app/d0$b$b;

    .line 22
    .line 23
    if-eq v0, p0, :cond_1

    .line 24
    .line 25
    sget-object v1, Landroidx/fragment/app/d0$b$b;->VISIBLE:Landroidx/fragment/app/d0$b$b;

    .line 26
    .line 27
    if-eq v0, v1, :cond_0

    .line 28
    .line 29
    if-eq p0, v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 35
    return p0
.end method
