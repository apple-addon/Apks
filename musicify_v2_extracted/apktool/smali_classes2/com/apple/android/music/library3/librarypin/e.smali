.class public final synthetic Lcom/apple/android/music/library3/librarypin/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/apple/android/music/library/model/LibraryState;

.field public final synthetic d:LN8/q;

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;LN8/q;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/e;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/e;->c:Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/e;->d:LN8/q;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/librarypin/e;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {v0, v1, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/e;->c:Lcom/apple/android/music/library/model/LibraryState;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/apple/android/music/library3/librarypin/e;->b:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v2, v3, v1}, Lcom/apple/android/music/player/L0;->b(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 21
    .line 22
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY_AFTER:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 33
    .line 34
    .line 35
    move-result-object v10

    .line 36
    const-string v12, "contextualAction"

    .line 37
    .line 38
    const/4 v13, 0x0

    .line 39
    iget-object v4, p0, Lcom/apple/android/music/library3/librarypin/e;->d:LN8/q;

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    const/16 v14, 0x280

    .line 45
    .line 46
    invoke-static/range {v4 .. v14}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/e;->e:Loi/a;

    .line 50
    .line 51
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
