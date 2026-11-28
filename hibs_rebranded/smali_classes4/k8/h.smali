.class public Lk8/h;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lk8/i;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:S = 0xfs


# instance fields
.field public final b:[B

.field public final c:Ll8/f;

.field public final d:S


# direct methods
.method public constructor <init>([B[LD8/a;S)V
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lk8/h;->b:[B

    .line 7
    .line 8
    new-instance p1, Ll8/f;

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ll8/f;-><init>([LD8/a;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lk8/h;->c:Ll8/f;

    .line 14
    .line 15
    iput-short p3, p0, Lk8/h;->d:S

    .line 16
    .line 17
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
    iget-object v0, p0, Lk8/h;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk8/h;->c:Ll8/f;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 9
    .line 10
    .line 11
    sget-object v0, Le8/a;->d:Le8/a;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 21
    .line 22
    .line 23
    iget-short v0, p0, Lk8/h;->d:S

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 26
    .line 27
    .line 28
    const-wide/16 v0, 0x2

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Ld8/g;->c(J)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/h;->h()Lk8/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lk8/i;
    .locals 1

    .line 1
    new-instance v0, Lk8/i;

    .line 2
    .line 3
    invoke-direct {v0}, Lk8/i;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
