.class public final LKh/l;
.super Lzh/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lzh/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/l;->a:[Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/l$a;

    .line 2
    .line 3
    iget-object p0, p0, LKh/l;->a:[Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, LKh/l$a;-><init>(Lzh/k;[Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 9
    .line 10
    .line 11
    iget-boolean p1, v0, LKh/l$a;->d:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    array-length p1, p0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    if-ge v1, p1, :cond_2

    .line 19
    .line 20
    iget-boolean v2, v0, LKh/l$a;->e:Z

    .line 21
    .line 22
    if-nez v2, :cond_2

    .line 23
    .line 24
    aget-object v2, p0, v1

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    iget-object p0, v0, LKh/l$a;->a:Lzh/k;

    .line 29
    .line 30
    new-instance p1, Ljava/lang/NullPointerException;

    .line 31
    .line 32
    const-string v0, "The element at index "

    .line 33
    .line 34
    const-string v2, " is null"

    .line 35
    .line 36
    invoke-static {v1, v0, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p0, p1}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-object v3, v0, LKh/l$a;->a:Lzh/k;

    .line 48
    .line 49
    invoke-interface {v3, v2}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-boolean p0, v0, LKh/l$a;->e:Z

    .line 56
    .line 57
    if-nez p0, :cond_3

    .line 58
    .line 59
    iget-object p0, v0, LKh/l$a;->a:Lzh/k;

    .line 60
    .line 61
    invoke-interface {p0}, Lzh/k;->b()V

    .line 62
    .line 63
    .line 64
    :cond_3
    :goto_1
    return-void
.end method
