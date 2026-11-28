.class public final synthetic Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->populateViews(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/t<",
        "Ljava/lang/String;",
        "Landroid/view/View;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/Integer;",
        "Ljava/lang/String;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    check-cast p4, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    check-cast p5, Ljava/lang/String;

    .line 14
    .line 15
    check-cast p6, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p6}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p6

    .line 21
    const-string v0, "p0"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "p1"

    .line 27
    .line 28
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "p2"

    .line 32
    .line 33
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 39
    .line 40
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->access$setOnClickListeners(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
