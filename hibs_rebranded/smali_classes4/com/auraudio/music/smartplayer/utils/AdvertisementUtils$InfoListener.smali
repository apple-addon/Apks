.class Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$DownlodaListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InfoListener"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$DownlodaListener<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;->context:Landroid/content/Context;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method private deleteAllLocalFile()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$100()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, "/adv_picture"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$102(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$100()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    array-length v1, v0

    .line 65
    const/4 v2, 0x0

    .line 66
    :goto_0
    if-ge v2, v1, :cond_1

    .line 67
    .line 68
    aget-object v3, v0, v2

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 71
    .line 72
    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    return-void
.end method


# virtual methods
.method public onFiald()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 3
    .line 4
    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v1, " error to get response  -----"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->onError()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;->onResponse(Ljava/lang/String;)V

    return-void
.end method

.method public onResponse(Ljava/lang/String;)V
    .locals 7

    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "jsonString : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 3
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    const-string v3, "code"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v2

    .line 5
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "code : "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    if-eqz v2, :cond_2

    const/4 p1, 0x5

    if-ne v2, p1, :cond_0

    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;->deleteAllLocalFile()V

    .line 7
    const-string p1, "Advertisement is out of data-----"

    invoke-virtual {v1, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 8
    :cond_0
    :goto_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 9
    const-string p1, "response fail-----"

    invoke-virtual {v1, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->onError()V

    :cond_1
    return-void

    .line 12
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$400()Lcom/google/gson/Gson;

    move-result-object v2

    const-class v3, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    invoke-virtual {v2, p1, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    move-result-object v3

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getUrl()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$600(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$502(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v3

    const-string v4, "behand_show_adv_picture_name"

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$500()Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v3, v4, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 15
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    move-result-object v3

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getWideScreenUrl()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$600(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$702(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v3

    const-string v4, "wide_show_adv_picture_name"

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$700()Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v3, v4, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v3

    const-string v4, "jump_link"

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getJump_link()Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v3, v4, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$500()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$800(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 19
    const-string p1, "Picture is exist in local-----"

    invoke-virtual {v1, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getImageList()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;->getId()Ljava/lang/String;

    move-result-object p1

    .line 21
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->getId()Ljava/lang/String;

    move-result-object v1

    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v2

    const-string v3, "picture_id"

    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v2, v3, p1, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p1

    const-string v2, "advertisement_id"

    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {p1, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    if-eqz p1, :cond_5

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->showOldImageView()V

    goto :goto_2

    .line 26
    :cond_3
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$902(Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;)Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;

    .line 27
    const-string v3, "Picture is not exist in local-----"

    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;->context:Landroid/content/Context;

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$500()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v2, p1, v3}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1000(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 29
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 31
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v0, "in response error -----"

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1100()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->getImageError()V

    goto :goto_2

    .line 34
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    if-eqz p1, :cond_5

    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->onError()V

    :cond_5
    :goto_2
    return-void
.end method
