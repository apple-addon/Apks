.class public Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/activation/DataSource;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ByteArrayDataSource"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource$DSByteArrayOutputStream;
    }
.end annotation


# instance fields
.field private data:[B

.field private len:I

.field private name:Ljava/lang/String;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->len:I

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->name:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource$DSByteArrayOutputStream;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource$DSByteArrayOutputStream;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/sun/jersey/core/util/ReaderWriter;->writeTo(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource$DSByteArrayOutputStream;->getBuf()[B

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->data:[B

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource$DSByteArrayOutputStream;->getCount()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->len:I

    .line 30
    .line 31
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->data:[B

    .line 32
    .line 33
    array-length v1, v1

    .line 34
    sub-int/2addr v1, p1

    .line 35
    const/high16 p1, 0x40000

    .line 36
    .line 37
    if-le v1, p1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->data:[B

    .line 44
    .line 45
    array-length p1, p1

    .line 46
    iput p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->len:I

    .line 47
    .line 48
    :cond_0
    iput-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->type:Ljava/lang/String;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->data:[B

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->len:I

    .line 6
    .line 7
    if-gez v1, :cond_0

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    iput v0, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->len:I

    .line 11
    .line 12
    :cond_0
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->data:[B

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    iget v3, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->len:I

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 24
    .line 25
    const-string v1, "no data"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/IOException;

    .line 2
    .line 3
    const-string v1, "cannot do this"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DataSourceProvider$ByteArrayDataSource;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
