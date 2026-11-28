.class public final synthetic LO/r;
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
    iput p2, p0, LO/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LO/r;->c:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, LO/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LO/r;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ", "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LO/r;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 43
    .line 44
    const-string v0, "it"

    .line 45
    .line 46
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LO/r;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lz0/t0;

    .line 52
    .line 53
    invoke-interface {v0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, LO/r;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const/4 p1, 0x1

    .line 65
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setHasProfileChanged(Z)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_1
    iget-object v0, p0, LO/r;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 74
    .line 75
    check-cast p1, Lo5/a;

    .line 76
    .line 77
    iget-object p0, p0, LO/r;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;

    .line 80
    .line 81
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->h(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 87
    .line 88
    const-string v0, "listener"

    .line 89
    .line 90
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, LO/r;->b:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, LY9/f;

    .line 96
    .line 97
    iget-object p0, p0, LO/r;->c:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 100
    .line 101
    invoke-interface {p1, v0, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_3
    check-cast p1, Ljava/lang/Throwable;

    .line 108
    .line 109
    iget-object p1, p0, LO/r;->b:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, LO/s;

    .line 112
    .line 113
    iget-object p1, p1, LO/s;->a:LB0/c;

    .line 114
    .line 115
    iget-object p0, p0, LO/r;->c:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p0, LO/w$a;

    .line 118
    .line 119
    invoke-virtual {p1, p0}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
