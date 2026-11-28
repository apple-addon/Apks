.class public Lcom/auraudio/music/tools/YouMengTool;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static changeToString(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    packed-switch p0, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    :pswitch_0
    goto :goto_0

    .line 6
    :pswitch_1
    const-string v0, "Baidu"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_2
    const-string v0, "Dropbox"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :pswitch_3
    const-string v0, "Dlna"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_4
    const-string v0, "Lan"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_5
    const-string v0, "File"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_6
    const-string v0, "Playlist"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_7
    const-string v0, "Style"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_8
    const-string v0, "Album"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_9
    const-string v0, "Artist"

    .line 31
    .line 32
    :goto_0
    :pswitch_a
    return-object v0

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_a
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static eventCollect(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static eventCollect(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    return-void
.end method
