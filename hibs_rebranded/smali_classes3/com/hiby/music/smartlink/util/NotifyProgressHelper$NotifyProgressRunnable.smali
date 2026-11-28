.class Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/util/NotifyProgressHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "NotifyProgressRunnable"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;->this$0:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;->this$0:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->access$000(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;->this$0:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->access$100(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/util/NotifyProgressHelper$NotifyProgressRunnable;->this$0:Lcom/hiby/music/smartlink/util/NotifyProgressHelper;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/hiby/music/smartlink/util/NotifyProgressHelper;->access$200(Lcom/hiby/music/smartlink/util/NotifyProgressHelper;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-long v0, v0

    .line 21
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method
