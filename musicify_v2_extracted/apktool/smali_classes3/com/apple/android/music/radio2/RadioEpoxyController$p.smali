.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$p;
.super Lcom/apple/android/music/C0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildGalileoRadioStations(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic Y:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic Z:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic a0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b0:Lcom/apple/android/music/mediaapi/models/RadioStation;

.field public final synthetic c0:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
            ">;",
            "Lcom/apple/android/music/radio2/RadioEpoxyController;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/RadioStation;",
            "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Y:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Z:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->a0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->b0:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->c0:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/C0;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final bridge synthetic E(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->N(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F(Lcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    const-string v0, "holder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    const-string v0, "getDataBinding(...)"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Y:Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Z:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 22
    .line 23
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$cleanupVideoForStation(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/l$a;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/l;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    const-string v1, "getDataBinding(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Z:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 17
    .line 18
    invoke-static {v2, p0, p2, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$modelNeedsVideoPreparation(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    iget-object v5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->b0:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 28
    .line 29
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    iget-object v3, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 33
    .line 34
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v6, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->c0:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->a0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    const/4 v7, 0x1

    .line 42
    const-string v8, "PowerSwooshItem"

    .line 43
    .line 44
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$prepareVideoForStation(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Y:Lkotlin/jvm/internal/F;

    .line 49
    .line 50
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 51
    .line 52
    :cond_0
    instance-of p1, p2, Lcom/apple/android/music/C0;

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/C0;->V:Ljava/util/List;

    .line 57
    .line 58
    if-eqz p0, :cond_1

    .line 59
    .line 60
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    const/4 p1, 0x1

    .line 65
    if-ne p0, p1, :cond_1

    .line 66
    .line 67
    check-cast p2, Lcom/apple/android/music/C0;

    .line 68
    .line 69
    iget-object p0, p2, Lcom/apple/android/music/C0;->V:Ljava/util/List;

    .line 70
    .line 71
    if-nez p0, :cond_1

    .line 72
    .line 73
    invoke-static {}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMEpoxyVisRegistry$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Lc8/c;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Lc8/c;->a()V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
.end method

.method public final N(Lcom/airbnb/epoxy/l$a;)V
    .locals 8

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    const-string p1, "getDataBinding(...)"

    .line 9
    .line 10
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const-string v7, "PowerSwooshItem"

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Z:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->a0:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    iget-object v4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->b0:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 21
    .line 22
    iget-object v5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->c0:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 23
    .line 24
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$prepareVideoForStation(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Y:Lkotlin/jvm/internal/F;

    .line 29
    .line 30
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 31
    .line 32
    return-void
.end method

.method public final bridge synthetic f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic u(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->N(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final v(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    const-string v0, "holder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    const-string v0, "getDataBinding(...)"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Y:Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;->Z:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 22
    .line 23
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$cleanupVideoForStation(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
