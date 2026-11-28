.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$s;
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
.field public final synthetic Y:Lcom/apple/android/music/radio2/RadioEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$s;->Y:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/C0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V
    .locals 1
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
    instance-of p1, p2, Lcom/apple/android/music/C0;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/C0;->V:Ljava/util/List;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_0

    .line 23
    .line 24
    check-cast p2, Lcom/apple/android/music/C0;

    .line 25
    .line 26
    iget-object p1, p2, Lcom/apple/android/music/C0;->V:Ljava/util/List;

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$s;->Y:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 34
    .line 35
    invoke-static {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMEpoxyVisRegistry$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Lc8/c;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lc8/c;->a()V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final bridge synthetic f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioEpoxyController$s;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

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
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController$s;->J(Lcom/airbnb/epoxy/l$a;Lcom/airbnb/epoxy/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
