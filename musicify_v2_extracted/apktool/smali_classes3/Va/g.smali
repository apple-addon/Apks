.class public final synthetic LVa/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:LTa/f;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(FLTa/f;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/g;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LVa/g;->b:LTa/f;

    .line 7
    .line 8
    iput p3, p0, LVa/g;->c:F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    iget v0, p0, LVa/g;->a:F

    .line 9
    .line 10
    invoke-interface {p1, v0}, LV0/M;->F(F)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LVa/g;->b:LTa/f;

    .line 14
    .line 15
    iget-object v1, v0, LTa/f;->b:LTa/b;

    .line 16
    .line 17
    invoke-virtual {v1}, LTa/b;->b()Lkotlin/Pair;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-interface {p1, v1}, LV0/M;->r0(F)V

    .line 32
    .line 33
    .line 34
    iget-object v0, v0, LTa/f;->b:LTa/b;

    .line 35
    .line 36
    invoke-virtual {v0}, LTa/b;->b()Lkotlin/Pair;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Number;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-interface {p1, v0}, LV0/M;->f1(F)V

    .line 51
    .line 52
    .line 53
    iget p0, p0, LVa/g;->c:F

    .line 54
    .line 55
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x0

    .line 59
    invoke-interface {p1, p0}, LV0/M;->v0(Z)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
