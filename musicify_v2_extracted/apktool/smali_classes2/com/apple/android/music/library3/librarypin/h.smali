.class public final synthetic Lcom/apple/android/music/library3/librarypin/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryViewModel;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Loi/a;

.field public final synthetic d:LN8/q;

.field public final synthetic e:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;LN8/q;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/h;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/h;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/h;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/h;->d:LN8/q;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/librarypin/h;->e:Lz0/r0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/h;->e:Lz0/r0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-interface {v0, v1}, Lz0/r0;->f(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/h;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/h;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePinItemAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/library3/librarypin/h;->c:Loi/a;

    .line 15
    .line 16
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 20
    .line 21
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    const-string v10, "contextualAction"

    .line 32
    .line 33
    const/4 v11, 0x0

    .line 34
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/h;->d:LN8/q;

    .line 35
    .line 36
    const-string v5, "SetPinActionShuffle"

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    const/16 v12, 0x280

    .line 42
    .line 43
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
