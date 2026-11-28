.class public final LKh/z;
.super Lzh/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/z$b;,
        LKh/z$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/i<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:[Lzh/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lzh/j<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field

.field public final c:I


# direct methods
.method public constructor <init>([Lzh/j;LDh/g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/z;->a:[Lzh/j;

    .line 5
    .line 6
    iput-object p2, p0, LKh/z;->b:LDh/g;

    .line 7
    .line 8
    iput p3, p0, LKh/z;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKh/z;->a:[Lzh/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    array-length v1, v0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Lzh/k;->b()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v2, LKh/z$a;

    .line 19
    .line 20
    iget-object v3, p0, LKh/z;->b:LDh/g;

    .line 21
    .line 22
    invoke-direct {v2, p1, v3, v1}, LKh/z$a;-><init>(Lzh/k;LDh/g;I)V

    .line 23
    .line 24
    .line 25
    iget p0, p0, LKh/z;->c:I

    .line 26
    .line 27
    iget-object p1, v2, LKh/z$a;->c:[LKh/z$b;

    .line 28
    .line 29
    array-length v1, p1

    .line 30
    const/4 v3, 0x0

    .line 31
    move v4, v3

    .line 32
    :goto_0
    if-ge v4, v1, :cond_1

    .line 33
    .line 34
    new-instance v5, LKh/z$b;

    .line 35
    .line 36
    invoke-direct {v5, v2, p0}, LKh/z$b;-><init>(LKh/z$a;I)V

    .line 37
    .line 38
    .line 39
    aput-object v5, p1, v4

    .line 40
    .line 41
    add-int/lit8 v4, v4, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->lazySet(I)V

    .line 45
    .line 46
    .line 47
    iget-object p0, v2, LKh/z$a;->a:Lzh/k;

    .line 48
    .line 49
    invoke-interface {p0, v2}, Lzh/k;->a(LAh/b;)V

    .line 50
    .line 51
    .line 52
    :goto_1
    if-ge v3, v1, :cond_3

    .line 53
    .line 54
    iget-boolean p0, v2, LKh/z$a;->e:Z

    .line 55
    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    aget-object p0, v0, v3

    .line 60
    .line 61
    aget-object v4, p1, v3

    .line 62
    .line 63
    invoke-interface {p0, v4}, Lzh/j;->d(Lzh/k;)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    :goto_2
    return-void
.end method
