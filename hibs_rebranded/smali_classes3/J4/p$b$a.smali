.class public LJ4/p$b$a;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ4/p$b;->run()V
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
.field public final synthetic a:LJ4/p$b;


# direct methods
.method public constructor <init>(LJ4/p$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/p$b$a;->a:LJ4/p$b;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 7

    .line 1
    iget-object p1, p0, LJ4/p$b$a;->a:LJ4/p$b;

    .line 2
    .line 3
    iget-object v0, p1, LJ4/p$b;->d:LJ4/p;

    .line 4
    .line 5
    iget-object v1, p1, LJ4/p$b;->a:LR4/g$b;

    .line 6
    .line 7
    iget-object p1, p1, LJ4/p$b;->c:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 8
    .line 9
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static/range {v0 .. v6}, LJ4/p;->e(LJ4/p;LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 7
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
    iget-object p2, p0, LJ4/p$b$a;->a:LJ4/p$b;

    iget-object v0, p2, LJ4/p$b;->d:LJ4/p;

    iget-object v1, p2, LJ4/p$b;->a:LR4/g$b;

    iget-object p2, p2, LJ4/p$b;->c:Lcom/auraudio/music/smartplayer/model/ItemModel;

    iget-object v3, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    iget-object v4, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    iget-object v5, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    iget-object v6, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    move-object v2, p1

    invoke-static/range {v0 .. v6}, LJ4/p;->e(LJ4/p;LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, LJ4/p$b$a;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
