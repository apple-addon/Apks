.class public Ls8/w;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Ls8/x;",
        ">;"
    }
.end annotation


# static fields
.field public static e:S = 0x12s


# instance fields
.field public final b:[B

.field public final c:I

.field public final d:[J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public varargs constructor <init>([B[J)V
    .locals 2

    .line 1
    sget-short v0, Ls8/w;->e:S

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/w;->b:[B

    .line 7
    .line 8
    array-length p1, p2

    .line 9
    iput p1, p0, Ls8/w;->c:I

    .line 10
    .line 11
    const/16 v0, 0x3e8

    .line 12
    .line 13
    if-gt p1, v0, :cond_0

    .line 14
    .line 15
    iput-object p2, p0, Ls8/w;->d:[J

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v1, "Count cannot exceed 1000 to limit the amount of memory client can force the server to allocate: "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p2
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls8/w;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Ls8/w;->c:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    const/16 v0, 0x3e8

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 18
    .line 19
    .line 20
    iget v1, p0, Ls8/w;->c:I

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Ld8/g;->n(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ls8/w;->d:[J

    .line 26
    .line 27
    array-length v2, v1

    .line 28
    :goto_0
    if-ge v0, v2, :cond_0

    .line 29
    .line 30
    aget-wide v3, v1, v0

    .line 31
    .line 32
    invoke-virtual {p1, v3, v4}, Ld8/g;->o(J)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/w;->h()Ls8/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ls8/x;
    .locals 1

    .line 1
    new-instance v0, Ls8/x;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/x;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
