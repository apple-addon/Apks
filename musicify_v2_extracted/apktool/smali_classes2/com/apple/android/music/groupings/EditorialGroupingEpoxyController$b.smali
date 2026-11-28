.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lc8/a;",
        "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:I

.field public final synthetic d:LN8/c$b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->d:LN8/c$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    const-string p3, "contents"

    .line 14
    .line 15
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p2, 0x0

    .line 41
    :goto_0
    iget p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->c:I

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->d:LN8/c$b;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$b;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 46
    .line 47
    invoke-static {p0, p1, p3, v0, p2}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$logEditorialElementImpression(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
