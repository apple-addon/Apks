.class public final synthetic Lׅ/mn1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/mn1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/mn1;->A:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/mn1;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/mn1;->A:Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->F:I

    .line 9
    .line 10
    const v0, 0x7f0d015b

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, v1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->m:Z

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, v1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->m:Z

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->К()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    iget-object v0, v1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/e90;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/e90;->K:Lokhttp3/OkHttpClient;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->connectionPool()Lokhttp3/ConnectionPool;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lokhttp3/ConnectionPool;->evictAll()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v0, v1, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->g:Landroid/os/HandlerThread;

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void

    .line 56
    :pswitch_1
    sget v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->F:I

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->Р()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
