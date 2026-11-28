.class public final synthetic LSb/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LU0/d;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(LU0/d;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/b;->a:LU0/d;

    .line 5
    .line 6
    iput p2, p0, LSb/b;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LO1/c;

    .line 2
    .line 3
    const-string v0, "$this$offset"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LSb/b;->a:LU0/d;

    .line 9
    .line 10
    iget v0, v0, LU0/d;->d:F

    .line 11
    .line 12
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget p0, p0, LSb/b;->b:F

    .line 17
    .line 18
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    add-int/2addr p0, v0

    .line 23
    const/4 p1, 0x0

    .line 24
    int-to-long v0, p1

    .line 25
    const/16 p1, 0x20

    .line 26
    .line 27
    shl-long/2addr v0, p1

    .line 28
    int-to-long p0, p0

    .line 29
    const-wide v2, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr p0, v2

    .line 35
    or-long/2addr p0, v0

    .line 36
    new-instance v0, LO1/j;

    .line 37
    .line 38
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method
