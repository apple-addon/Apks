.class public final LRc/A$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRc/n$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRc/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:LRc/x;

.field public final b:Led/d;


# direct methods
.method public constructor <init>(LRc/x;Led/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRc/A$a;->a:LRc/x;

    .line 5
    .line 6
    iput-object p2, p0, LRc/A$a;->b:Led/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, LRc/A$a;->a:LRc/x;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, p0, LRc/x;->a:[B

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    iput v0, p0, LRc/x;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method

.method public final b(LLc/b;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRc/A$a;->b:Led/d;

    .line 2
    .line 3
    iget-object p0, p0, Led/d;->b:Ljava/io/IOException;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2}, LLc/b;->c(Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    throw p0

    .line 13
    :cond_1
    return-void
.end method
