.class public abstract Ls8/E;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls8/E$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Le8/d;",
        ">",
        "Lg8/f<",
        "Ls8/F<",
        "TT;>;>;"
    }
.end annotation


# static fields
.field public static final f:S = 0x30s


# instance fields
.field public final b:[B

.field public final c:I

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>([BIII)V
    .locals 1

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/E;->b:[B

    .line 7
    .line 8
    iput p2, p0, Ls8/E;->c:I

    .line 9
    .line 10
    iput p3, p0, Ls8/E;->d:I

    .line 11
    .line 12
    iput p4, p0, Ls8/E;->e:I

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
    iget-object v0, p0, Ls8/E;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls8/E;->h()Lt8/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lt8/c;->a()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v0, 0x2

    .line 18
    .line 19
    invoke-virtual {p1, v0, v1}, Ld8/g;->c(J)V

    .line 20
    .line 21
    .line 22
    iget v0, p0, Ls8/E;->c:I

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 25
    .line 26
    .line 27
    iget v0, p0, Ls8/E;->d:I

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Ls8/E;->e:I

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public abstract h()Lt8/c;
.end method
