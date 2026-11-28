.class Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter$1;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;->initPlaylistCover(Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

.field final synthetic val$imageview:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter$1;->val$imageview:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResourceReady(LZ2/b;Li3/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/b;",
            "Li3/c<",
            "-",
            "LZ2/b;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter$1;->val$imageview:Landroid/widget/ImageView;

    invoke-static {p2, v0, p1}, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;->access$000(Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter;Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, LZ2/b;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/AddToPlaylistDialogAdapter$1;->onResourceReady(LZ2/b;Li3/c;)V

    return-void
.end method
