.class Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->release()V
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
    iput-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$2;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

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
    .locals 0

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/OtHiByTrackUtils;->release()I

    .line 2
    .line 3
    .line 4
    return-void
.end method
