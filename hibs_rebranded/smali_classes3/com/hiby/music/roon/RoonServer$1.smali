.class Lcom/hiby/music/roon/RoonServer$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/roon/RoonServer;->startRoon(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/roon/RoonServer;

.field final synthetic val$jsongString:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer$1;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/music/roon/RoonServer$1;->val$jsongString:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/roon/RoonServer$1;->val$jsongString:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->start(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    return-void
.end method
