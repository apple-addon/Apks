.class public abstract LUf/h$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public final synthetic d:LUf/h;


# direct methods
.method public constructor <init>(LUf/h;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUf/h$a;->d:LUf/h;

    .line 5
    .line 6
    iget-object p1, p1, LUf/h;->c:LUf/i0;

    .line 7
    .line 8
    iget v0, p1, LUf/i0;->c:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    move v0, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iput v0, p0, LUf/h$a;->a:I

    .line 17
    .line 18
    iput v1, p0, LUf/h$a;->b:I

    .line 19
    .line 20
    iget p1, p1, LUf/i0;->d:I

    .line 21
    .line 22
    iput p1, p0, LUf/h$a;->c:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public abstract a(I)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation
.end method

.method public final hasNext()Z
    .locals 2

    .line 1
    iget-object v0, p0, LUf/h$a;->d:LUf/h;

    .line 2
    .line 3
    iget-object v0, v0, LUf/h;->c:LUf/i0;

    .line 4
    .line 5
    iget v0, v0, LUf/i0;->d:I

    .line 6
    .line 7
    iget v1, p0, LUf/h$a;->c:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget p0, p0, LUf/h$a;->a:I

    .line 12
    .line 13
    if-ltz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 20
    .line 21
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LUf/h$a;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, LUf/h$a;->a:I

    .line 8
    .line 9
    invoke-virtual {p0, v0}, LUf/h$a;->a(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, LUf/h$a;->a:I

    .line 14
    .line 15
    iput v1, p0, LUf/h$a;->b:I

    .line 16
    .line 17
    iget-object v2, p0, LUf/h$a;->d:LUf/h;

    .line 18
    .line 19
    iget-object v2, v2, LUf/h;->c:LUf/i0;

    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    iget v2, v2, LUf/i0;->c:I

    .line 24
    .line 25
    if-ge v1, v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, -0x1

    .line 29
    :goto_0
    iput v1, p0, LUf/h$a;->a:I

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0
.end method

.method public final remove()V
    .locals 8

    .line 1
    iget-object v0, p0, LUf/h$a;->d:LUf/h;

    .line 2
    .line 3
    iget-object v1, v0, LUf/h;->c:LUf/i0;

    .line 4
    .line 5
    iget v1, v1, LUf/i0;->d:I

    .line 6
    .line 7
    iget v2, p0, LUf/h$a;->c:I

    .line 8
    .line 9
    if-ne v1, v2, :cond_1

    .line 10
    .line 11
    iget v1, p0, LUf/h$a;->b:I

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, -0x1

    .line 15
    if-eq v1, v3, :cond_0

    .line 16
    .line 17
    move v1, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    const-string v4, "no calls to next() since the last call to remove()"

    .line 21
    .line 22
    invoke-static {v4, v1}, LF3/m;->x(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    iget-wide v4, v0, LUf/h;->d:J

    .line 26
    .line 27
    iget-object v1, v0, LUf/h;->c:LUf/i0;

    .line 28
    .line 29
    iget v6, p0, LUf/h$a;->b:I

    .line 30
    .line 31
    invoke-virtual {v1, v6}, LUf/i0;->g(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    int-to-long v6, v1

    .line 36
    sub-long/2addr v4, v6

    .line 37
    iput-wide v4, v0, LUf/h;->d:J

    .line 38
    .line 39
    iget-object v1, v0, LUf/h;->c:LUf/i0;

    .line 40
    .line 41
    iget v4, p0, LUf/h$a;->a:I

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    sub-int/2addr v4, v2

    .line 47
    iput v4, p0, LUf/h$a;->a:I

    .line 48
    .line 49
    iput v3, p0, LUf/h$a;->b:I

    .line 50
    .line 51
    iget-object v0, v0, LUf/h;->c:LUf/i0;

    .line 52
    .line 53
    iget v0, v0, LUf/i0;->d:I

    .line 54
    .line 55
    iput v0, p0, LUf/h$a;->c:I

    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 61
    .line 62
    .line 63
    throw p0
.end method
