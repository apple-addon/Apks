.class public Lw7/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw7/a<",
        "Lorg/w3c/dom/Document;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "application/xml"


# instance fields
.field public a:Ljava/io/ByteArrayOutputStream;

.field public b:Lorg/w3c/dom/Document;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lw7/d;-><init>(Lorg/w3c/dom/Document;)V

    return-void
.end method

.method public constructor <init>(Lorg/w3c/dom/Document;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lw7/d;->b:Lorg/w3c/dom/Document;

    return-void
.end method


# virtual methods
.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public a()Lorg/w3c/dom/Document;
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/d;->b:Lorg/w3c/dom/Document;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()V
    .locals 5

    .line 1
    iget-object v0, p0, Lw7/d;->a:Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    new-instance v0, Ljavax/xml/transform/dom/DOMSource;

    .line 7
    .line 8
    iget-object v1, p0, Lw7/d;->b:Lorg/w3c/dom/Document;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljavax/xml/transform/dom/DOMSource;-><init>(Lorg/w3c/dom/Node;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljavax/xml/transform/TransformerFactory;->newInstance()Ljavax/xml/transform/TransformerFactory;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljavax/xml/transform/TransformerFactory;->newTransformer()Ljavax/xml/transform/Transformer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, Lw7/d;->a:Ljava/io/ByteArrayOutputStream;

    .line 27
    .line 28
    new-instance v2, Ljava/io/OutputStreamWriter;

    .line 29
    .line 30
    iget-object v3, p0, Lw7/d;->a:Ljava/io/ByteArrayOutputStream;

    .line 31
    .line 32
    sget-object v4, LD7/c;->b:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-direct {v2, v3, v4}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, Ljavax/xml/transform/stream/StreamResult;

    .line 38
    .line 39
    invoke-direct {v3, v2}, Ljavax/xml/transform/stream/StreamResult;-><init>(Ljava/io/Writer;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0, v3}, Ljavax/xml/transform/Transformer;->transform(Ljavax/xml/transform/Source;Ljavax/xml/transform/Result;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/io/OutputStreamWriter;->flush()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    :catch_0
    return-void
.end method

.method public f(Lv7/m;Lr7/L;Ls7/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lw7/d;->b()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lw7/d;->a:Ljava/io/ByteArrayOutputStream;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p2, p1, p3}, Lr7/b0;->n(Lr7/L;[BLs7/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/d;->a()Lorg/w3c/dom/Document;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "application/xml"

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/d;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lw7/d;->a:Ljava/io/ByteArrayOutputStream;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public s(Lr7/I;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, LB7/d;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/d;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LB7/d;->c(Lr7/I;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lw7/d$a;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lw7/d$a;-><init>(Lw7/d;Ls7/a;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu7/B;->N0(Lu7/C;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
