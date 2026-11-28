.class Lcom/auraudio/music/tools/OptionMenuUtils$13$1;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils$13;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/OptionMenuUtils$13;

.field final synthetic val$objects:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/OptionMenuUtils$13;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$13;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;->val$objects:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Li3/c<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-static {}, LE6/b;->h()LE6/b;

    move-result-object p2

    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$13;

    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$activity:Landroid/app/Activity;

    invoke-virtual {p2, v0}, LE6/b;->F(Landroid/app/Activity;)LE6/b;

    move-result-object p2

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$13;

    iget-object v1, v0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$audioName:Ljava/lang/String;

    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$13;->val$audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;->val$objects:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {p2, v1, v0, v2, p1}, LE6/b;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 4
    invoke-virtual {p2}, LE6/b;->z()V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils$13$1;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
