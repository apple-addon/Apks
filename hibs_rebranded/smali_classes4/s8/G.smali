.class public abstract Ls8/G;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls8/G$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Le8/d;",
        ">",
        "Lg8/f<",
        "Ls8/H<",
        "TT;>;>;"
    }
.end annotation


# static fields
.field public static final c:S = 0x1cs


# instance fields
.field public final b:[B


# direct methods
.method public constructor <init>([B)V
    .locals 1

    .line 1
    const/16 v0, 0x1c

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/G;->b:[B

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ls8/G;->h()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ls8/G;->i()Lt8/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lt8/b;->a()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public h()[B
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/G;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract i()Lt8/b;
.end method
