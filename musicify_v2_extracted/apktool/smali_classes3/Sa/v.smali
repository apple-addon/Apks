.class public final synthetic LSa/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSa/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSa/v;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LSa/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/model/Song;

    .line 7
    .line 8
    const-string v0, "enrichedSong"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/player/e;->d:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v1, Lcom/apple/android/music/player/d;

    .line 16
    .line 17
    iget-object v2, p0, LSa/v;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Ljava/lang/String;

    .line 20
    .line 21
    iget-object p0, p0, LSa/v;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lz3/y;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v1, p1, v2, p0, v3}, Lcom/apple/android/music/player/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 36
    .line 37
    iget-object v0, p0, LSa/v;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;

    .line 40
    .line 41
    iget-object p0, p0, LSa/v;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 44
    .line 45
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->d(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    iget-object v0, p0, LSa/v;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 63
    .line 64
    iget-object p0, p0, LSa/v;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 67
    .line 68
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->f(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)Lkotlin/Unit;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
