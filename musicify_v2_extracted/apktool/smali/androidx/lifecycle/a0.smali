.class public final synthetic Landroidx/lifecycle/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Lkotlin/jvm/internal/F;

.field public final synthetic c:Landroidx/lifecycle/MediatorLiveData;


# direct methods
.method public synthetic constructor <init>(Loi/l;Lkotlin/jvm/internal/F;Landroidx/lifecycle/MediatorLiveData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/lifecycle/a0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/lifecycle/a0;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/lifecycle/a0;->c:Landroidx/lifecycle/MediatorLiveData;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/a0;->a:Loi/l;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/lifecycle/H;

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/lifecycle/a0;->b:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iget-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 12
    .line 13
    if-eq v1, p1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/lifecycle/a0;->c:Landroidx/lifecycle/MediatorLiveData;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v1, Landroidx/lifecycle/H;

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    new-instance v0, LSb/F5;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-direct {v0, p0, v1}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Landroidx/lifecycle/Transformations$sam$androidx_lifecycle_Observer$0;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Landroidx/lifecycle/Transformations$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, v1}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
