.class public final Lׅ/r11;
.super Landroid/media/VolumeProvider;
.source "_"


# instance fields
.field public B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/r11;->В:I

    invoke-direct {p0, p1, p2, p3}, Landroid/media/VolumeProvider;-><init>(III)V

    return-void
.end method

.method public constructor <init>(Lׅ/h00;III)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/r11;->В:I

    .line 2
    iput-object p1, p0, Lׅ/r11;->B:Ljava/lang/Object;

    invoke-direct {p0, p2, p3, p4}, Landroid/media/VolumeProvider;-><init>(III)V

    return-void
.end method


# virtual methods
.method public final onAdjustVolume(I)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/r11;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/r11;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/h00;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/ft0;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lׅ/aa0;

    .line 17
    .line 18
    iget-object v1, v1, Lׅ/aa0;->В:Lׅ/x90;

    .line 19
    .line 20
    new-instance v2, Lׅ/y90;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-direct {v2, v0, p1, v3}, Lׅ/y90;-><init>(Lׅ/h00;II)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    invoke-virtual {p0}, Landroid/media/VolumeProvider;->getCurrentVolume()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    add-int/2addr v0, p1

    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {p0}, Landroid/media/VolumeProvider;->getMaxVolume()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-static {v0, v1, v2}, Lkotlin/text/CharsKt;->А(III)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v1, p0, Lׅ/r11;->B:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Lׅ/wv;

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    if-nez p1, :cond_0

    .line 51
    .line 52
    const/16 p1, 0x46

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/16 p1, 0xc4

    .line 56
    .line 57
    :goto_0
    const/4 v2, 0x0

    .line 58
    invoke-virtual {v1, v0, p1, v2}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Landroid/media/VolumeProvider;->setCurrentVolume(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSetVolumeTo(I)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/r11;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/r11;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/h00;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/ft0;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lׅ/aa0;

    .line 17
    .line 18
    iget-object v1, v1, Lׅ/aa0;->В:Lׅ/x90;

    .line 19
    .line 20
    new-instance v2, Lׅ/y90;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, v0, p1, v3}, Lׅ/y90;-><init>(Lׅ/h00;II)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0}, Landroid/media/VolumeProvider;->getMaxVolume()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {p1, v0, v1}, Lkotlin/text/CharsKt;->А(III)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget-object v0, p0, Lׅ/r11;->B:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lׅ/wv;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    const/16 v1, 0xc4

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {v0, p1, v1, v2}, Lׅ/wv;->К(IILcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Landroid/media/VolumeProvider;->setCurrentVolume(I)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
