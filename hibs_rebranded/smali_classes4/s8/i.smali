.class public abstract Ls8/i;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ls8/j;",
        ">",
        "Lg8/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:[B

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(S[BII)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lg8/f;-><init>(S)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/i;->b:[B

    .line 5
    .line 6
    iput p3, p0, Ls8/i;->c:I

    .line 7
    .line 8
    iput p4, p0, Ls8/i;->d:I

    .line 9
    .line 10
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
    iget-object v0, p0, Ls8/i;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Ls8/i;->c:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Ls8/i;->d:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
