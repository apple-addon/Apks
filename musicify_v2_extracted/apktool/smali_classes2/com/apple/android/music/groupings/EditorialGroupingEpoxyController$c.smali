.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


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
        "Lcom/airbnb/epoxy/i0<",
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
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->d:LN8/c$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    if-nez p3, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const-string p3, "contents"

    .line 16
    .line 17
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p2, 0x0

    .line 43
    :goto_0
    iget p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->c:I

    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->d:LN8/c$b;

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$c;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 48
    .line 49
    invoke-static {p0, p1, p3, v0, p2}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$logEditorialElementImpression(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method
