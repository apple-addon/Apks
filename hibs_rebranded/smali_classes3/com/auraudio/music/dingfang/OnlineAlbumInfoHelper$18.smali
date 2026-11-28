.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadCustomImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$b:Z

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$i:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->val$i:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->val$b:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Lorg/json/JSONObject;

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->val$i:I

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;->val$b:Z

    .line 10
    .line 11
    invoke-static {p2, p3, p1, v0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
