.class public final Lcom/apple/android/music/library/fragments/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/Q;->a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/Q;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const-string v0, "unpinItem"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/Q;->a:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->A1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->pin:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 16
    .line 17
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->UNPIN:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/Q;->b:Landroid/content/Context;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    const-string v9, "contextualAction"

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0
.end method
