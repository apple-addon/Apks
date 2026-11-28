.class public final LU3/n$b;
.super LU3/n$g;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LU3/n$g<",
        "LU3/n$b;",
        ">;",
        "Ljava/lang/Comparable<",
        "LU3/n$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>(ILz3/N;ILU3/n$d;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LU3/n$g;-><init>(ILz3/N;I)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p4, LU3/n$d;->B0:Z

    .line 5
    .line 6
    invoke-static {p5, p1}, Landroidx/media3/exoplayer/k;->c(IZ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LU3/n$b;->e:I

    .line 11
    .line 12
    iget-object p1, p0, LU3/n$g;->d:Lz3/r;

    .line 13
    .line 14
    iget p2, p1, Lz3/r;->v:I

    .line 15
    .line 16
    const/4 p3, -0x1

    .line 17
    if-eq p2, p3, :cond_1

    .line 18
    .line 19
    iget p1, p1, Lz3/r;->w:I

    .line 20
    .line 21
    if-ne p1, p3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    mul-int p3, p2, p1

    .line 25
    .line 26
    :cond_1
    :goto_0
    iput p3, p0, LU3/n$b;->f:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LU3/n$b;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LU3/n$b;

    .line 2
    .line 3
    iget p0, p0, LU3/n$b;->f:I

    .line 4
    .line 5
    iget p1, p1, LU3/n$b;->f:I

    .line 6
    .line 7
    invoke-static {p0, p1}, Ljava/lang/Integer;->compare(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final bridge synthetic e(LU3/n$g;)Z
    .locals 0

    .line 1
    check-cast p1, LU3/n$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0
.end method
