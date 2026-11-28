.class public Lf8/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/d;
.implements Le8/c;


# static fields
.field public static final c:[B


# instance fields
.field public a:I

.field public b:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    sput-object v0, Lf8/g;->c:[B

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lf8/g;->c:[B

    .line 5
    .line 6
    iput-object v0, p0, Lf8/g;->b:[B

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lf8/g;->a:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/d;->b(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf8/g;->b:[B

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/d;->r([B)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lf8/g;->b:[B

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    invoke-virtual {p1, v0}, Ld8/d;->b(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public d(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf8/g;->b:[B

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Offset"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/d;->q(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lf8/g;->a:I

    .line 13
    .line 14
    const-string v0, "ActualCount"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ld8/d;->q(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    new-array p1, p1, [B

    .line 21
    .line 22
    iput-object p1, p0, Lf8/g;->b:[B

    .line 23
    .line 24
    return-void
.end method

.method public f(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf8/g;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lf8/g;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public h([B)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lf8/g;->b:[B

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Array must not be null"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method
