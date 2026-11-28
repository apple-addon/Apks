.class public LX2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LM2/e<",
        "Ljava/io/InputStream;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Ljava/lang/String; = "StreamBitmapDecoder.com.bumptech.glide.load.resource.bitmap"


# instance fields
.field public final a:Lcom/bumptech/glide/load/resource/bitmap/a;

.field public b:LP2/c;

.field public c:LM2/a;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LP2/c;)V
    .locals 1

    .line 2
    sget-object v0, LM2/a;->d:LM2/a;

    invoke-direct {p0, p1, v0}, LX2/p;-><init>(LP2/c;LM2/a;)V

    return-void
.end method

.method public constructor <init>(LP2/c;LM2/a;)V
    .locals 1

    .line 4
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/a;->d:Lcom/bumptech/glide/load/resource/bitmap/a;

    invoke-direct {p0, v0, p1, p2}, LX2/p;-><init>(Lcom/bumptech/glide/load/resource/bitmap/a;LP2/c;LM2/a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object p1

    invoke-virtual {p1}, LI2/l;->r()LP2/c;

    move-result-object p1

    invoke-direct {p0, p1}, LX2/p;-><init>(LP2/c;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LM2/a;)V
    .locals 0

    .line 3
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object p1

    invoke-virtual {p1}, LI2/l;->r()LP2/c;

    move-result-object p1

    invoke-direct {p0, p1, p2}, LX2/p;-><init>(LP2/c;LM2/a;)V

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/load/resource/bitmap/a;LP2/c;LM2/a;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LX2/p;->a:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 7
    iput-object p2, p0, LX2/p;->b:LP2/c;

    .line 8
    iput-object p3, p0, LX2/p;->c:LM2/a;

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
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX2/p;->b(Ljava/io/InputStream;II)LO2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Ljava/io/InputStream;II)LO2/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "II)",
            "LO2/l<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX2/p;->a:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 2
    .line 3
    iget-object v2, p0, LX2/p;->b:LP2/c;

    .line 4
    .line 5
    iget-object v5, p0, LX2/p;->c:LM2/a;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    move v3, p2

    .line 9
    move v4, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, Lcom/bumptech/glide/load/resource/bitmap/a;->b(Ljava/io/InputStream;LP2/c;IILM2/a;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, LX2/p;->b:LP2/c;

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
    .locals 2

    .line 1
    iget-object v0, p0, LX2/p;->d:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "StreamBitmapDecoder.com.bumptech.glide.load.resource.bitmap"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LX2/p;->a:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 16
    .line 17
    invoke-interface {v1}, LX2/a;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LX2/p;->c:LM2/a;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, LX2/p;->d:Ljava/lang/String;

    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, LX2/p;->d:Ljava/lang/String;

    .line 40
    .line 41
    return-object v0
.end method
