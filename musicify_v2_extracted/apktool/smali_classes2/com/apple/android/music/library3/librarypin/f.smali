.class public final synthetic Lcom/apple/android/music/library3/librarypin/f;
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
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/f;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/f;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/f;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/f;->d:LN8/q;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/librarypin/f;->e:Lz0/r0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/f;->e:Lz0/r0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-interface {v0, v1}, Lz0/r0;->f(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/f;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/f;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePinItemAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/library3/librarypin/f;->c:Loi/a;

    .line 15
    .line 16
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const-class v2, Lcom/apple/android/music/library3/librarypin/p;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    :cond_0
    const/16 v2, 0x24

    .line 35
    .line 36
    if-eq v1, v2, :cond_1

    .line 37
    .line 38
    packed-switch v1, :pswitch_data_0

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    goto :goto_0

    .line 43
    :pswitch_0
    const-string v1, "Artist"

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_1
    const-string v1, "Playlist"

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_2
    const-string v1, "Album"

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_3
    const-string v1, "MusicVideo"

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    :pswitch_4
    const-string v1, "Song"

    .line 56
    .line 57
    :goto_0
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 58
    .line 59
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 60
    .line 61
    const-string v2, "SetPinActionGoTo"

    .line 62
    .line 63
    invoke-static {v2, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const-string v10, "contextualAction"

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/f;->d:LN8/q;

    .line 79
    .line 80
    const/4 v6, 0x0

    .line 81
    const/4 v7, 0x0

    .line 82
    const/4 v9, 0x0

    .line 83
    const/16 v12, 0x280

    .line 84
    .line 85
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method
