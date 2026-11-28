.class public final synthetic LUa/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:I

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(FILz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LUa/W;->a:F

    .line 5
    .line 6
    iput p2, p0, LUa/W;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LUa/W;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "context"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LUa/L;

    .line 9
    .line 10
    invoke-direct {v0, p1}, LUa/L;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, p1, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    iget p1, p0, LUa/W;->a:F

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LUa/L;->a(F)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, LUa/W;->c:Lz0/t0;

    .line 24
    .line 25
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, LUa/e;

    .line 30
    .line 31
    const-string v1, "<set-?>"

    .line 32
    .line 33
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, v0, LUa/L;->T:LUa/e;

    .line 37
    .line 38
    iget p1, v0, LUa/L;->a0:I

    .line 39
    .line 40
    iget p0, p0, LUa/W;->b:I

    .line 41
    .line 42
    if-eq p1, p0, :cond_0

    .line 43
    .line 44
    iput p0, v0, LUa/L;->a0:I

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-object v0
.end method
