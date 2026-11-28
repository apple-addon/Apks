.class public LX2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX2/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX2/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX2/a<",
        "Landroid/os/ParcelFileDescriptor;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:LX2/r$a;

.field public static final d:I = -0x1


# instance fields
.field public a:LX2/r$a;

.field public b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LX2/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, LX2/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX2/r;->c:LX2/r$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 3
    sget-object v0, LX2/r;->c:LX2/r$a;

    const/4 v1, -0x1

    invoke-direct {p0, v0, v1}, LX2/r;-><init>(LX2/r$a;I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 4
    sget-object v0, LX2/r;->c:LX2/r$a;

    invoke-static {p1}, LX2/r;->b(I)I

    move-result p1

    invoke-direct {p0, v0, p1}, LX2/r;-><init>(LX2/r$a;I)V

    return-void
.end method

.method public constructor <init>(LX2/r$a;)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, p1, v0}, LX2/r;-><init>(LX2/r$a;I)V

    return-void
.end method

.method public constructor <init>(LX2/r$a;I)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LX2/r;->a:LX2/r$a;

    .line 7
    iput p2, p0, LX2/r;->b:I

    return-void
.end method

.method public static b(I)I
    .locals 1

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    return p0

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    const-string v0, "Requested frame must be non-negative"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p0
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;LP2/c;IILM2/a;)Landroid/graphics/Bitmap;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, LX2/r;->c(Landroid/os/ParcelFileDescriptor;LP2/c;IILM2/a;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Landroid/os/ParcelFileDescriptor;LP2/c;IILM2/a;)Landroid/graphics/Bitmap;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p2, p0, LX2/r;->a:LX2/r$a;

    .line 2
    .line 3
    invoke-virtual {p2}, LX2/r$a;->a()Landroid/media/MediaMetadataRetriever;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p2, p3}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/io/FileDescriptor;)V

    .line 12
    .line 13
    .line 14
    iget p3, p0, LX2/r;->b:I

    .line 15
    .line 16
    if-ltz p3, :cond_0

    .line 17
    .line 18
    int-to-long p3, p3

    .line 19
    invoke-virtual {p2, p3, p4}, Landroid/media/MediaMetadataRetriever;->getFrameAtTime(J)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p2}, Landroid/media/MediaMetadataRetriever;->getFrameAtTime()Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    :goto_0
    invoke-virtual {p2}, Landroid/media/MediaMetadataRetriever;->release()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 32
    .line 33
    .line 34
    return-object p3
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "VideoBitmapDecoder.com.bumptech.glide.load.resource.bitmap"

    .line 2
    .line 3
    return-object v0
.end method
