.class public Lcom/auraudio/music/ui/adapters3/j$a;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters3/j;->f(Landroid/widget/ImageView;ZLcom/auraudio/music/smartplayer/model/ItemModel;I)V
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
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/model/ItemModel;

.field public final synthetic c:Lcom/auraudio/music/ui/adapters3/j;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/j;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/j$a;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/j$a;->a:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters3/j$a;->b:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    return-void
.end method

.method public onResourceReady(LZ2/b;Li3/c;)V
    .locals 2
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
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters3/j$a;->c:Lcom/auraudio/music/ui/adapters3/j;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/j$a;->a:Landroid/widget/ImageView;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/j$a;->b:Lcom/auraudio/music/smartplayer/model/ItemModel;

    invoke-static {p2, v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/j;->c(Lcom/auraudio/music/ui/adapters3/j;Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, LZ2/b;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters3/j$a;->onResourceReady(LZ2/b;Li3/c;)V

    return-void
.end method
