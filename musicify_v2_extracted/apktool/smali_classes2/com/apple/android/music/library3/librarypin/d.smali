.class public final synthetic Lcom/apple/android/music/library3/librarypin/d;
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
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/d;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/d;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/d;->c:Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/d;->d:LN8/q;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/librarypin/d;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/library3/librarypin/d;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-static {v1, v2, v3, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, v0, Lcom/apple/android/music/library3/librarypin/d;->c:Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    const/4 v5, 0x2

    .line 18
    iget-object v6, v0, Lcom/apple/android/music/library3/librarypin/d;->b:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {v3, v6, v4, v5, v2}, Lcom/apple/android/music/player/L0;->C(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;ILcom/apple/android/music/player/a1;)V

    .line 21
    .line 22
    .line 23
    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 24
    .line 25
    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY_NEXT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {v1}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 36
    .line 37
    .line 38
    move-result-object v13

    .line 39
    const-string v15, "contextualAction"

    .line 40
    .line 41
    const/16 v16, 0x0

    .line 42
    .line 43
    iget-object v7, v0, Lcom/apple/android/music/library3/librarypin/d;->d:LN8/q;

    .line 44
    .line 45
    const/4 v11, 0x0

    .line 46
    const/4 v12, 0x0

    .line 47
    const/4 v14, 0x0

    .line 48
    const/16 v17, 0x280

    .line 49
    .line 50
    invoke-static/range {v7 .. v17}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, Lcom/apple/android/music/library3/librarypin/d;->e:Loi/a;

    .line 54
    .line 55
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object v0
.end method
