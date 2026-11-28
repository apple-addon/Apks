.class public final Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->buildStandardBrickRow(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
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

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->d:LN8/c$b;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 13
    .line 14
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
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    iget p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->c:I

    .line 30
    .line 31
    iget-object p3, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->d:LN8/c$b;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->a:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController$p;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 36
    .line 37
    invoke-static {v0, p0, p2, p3, p1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$logEditorialElementImpression(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method
