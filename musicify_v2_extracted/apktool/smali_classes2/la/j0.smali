.class public final synthetic Lla/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:LY0/e;


# direct methods
.method public synthetic constructor <init>(FFLY0/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lla/j0;->a:F

    .line 5
    .line 6
    iput p2, p0, Lla/j0;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lla/j0;->c:LY0/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lla/j0;->c:LY0/e;

    .line 2
    .line 3
    check-cast p1, LX0/c;

    .line 4
    .line 5
    const-string v1, "$this$drawWithContent"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v1, p0, Lla/j0;->a:F

    .line 11
    .line 12
    invoke-interface {p1, v1}, LO1/c;->A1(F)F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    cmpg-float v3, v1, v2

    .line 18
    .line 19
    if-gtz v3, :cond_0

    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    iget p0, p0, Lla/j0;->b:F

    .line 25
    .line 26
    invoke-interface {p1, p0}, LO1/c;->A1(F)F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    div-float v1, p0, v1

    .line 31
    .line 32
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, LX0/a$b;->d()J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    invoke-virtual {v3}, LX0/a$b;->a()LV0/x;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-interface {v6}, LV0/x;->save()V

    .line 45
    .line 46
    .line 47
    :try_start_0
    iget-object v6, v3, LX0/a$b;->a:LX0/b;

    .line 48
    .line 49
    const/high16 v7, 0x41000000    # 8.0f

    .line 50
    .line 51
    mul-float/2addr v7, v1

    .line 52
    sub-float/2addr p0, v7

    .line 53
    const/4 v7, 0x1

    .line 54
    invoke-static {v6, v2, p0, v7}, LX0/g;->e(LX0/g;FFI)V

    .line 55
    .line 56
    .line 57
    neg-float p0, v1

    .line 58
    const/high16 v1, 0x3f800000    # 1.0f

    .line 59
    .line 60
    const-wide/16 v7, 0x0

    .line 61
    .line 62
    invoke-virtual {v6, v1, p0, v7, v8}, LX0/b;->b(FFJ)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1, v0}, LY0/g;->a(LX0/e;LY0/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    invoke-static {v3, v4, v5}, LH/a;->i(LX0/a$b;J)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    invoke-static {v3, v4, v5}, LH/a;->i(LX0/a$b;J)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method
