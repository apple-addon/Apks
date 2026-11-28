.class public final LRc/t$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRc/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRc/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/bumptech/glide/load/data/k;

.field public final b:LLc/g;

.field public final c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Led/j;Ljava/util/ArrayList;LLc/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Argument must not be null"

    .line 5
    .line 6
    invoke-static {p3, v0}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, LRc/t$b;->b:LLc/g;

    .line 10
    .line 11
    invoke-static {p2, v0}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LRc/t$b;->c:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance p2, Lcom/bumptech/glide/load/data/k;

    .line 17
    .line 18
    invoke-direct {p2, p1, p3}, Lcom/bumptech/glide/load/data/k;-><init>(Ljava/io/InputStream;LLc/g;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, LRc/t$b;->a:Lcom/bumptech/glide/load/data/k;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRc/t$b;->a:Lcom/bumptech/glide/load/data/k;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/bumptech/glide/load/data/k;->a:LRc/x;

    .line 4
    .line 5
    invoke-virtual {p0}, LRc/x;->reset()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p0, v0, p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, LRc/t$b;->a:Lcom/bumptech/glide/load/data/k;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/bumptech/glide/load/data/k;->a:LRc/x;

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, LRc/x;->a:[B

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    iput v0, p0, LRc/x;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v0
.end method

.method public final c()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRc/t$b;->a:Lcom/bumptech/glide/load/data/k;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/bumptech/glide/load/data/k;->a:LRc/x;

    .line 4
    .line 5
    invoke-virtual {v0}, LRc/x;->reset()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LRc/t$b;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object p0, p0, LRc/t$b;->b:LLc/g;

    .line 11
    .line 12
    invoke-static {v1, v0, p0}, Lcom/bumptech/glide/load/a;->a(Ljava/util/ArrayList;Ljava/io/InputStream;LLc/g;)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRc/t$b;->a:Lcom/bumptech/glide/load/data/k;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/bumptech/glide/load/data/k;->a:LRc/x;

    .line 4
    .line 5
    invoke-virtual {v0}, LRc/x;->reset()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LRc/t$b;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object p0, p0, LRc/t$b;->b:LLc/g;

    .line 11
    .line 12
    invoke-static {v1, v0, p0}, Lcom/bumptech/glide/load/a;->b(Ljava/util/ArrayList;Ljava/io/InputStream;LLc/g;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
