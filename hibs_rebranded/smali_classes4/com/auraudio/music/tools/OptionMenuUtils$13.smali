.class Lcom/auraudio/music/tools/OptionMenuUtils$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->sharedAudio(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$albumUrl:Ljava/lang/String;

.field final synthetic val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$audioName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$albumUrl:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$audioName:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p2}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$albumUrl:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p2, p3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, LI2/g;->K0()LI2/c;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance p3, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;

    .line 18
    .line 19
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;-><init>(Lcom/auraudio/music/tools/OptionMenuUtils$13;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 23
    .line 24
    .line 25
    return-void
.end method
