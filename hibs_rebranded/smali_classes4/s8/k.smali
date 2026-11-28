.class public Ls8/k;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Ls8/l;",
        ">;"
    }
.end annotation


# static fields
.field public static final f:S = 0xds


# instance fields
.field public final b:[B

.field public final c:I

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>([BIII)V
    .locals 1

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/k;->b:[B

    .line 7
    .line 8
    iput p2, p0, Ls8/k;->c:I

    .line 9
    .line 10
    iput p3, p0, Ls8/k;->d:I

    .line 11
    .line 12
    iput p4, p0, Ls8/k;->e:I

    .line 13
    .line 14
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
    iget-object v0, p0, Ls8/k;->b:[B

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Ls8/k;->c:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Ls8/k;->d:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Ls8/k;->e:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/k;->h()Ls8/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ls8/l;
    .locals 1

    .line 1
    new-instance v0, Ls8/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/l;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
