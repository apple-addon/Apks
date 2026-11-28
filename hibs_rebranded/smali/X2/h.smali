.class public LX2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LM2/e<",
        "Landroid/os/ParcelFileDescriptor;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LX2/r;

.field public final b:LP2/c;

.field public c:LM2/a;


# direct methods
.method public constructor <init>(LP2/c;LM2/a;)V
    .locals 1

    .line 3
    new-instance v0, LX2/r;

    invoke-direct {v0}, LX2/r;-><init>()V

    invoke-direct {p0, v0, p1, p2}, LX2/h;-><init>(LX2/r;LP2/c;LM2/a;)V

    return-void
.end method

.method public constructor <init>(LX2/r;LP2/c;LM2/a;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LX2/h;->a:LX2/r;

    .line 6
    iput-object p2, p0, LX2/h;->b:LP2/c;

    .line 7
    iput-object p3, p0, LX2/h;->c:LM2/a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object p1

    invoke-virtual {p1}, LI2/l;->r()LP2/c;

    move-result-object p1

    sget-object v0, LM2/a;->d:LM2/a;

    invoke-direct {p0, p1, v0}, LX2/h;-><init>(LP2/c;LM2/a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LM2/a;)V
    .locals 0

    .line 2
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object p1

    invoke-virtual {p1}, LI2/l;->r()LP2/c;

    move-result-object p1

    invoke-direct {p0, p1, p2}, LX2/h;-><init>(LP2/c;LM2/a;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;II)LO2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX2/h;->b(Landroid/os/ParcelFileDescriptor;II)LO2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Landroid/os/ParcelFileDescriptor;II)LO2/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/ParcelFileDescriptor;",
            "II)",
            "LO2/l<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/h;->a:LX2/r;

    .line 2
    .line 3
    iget-object v2, p0, LX2/h;->b:LP2/c;

    .line 4
    .line 5
    iget-object v5, p0, LX2/h;->c:LM2/a;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    move v3, p2

    .line 9
    move v4, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, LX2/r;->c(Landroid/os/ParcelFileDescriptor;LP2/c;IILM2/a;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, LX2/h;->b:LP2/c;

    .line 15
    .line 16
    invoke-static {p1, p2}, LX2/d;->c(Landroid/graphics/Bitmap;LP2/c;)LX2/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "FileDescriptorBitmapDecoder.com.bumptech.glide.load.data.bitmap"

    .line 2
    .line 3
    return-object v0
.end method
