.class public final LKj/c;
.super LKj/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LKj/b<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public final c:LKj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/h<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKj/h;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKj/h<",
            "TK;TV;>;TK;TV;)V"
        }
    .end annotation

    .line 1
    const-string v0, "parentIterator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2, p3}, LKj/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LKj/c;->c:LKj/h;

    .line 10
    .line 11
    iput-object p3, p0, LKj/c;->d:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LKj/c;->d:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKj/c;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p1, p0, LKj/c;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p0, LKj/c;->c:LKj/h;

    .line 6
    .line 7
    iget-object v1, v1, LKj/h;->a:LKj/f;

    .line 8
    .line 9
    iget-object v2, v1, LKj/f;->e:LKj/e;

    .line 10
    .line 11
    iget-object p0, p0, LKj/b;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {v2, p0}, LKj/e;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-boolean v3, v1, LE0/e;->c:Z

    .line 21
    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    iget-object v3, v1, LE0/e;->d:[Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, [LE0/u;

    .line 29
    .line 30
    iget v4, v1, LE0/e;->b:I

    .line 31
    .line 32
    aget-object v3, v3, v4

    .line 33
    .line 34
    iget-object v4, v3, LE0/u;->b:[Ljava/lang/Object;

    .line 35
    .line 36
    iget v3, v3, LE0/u;->d:I

    .line 37
    .line 38
    aget-object v3, v4, v3

    .line 39
    .line 40
    invoke-virtual {v2, p0, p1}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move p1, p0

    .line 52
    :goto_0
    iget-object v4, v2, LKj/e;->c:LKj/s;

    .line 53
    .line 54
    invoke-virtual {v1, p1, v4, v3, p0}, LKj/f;->f(ILKj/s;Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_3
    invoke-virtual {v2, p0, p1}, LKj/e;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    :goto_1
    iget p0, v2, LKj/e;->e:I

    .line 68
    .line 69
    iput p0, v1, LKj/f;->h:I

    .line 70
    .line 71
    return-object v0
.end method
