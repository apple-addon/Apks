.class public final LFj/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFj/i;
.implements LFj/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LFj/i<",
        "TT;>;",
        "LFj/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LFj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LFj/i<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(LFj/i;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/i<",
            "+TT;>;II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LFj/u;->a:LFj/i;

    .line 5
    .line 6
    iput p2, p0, LFj/u;->b:I

    .line 7
    .line 8
    iput p3, p0, LFj/u;->c:I

    .line 9
    .line 10
    if-ltz p2, :cond_2

    .line 11
    .line 12
    if-ltz p3, :cond_1

    .line 13
    .line 14
    if-lt p3, p2, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p0, "endIndex should be not less than startIndex, but was "

    .line 18
    .line 19
    const-string p1, " < "

    .line 20
    .line 21
    invoke-static {p3, p2, p0, p1}, LJ3/r;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    const-string p0, "endIndex should be non-negative, but is "

    .line 36
    .line 37
    invoke-static {p3, p0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    const-string p0, "startIndex should be non-negative, but is "

    .line 52
    .line 53
    invoke-static {p2, p0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method


# virtual methods
.method public final a(I)LFj/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, LFj/u;->c:I

    .line 2
    .line 3
    iget v1, p0, LFj/u;->b:I

    .line 4
    .line 5
    sub-int v2, v0, v1

    .line 6
    .line 7
    if-lt p1, v2, :cond_0

    .line 8
    .line 9
    sget-object p0, LFj/d;->a:LFj/d;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v2, LFj/u;

    .line 13
    .line 14
    add-int/2addr v1, p1

    .line 15
    iget-object p0, p0, LFj/u;->a:LFj/i;

    .line 16
    .line 17
    invoke-direct {v2, p0, v1, v0}, LFj/u;-><init>(LFj/i;II)V

    .line 18
    .line 19
    .line 20
    return-object v2
.end method

.method public final b(I)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, LFj/u;->c:I

    .line 2
    .line 3
    iget v1, p0, LFj/u;->b:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v0, LFj/u;

    .line 10
    .line 11
    add-int/2addr p1, v1

    .line 12
    iget-object p0, p0, LFj/u;->a:LFj/i;

    .line 13
    .line 14
    invoke-direct {v0, p0, v1, p1}, LFj/u;-><init>(LFj/i;II)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LFj/u$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LFj/u$a;-><init>(LFj/u;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
