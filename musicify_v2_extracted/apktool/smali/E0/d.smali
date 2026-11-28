.class public LE0/d;
.super Lbi/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lbi/e<",
        "TK;TV;>;"
    }
.end annotation


# static fields
.field public static final c:LE0/d;


# instance fields
.field public final a:LE0/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE0/t<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LE0/d;

    .line 2
    .line 3
    sget-object v1, LE0/t;->e:LE0/t;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LE0/d;-><init>(LE0/t;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LE0/d;->c:LE0/d;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(LE0/t;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE0/t<",
            "TK;TV;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE0/d;->a:LE0/t;

    .line 5
    .line 6
    iput p2, p0, LE0/d;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LE0/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LE0/n;-><init>(LE0/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final c()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, LE0/p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LE0/p;-><init>(LE0/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iget-object p0, p0, LE0/d;->a:LE0/t;

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0, p1}, LE0/t;->d(IILjava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, LE0/d;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 1

    .line 1
    new-instance v0, LE0/r;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LE0/r;-><init>(LE0/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iget-object p0, p0, LE0/d;->a:LE0/t;

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0, p1}, LE0/t;->g(IILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final h(Ljava/lang/Object;LF0/a;)LE0/d;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    iget-object v2, p0, LE0/d;->a:LE0/t;

    .line 11
    .line 12
    invoke-virtual {v2, v1, v0, p1, p2}, LE0/t;->u(IILjava/lang/Object;Ljava/lang/Object;)LE0/t$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    new-instance p2, LE0/d;

    .line 20
    .line 21
    iget-object v0, p1, LE0/t$a;->a:LE0/t;

    .line 22
    .line 23
    iget p1, p1, LE0/t$a;->b:I

    .line 24
    .line 25
    iget p0, p0, LE0/d;->b:I

    .line 26
    .line 27
    add-int/2addr p0, p1

    .line 28
    invoke-direct {p2, v0, p0}, LE0/d;-><init>(LE0/t;I)V

    .line 29
    .line 30
    .line 31
    return-object p2
.end method
