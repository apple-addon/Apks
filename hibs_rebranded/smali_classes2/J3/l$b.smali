.class public LJ3/l$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/io/InputStream;

.field public final b:[B

.field public final c:I

.field public final d:I

.field public final e:LG3/v;

.field public final f:Lz3/d;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;[BIILG3/v;Lz3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/l$b;->a:Ljava/io/InputStream;

    .line 5
    .line 6
    iput-object p2, p0, LJ3/l$b;->b:[B

    .line 7
    .line 8
    iput p3, p0, LJ3/l$b;->c:I

    .line 9
    .line 10
    iput p4, p0, LJ3/l$b;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LJ3/l$b;->e:LG3/v;

    .line 13
    .line 14
    iput-object p6, p0, LJ3/l$b;->f:Lz3/d;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Lcom/fasterxml/jackson/core/l;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/l$b;->e:LG3/v;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, LG3/v;->h()Lcom/fasterxml/jackson/core/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LJ3/l$b;->a:Ljava/io/InputStream;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, LJ3/l$b;->b:[B

    .line 16
    .line 17
    iget v2, p0, LJ3/l$b;->c:I

    .line 18
    .line 19
    iget v3, p0, LJ3/l$b;->d:I

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_1
    invoke-virtual {p0}, LJ3/l$b;->b()Ljava/io/InputStream;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method

.method public b()Ljava/io/InputStream;
    .locals 10

    .line 1
    iget-object v0, p0, LJ3/l$b;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 6
    .line 7
    iget-object v1, p0, LJ3/l$b;->b:[B

    .line 8
    .line 9
    iget v2, p0, LJ3/l$b;->c:I

    .line 10
    .line 11
    iget v3, p0, LJ3/l$b;->d:I

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, LA3/h;

    .line 18
    .line 19
    iget-object v6, p0, LJ3/l$b;->a:Ljava/io/InputStream;

    .line 20
    .line 21
    iget-object v7, p0, LJ3/l$b;->b:[B

    .line 22
    .line 23
    iget v8, p0, LJ3/l$b;->c:I

    .line 24
    .line 25
    iget v9, p0, LJ3/l$b;->d:I

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v4, v0

    .line 29
    invoke-direct/range {v4 .. v9}, LA3/h;-><init>(LA3/d;Ljava/io/InputStream;[BII)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public c()Lz3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/l$b;->f:Lz3/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lz3/d;->b:Lz3/d;

    .line 6
    .line 7
    :cond_0
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/l$b;->e:LG3/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/v;->h()Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e()LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/l$b;->e:LG3/v;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/l$b;->e:LG3/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method
