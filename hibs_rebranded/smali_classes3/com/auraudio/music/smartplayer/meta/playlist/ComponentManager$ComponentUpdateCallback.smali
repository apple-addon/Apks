.class Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ComponentUpdateCallback"
.end annotation


# instance fields
.field mCompleteCount:I

.field mPerCompPercent:F

.field mProgress:F

.field mUpdateCount:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "comp : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, ", update complete. "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "ComponentManager"

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->version()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 60
    .line 61
    .line 62
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 63
    .line 64
    .line 65
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mCompleteCount:I

    .line 66
    .line 67
    add-int/lit8 p1, p1, 0x1

    .line 68
    .line 69
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mCompleteCount:I

    .line 70
    .line 71
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/meta/playlist/Component;I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "comp : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, ", update error : "

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mCompleteCount:I

    .line 38
    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mCompleteCount:I

    .line 42
    .line 43
    return-void
.end method

.method public onProgress(Lcom/auraudio/music/smartplayer/meta/playlist/Component;Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "comp : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, ", update progress "

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;->progress:I

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, "%"

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mProgress:F

    .line 45
    .line 46
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mPerCompPercent:F

    .line 47
    .line 48
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;->progress:I

    .line 49
    .line 50
    int-to-float p2, p2

    .line 51
    mul-float v0, v0, p2

    .line 52
    .line 53
    add-float/2addr p1, v0

    .line 54
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mProgress:F

    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$000()Lorg/apache/log4j/Logger;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mProgress:F

    .line 61
    .line 62
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    const/4 v0, 0x1

    .line 67
    new-array v1, v0, [Ljava/lang/Object;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    aput-object p2, v1, v2

    .line 71
    .line 72
    const-string p2, "ComponentManager Update Progress : %.02f"

    .line 73
    .line 74
    invoke-static {p2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Landroid/os/Handler;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_0

    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;

    .line 90
    .line 91
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;)Landroid/os/Handler;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mProgress:F

    .line 96
    .line 97
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p1, v0, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 106
    .line 107
    .line 108
    :cond_0
    return-void
.end method

.method public onStart(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "comp : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component;->componentName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, ", update started. "

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mCompleteCount:I

    .line 35
    .line 36
    mul-int/lit8 p1, p1, 0x64

    .line 37
    .line 38
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mUpdateCount:I

    .line 39
    .line 40
    div-int/2addr p1, v0

    .line 41
    int-to-float p1, p1

    .line 42
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mProgress:F

    .line 43
    .line 44
    return-void
.end method

.method public setUpdateCount(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mUpdateCount:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    div-int/2addr v0, p1

    .line 5
    int-to-float p1, v0

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mPerCompPercent:F

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->access$000()Lorg/apache/log4j/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "mUpdateCount "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mUpdateCount:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", mPerCompPercent "

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager$ComponentUpdateCallback;->mPerCompPercent:F

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
