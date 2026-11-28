.class public final LKj/v;
.super LE0/u;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LE0/u;"
    }
.end annotation


# instance fields
.field public final e:LKj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKj/h<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKj/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKj/h<",
            "TK;TV;>;)V"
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
    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, v0}, LE0/u;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LKj/v;->e:LKj/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final next()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LE0/u;->d:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    iput v1, p0, LE0/u;->d:I

    .line 6
    .line 7
    new-instance v1, LKj/c;

    .line 8
    .line 9
    iget-object v2, p0, LE0/u;->b:[Ljava/lang/Object;

    .line 10
    .line 11
    aget-object v3, v2, v0

    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    aget-object v0, v2, v0

    .line 16
    .line 17
    iget-object p0, p0, LKj/v;->e:LKj/h;

    .line 18
    .line 19
    invoke-direct {v1, p0, v3, v0}, LKj/c;-><init>(LKj/h;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method
