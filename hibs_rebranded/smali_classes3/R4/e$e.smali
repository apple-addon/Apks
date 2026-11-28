.class public LR4/e$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LR4/e;


# direct methods
.method public constructor <init>(LR4/e;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LR4/e$e;->b:LR4/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, LR4/e$e;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, LR4/e$e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    goto :goto_1

    .line 7
    :pswitch_0
    iget-object v0, p0, LR4/e$e;->b:LR4/e;

    .line 8
    .line 9
    invoke-static {v0, p1}, LR4/e;->i(LR4/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :pswitch_1
    iget-object v0, p0, LR4/e$e;->b:LR4/e;

    .line 14
    .line 15
    invoke-static {v0, p1}, LR4/e;->h(LR4/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :pswitch_2
    iget-object v0, p0, LR4/e$e;->b:LR4/e;

    .line 20
    .line 21
    invoke-static {v0, p1}, LR4/e;->g(LR4/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :pswitch_3
    iget-object v0, p0, LR4/e$e;->b:LR4/e;

    .line 26
    .line 27
    invoke-static {v0, p1}, LR4/e;->f(LR4/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :pswitch_4
    iget-object v0, p0, LR4/e$e;->b:LR4/e;

    .line 32
    .line 33
    invoke-static {v0, p1}, LR4/e;->e(LR4/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :pswitch_5
    iget-object v0, p0, LR4/e$e;->b:LR4/e;

    .line 38
    .line 39
    invoke-static {v0, p1}, LR4/e;->c(LR4/e;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-ge v0, v1, :cond_0

    .line 48
    .line 49
    iget-object v1, p0, LR4/e$e;->b:LR4/e;

    .line 50
    .line 51
    invoke-static {v1}, LR4/e;->b(LR4/e;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 60
    .line 61
    iget-object v2, p0, LR4/e$e;->b:LR4/e;

    .line 62
    .line 63
    invoke-static {v2, v1}, LR4/e;->d(LR4/e;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Landroid/media/MediaMetadata;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v2, p0, LR4/e$e;->b:LR4/e;

    .line 68
    .line 69
    invoke-virtual {v2, v1}, LR4/e;->J(Landroid/media/MediaMetadata;)V

    .line 70
    .line 71
    .line 72
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    :goto_1
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
