.class public Ls8/P;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Ls8/Q;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:S = 0x3s


# instance fields
.field public final b:[B

.field public final c:I


# direct methods
.method public constructor <init>([BI)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Ls8/P;->b:[B

    .line 6
    .line 7
    iput p2, p0, Ls8/P;->c:I

    .line 8
    .line 9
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
    invoke-virtual {p0}, Ls8/P;->h()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ls8/P;->j()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/P;->i()Ls8/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()[B
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/P;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Ls8/Q;
    .locals 1

    .line 1
    new-instance v0, Ls8/Q;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/Q;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Ls8/P;->c:I

    .line 2
    .line 3
    return v0
.end method
