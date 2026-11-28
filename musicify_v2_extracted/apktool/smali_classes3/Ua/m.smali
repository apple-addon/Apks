.class public final synthetic LUa/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/n;

.field public final synthetic b:LI/c;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(LV0/n;LI/c;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/m;->a:LV0/n;

    .line 5
    .line 6
    iput-object p2, p0, LUa/m;->b:LI/c;

    .line 7
    .line 8
    iput p3, p0, LUa/m;->c:F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LV0/M;

    .line 2
    .line 3
    const-string v0, "$this$graphicsLayer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, LV0/a0;->a:LV0/a0$a;

    .line 9
    .line 10
    invoke-interface {p1, v0}, LV0/M;->B1(LV0/f0;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LUa/m;->a:LV0/n;

    .line 14
    .line 15
    invoke-interface {p1, v0}, LV0/M;->L(LV0/b0;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LUa/m;->b:LI/c;

    .line 19
    .line 20
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const v2, 0x3f99999a    # 1.2f

    .line 31
    .line 32
    .line 33
    mul-float/2addr v1, v2

    .line 34
    invoke-interface {p1, v1}, LV0/M;->r0(F)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    mul-float/2addr v0, v2

    .line 48
    invoke-interface {p1, v0}, LV0/M;->f1(F)V

    .line 49
    .line 50
    .line 51
    iget p0, p0, LUa/m;->c:F

    .line 52
    .line 53
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
