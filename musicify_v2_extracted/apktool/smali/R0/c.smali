.class public final LR0/c;
.super Landroid/view/View$DragShadowBuilder;
.source "MusicApp"


# instance fields
.field public final a:LO1/d;

.field public final b:J

.field public final c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LX0/e;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO1/d;JLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/view/View$DragShadowBuilder;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR0/c;->a:LO1/d;

    .line 5
    .line 6
    iput-wide p2, p0, LR0/c;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LR0/c;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onDrawShadow(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    new-instance v0, LX0/a;

    .line 2
    .line 3
    invoke-direct {v0}, LX0/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 7
    .line 8
    invoke-static {p1}, LV0/c;->a(Landroid/graphics/Canvas;)LV0/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v2, v0, LX0/a;->a:LX0/a$a;

    .line 13
    .line 14
    iget-object v3, v2, LX0/a$a;->a:LO1/c;

    .line 15
    .line 16
    iget-object v4, v2, LX0/a$a;->b:LO1/n;

    .line 17
    .line 18
    iget-object v5, v2, LX0/a$a;->c:LV0/x;

    .line 19
    .line 20
    iget-wide v6, v2, LX0/a$a;->d:J

    .line 21
    .line 22
    iget-object v8, p0, LR0/c;->a:LO1/d;

    .line 23
    .line 24
    iput-object v8, v2, LX0/a$a;->a:LO1/c;

    .line 25
    .line 26
    iput-object v1, v2, LX0/a$a;->b:LO1/n;

    .line 27
    .line 28
    iput-object p1, v2, LX0/a$a;->c:LV0/x;

    .line 29
    .line 30
    iget-wide v8, p0, LR0/c;->b:J

    .line 31
    .line 32
    iput-wide v8, v2, LX0/a$a;->d:J

    .line 33
    .line 34
    invoke-virtual {p1}, LV0/b;->save()V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, LR0/c;->c:Loi/l;

    .line 38
    .line 39
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, LV0/b;->g()V

    .line 43
    .line 44
    .line 45
    iput-object v3, v2, LX0/a$a;->a:LO1/c;

    .line 46
    .line 47
    iput-object v4, v2, LX0/a$a;->b:LO1/n;

    .line 48
    .line 49
    iput-object v5, v2, LX0/a$a;->c:LV0/x;

    .line 50
    .line 51
    iput-wide v6, v2, LX0/a$a;->d:J

    .line 52
    .line 53
    return-void
.end method

.method public final onProvideShadowMetrics(Landroid/graphics/Point;Landroid/graphics/Point;)V
    .locals 5

    .line 1
    iget-wide v0, p0, LR0/c;->b:J

    .line 2
    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    shr-long v2, v0, v2

    .line 6
    .line 7
    long-to-int v2, v2

    .line 8
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    iget-object p0, p0, LR0/c;->a:LO1/d;

    .line 13
    .line 14
    invoke-virtual {p0}, LO1/d;->getDensity()F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    div-float/2addr v2, v3

    .line 19
    invoke-interface {p0, v2}, LO1/c;->x0(F)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const-wide v3, 0xffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    and-long/2addr v0, v3

    .line 29
    long-to-int v0, v0

    .line 30
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0}, LO1/d;->getDensity()F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    div-float/2addr v0, v1

    .line 39
    invoke-interface {p0, v0}, LO1/c;->x0(F)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-virtual {p1, v2, p0}, Landroid/graphics/Point;->set(II)V

    .line 44
    .line 45
    .line 46
    iget p0, p1, Landroid/graphics/Point;->x:I

    .line 47
    .line 48
    div-int/lit8 p0, p0, 0x2

    .line 49
    .line 50
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 51
    .line 52
    div-int/lit8 p1, p1, 0x2

    .line 53
    .line 54
    invoke-virtual {p2, p0, p1}, Landroid/graphics/Point;->set(II)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
