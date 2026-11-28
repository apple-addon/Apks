.class Lcom/auraudio/music/smartplayer/user/UserManager$56;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/umeng/socialize/UMAuthListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;->getPlatformData(Landroid/content/Context;Lcom/umeng/socialize/bean/SHARE_MEDIA;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCancel(Lcom/umeng/socialize/bean/SHARE_MEDIA;I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "tag-l getPlatformData onCancel :"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onCancel()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public onComplete(Lcom/umeng/socialize/bean/SHARE_MEDIA;ILjava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/umeng/socialize/bean/SHARE_MEDIA;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->start()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "tag-l getPlatformData onComplete :"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {v0, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->SINA:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 31
    .line 32
    if-ne p1, p2, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 37
    .line 38
    invoke-static {p1, p3, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$2200(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/util/Map;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->WEIXIN:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 43
    .line 44
    if-ne p1, p2, :cond_1

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 47
    .line 48
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 49
    .line 50
    invoke-static {p1, p3, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$2300(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/util/Map;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    sget-object p2, Lcom/umeng/socialize/bean/SHARE_MEDIA;->QQ:Lcom/umeng/socialize/bean/SHARE_MEDIA;

    .line 55
    .line 56
    if-ne p1, p2, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->this$0:Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 61
    .line 62
    invoke-static {p1, p3, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$2400(Lcom/auraudio/music/smartplayer/user/UserManager;Ljava/util/Map;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 67
    .line 68
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onCancel()V

    .line 69
    .line 70
    .line 71
    :goto_0
    return-void
.end method

.method public onError(Lcom/umeng/socialize/bean/SHARE_MEDIA;ILjava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v0, "tag-l getPlatformData error :"

    .line 11
    .line 12
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/UserManager$56;->val$callback:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 26
    .line 27
    const/4 p2, -0x1

    .line 28
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onError(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onStart(Lcom/umeng/socialize/bean/SHARE_MEDIA;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "tag-l getPlatformData onStart"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
