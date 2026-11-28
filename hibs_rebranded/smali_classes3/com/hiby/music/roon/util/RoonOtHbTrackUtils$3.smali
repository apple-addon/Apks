.class Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;


# direct methods
.method public constructor <init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$900(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 8
    .line 9
    invoke-static {v2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$1000(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v3, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 14
    .line 15
    invoke-static {v3}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$1100(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v0, v1, v2, v3}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$500(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;[BILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$3;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v0, v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$1202(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    return-void
.end method
