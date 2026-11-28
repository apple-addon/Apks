.class public Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;
.super Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerPlayOPEvent"
.end annotation


# instance fields
.field private extra:Ljava/lang/String;

.field private index:I

.field private playExtra:Ljava/lang/String;

.field private start_pos:I

.field private stop_pos:I

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;

.field private uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    .line 9
    .line 10
    iput p4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    .line 11
    .line 12
    iput p5, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    .line 13
    .line 14
    iput-object p6, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->extra:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic access$2102(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$2202(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2302(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2402(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2502(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->extra:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$2602(Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public handle()Ljava/lang/Integer;
    .locals 14

    .line 2
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-n debug 8-28 uri: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", start_pos: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", stop_pos: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", index: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", extra: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->extra:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    const-string v2, "playNextFromUser"

    const/4 v3, 0x1

    invoke-static {v0, v1, v2, v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I

    move-result v0

    .line 4
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    const-string v3, "isMmqFormat"

    const/4 v4, 0x0

    invoke-static {v1, v2, v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I

    move-result v1

    .line 5
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    const-string v5, "sony_audition"

    invoke-static {v2, v3, v5, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$2700(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;I)I

    move-result v2

    .line 6
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    invoke-static {v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$2800(Lcom/hiby/music/sdk/MediaPlayer;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v4, v5}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 7
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    sget-object v4, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PREPARING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    invoke-static {v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$3002(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;)Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 8
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    invoke-static {v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$3102(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget v4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    invoke-static {v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$3202(Lcom/hiby/music/sdk/MediaPlayer;I)I

    .line 10
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-virtual {v3}, Lcom/hiby/music/sdk/MediaPlayer;->getWakeLock()V

    .line 11
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v4, "initVector"

    if-nez v3, :cond_0

    if-nez v2, :cond_0

    .line 12
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    const-string v5, "securityKey"

    invoke-static {v2, v3, v5}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 13
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    invoke-static {v2, v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v4

    iget-object v5, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    iget v6, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    iget v7, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    iget v8, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    move v9, v0

    move v10, v1

    invoke-virtual/range {v4 .. v13}, Lcom/hiby/music/sdk/SmartAv;->native_SonyPlay(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    goto :goto_0

    .line 15
    :cond_0
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v2

    const-string v3, ".hsc"

    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 16
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->playExtra:Ljava/lang/String;

    invoke-static {v2, v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$2900(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 17
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v4

    iget-object v5, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    iget v6, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    iget v7, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    iget v8, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-static {v2}, Lcom/hiby/music/sdk/MediaPlayer;->access$2800(Lcom/hiby/music/sdk/MediaPlayer;)Ljava/lang/String;

    move-result-object v11

    const-string v12, ""

    move v9, v0

    move v10, v1

    invoke-virtual/range {v4 .. v13}, Lcom/hiby/music/sdk/SmartAv;->native_SonyPlay(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    goto :goto_0

    .line 18
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v4

    iget-object v5, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    iget v6, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    iget v7, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    iget v8, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    iget-object v9, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->extra:Ljava/lang/String;

    move v10, v0

    move v11, v1

    invoke-virtual/range {v4 .. v11}, Lcom/hiby/music/sdk/SmartAv;->native_play(Ljava/lang/String;IIILjava/lang/String;II)I

    move-result v2

    .line 19
    :goto_0
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-static {v3}, Lcom/hiby/music/sdk/MediaPlayer;->access$3300(Lcom/hiby/music/sdk/MediaPlayer;)V

    if-eqz v2, :cond_3

    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "###uri result "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " ,uri:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 21
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    invoke-static {v3, v4}, Lcom/hiby/music/sdk/MediaPlayer;->access$3600(Lcom/hiby/music/sdk/MediaPlayer;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    .line 22
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_2

    .line 23
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v4

    iget-object v5, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->uri:Ljava/lang/String;

    iget v6, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->start_pos:I

    iget v7, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->stop_pos:I

    iget v8, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->index:I

    iget-object v9, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->extra:Ljava/lang/String;

    move v10, v0

    move v11, v1

    invoke-virtual/range {v4 .. v11}, Lcom/hiby/music/sdk/SmartAv;->native_play(Ljava/lang/String;IIILjava/lang/String;II)I

    move-result v2

    .line 24
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$3300(Lcom/hiby/music/sdk/MediaPlayer;)V

    if-nez v2, :cond_2

    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    .line 26
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-static {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer;->access$1500(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 27
    :cond_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic handle()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayerPlayOPEvent;->handle()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method
