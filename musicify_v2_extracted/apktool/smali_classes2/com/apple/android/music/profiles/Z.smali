.class public final synthetic Lcom/apple/android/music/profiles/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/profiles/Z;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/profiles/Z;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/profiles/Z;->c:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/A1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/profiles/Z;->c:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/profiles/Z;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    const/4 v1, 0x0

    .line 11
    if-ne p3, v0, :cond_2

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/profiles/Z;->a:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-interface {p1, p0, p2}, Lcom/apple/android/music/profiles/X;->onConfigureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    if-eqz p2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :cond_1
    invoke-interface {p1, v1}, Lcom/apple/android/music/profiles/X;->onAddToCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    if-eqz p2, :cond_3

    .line 33
    .line 34
    invoke-interface {p1, p2}, Lcom/apple/android/music/profiles/X;->onLogItemDurationOnScreen(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    if-eqz p2, :cond_4

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :cond_4
    invoke-interface {p1, v1}, Lcom/apple/android/music/profiles/X;->onRemoveFromCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
