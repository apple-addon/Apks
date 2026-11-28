.class public Lk8/f;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lk8/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:S = 0xes


# instance fields
.field public final b:[B

.field public final c:[LD8/c$a;

.field public final d:S


# direct methods
.method public constructor <init>([B[LD8/c$a;S)V
    .locals 1

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lk8/f;->b:[B

    .line 7
    .line 8
    iput-object p2, p0, Lk8/f;->c:[LD8/c$a;

    .line 9
    .line 10
    iput-short p3, p0, Lk8/f;->d:S

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk8/f;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk8/f;->c:[LD8/c$a;

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lk8/f;->i(Ld8/e;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Le8/a;->d:Le8/a;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 25
    .line 26
    .line 27
    iget-short v0, p0, Lk8/f;->d:S

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 30
    .line 31
    .line 32
    const-wide/16 v0, 0x2

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Ld8/g;->c(J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/f;->h()Lk8/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lk8/g;
    .locals 1

    .line 1
    new-instance v0, Lk8/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lk8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final i(Ld8/e;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk8/f;->c:[LD8/c$a;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk8/f;->c:[LD8/c$a;

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_0

    .line 13
    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    invoke-virtual {v4, p1}, LD8/c;->d(Ld8/e;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lk8/f;->c:[LD8/c$a;

    .line 23
    .line 24
    array-length v1, v0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_1
    if-ge v3, v1, :cond_1

    .line 27
    .line 28
    aget-object v4, v0, v3

    .line 29
    .line 30
    invoke-virtual {v4, p1}, LD8/c;->b(Ld8/e;)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v0, p0, Lk8/f;->c:[LD8/c$a;

    .line 37
    .line 38
    array-length v1, v0

    .line 39
    :goto_2
    if-ge v2, v1, :cond_2

    .line 40
    .line 41
    aget-object v3, v0, v2

    .line 42
    .line 43
    invoke-virtual {v3, p1}, LD8/c;->f(Ld8/e;)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    return-void
.end method
