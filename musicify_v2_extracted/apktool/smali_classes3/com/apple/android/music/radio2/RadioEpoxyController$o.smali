.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildGalileoRadioStations(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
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
.field public final synthetic a:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$o;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$o;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$o;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$o;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$o;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 10
    .line 11
    iget p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$o;->c:I

    .line 12
    .line 13
    const/4 p3, 0x0

    .line 14
    invoke-static {p1, p2, p0, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$logEditorialElementImpression(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
