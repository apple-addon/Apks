.class public Lׅ/ws;
.super Lׅ/of;
.source "_"


# instance fields
.field public final synthetic K:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ju;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ws;->K:I

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lׅ/of;-><init>(Lׅ/ju;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public К(Landroid/content/Intent;I)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ws;->K:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/of;->К(Landroid/content/Intent;I)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    const-string v0, "android.media.EXTRA_PREV_VOLUME_STREAM_VALUE"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    .line 19
    const/16 p1, 0xb1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/16 p1, 0xb0

    .line 23
    .line 24
    :goto_0
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, p2, p1, v1}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_1
    const-string v0, "com.lge.media.EXTRA_VOLUME_STREAM_HIFI_VALUE"

    .line 32
    .line 33
    const/4 v1, -0x1

    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-ltz p1, :cond_1

    .line 39
    .line 40
    const/16 p1, 0xb1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/16 p1, 0xb0

    .line 44
    .line 45
    :goto_1
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, p2, p1, v1}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
