.class public final LU1/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU1/p;


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU1/s;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LU1/s;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Loi/l;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LU1/x;->a:Loi/l;

    .line 3
    new-instance v0, LU1/s;

    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU1/j;-><init>(LY1/f;)V

    .line 5
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, LU1/x;->b:LU1/s;

    return-void
.end method


# virtual methods
.method public b(LU1/G;Ljava/util/List;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU1/x;->b:LU1/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU1/j;->a(LU1/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LU1/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LU1/x;

    .line 6
    .line 7
    iget-object p1, p1, LU1/x;->b:LU1/s;

    .line 8
    .line 9
    iget-object p0, p0, LU1/x;->b:LU1/s;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LU1/x;->b:LU1/s;

    .line 2
    .line 3
    iget-object p0, p0, LU1/j;->a:LY1/f;

    .line 4
    .line 5
    invoke-virtual {p0}, LY1/b;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
