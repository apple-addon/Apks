.class public final synthetic Lcom/apple/android/music/profiles/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/profiles/a0;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/profiles/a0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/profiles/a0;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/F0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/profiles/a0;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/profiles/a0;->b:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    if-ne p3, v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/profiles/a0;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p1, p2, p0, p3, v0}, Lcom/apple/android/music/profiles/X;->onConfigureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, p2}, Lcom/apple/android/music/profiles/X;->onAddToCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {p1, p2}, Lcom/apple/android/music/profiles/X;->onLogItemDurationOnScreenById(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, p2}, Lcom/apple/android/music/profiles/X;->onRemoveFromCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
