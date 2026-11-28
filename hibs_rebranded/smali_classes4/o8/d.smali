.class public Lo8/d;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lo8/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:[B

.field public final c:I

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>([BIII)V
    .locals 1

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo8/d;->b:[B

    .line 7
    .line 8
    iput p2, p0, Lo8/d;->c:I

    .line 9
    .line 10
    iput p3, p0, Lo8/d;->d:I

    .line 11
    .line 12
    iput p4, p0, Lo8/d;->e:I

    .line 13
    .line 14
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
    iget-object v0, p0, Lo8/d;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lo8/d;->c:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lo8/d;->d:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/e;->s(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ld8/e;->v()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ld8/e;->v()V

    .line 24
    .line 25
    .line 26
    iget v1, p0, Lo8/d;->e:I

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ld8/e;->r(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ld8/e;->v()V

    .line 32
    .line 33
    .line 34
    iget v1, p0, Lo8/d;->e:I

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ld8/g;->n(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ld8/e;->v()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo8/d;->h()Lo8/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lo8/e;
    .locals 1

    .line 1
    new-instance v0, Lo8/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lo8/e;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
