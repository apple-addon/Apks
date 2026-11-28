.class public final LA1/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:I

.field public b:F

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILv1/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LA1/m;->a:I

    .line 3
    iput-object p2, p0, LA1/m;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LA1/D;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LA1/m;->c:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 6
    iput p1, p0, LA1/m;->a:I

    return-void
.end method


# virtual methods
.method public a(ZZZI)F
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LA1/m;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v2, LA1/D;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v3, v2, LA1/D;->f:Landroid/text/Layout;

    .line 10
    .line 11
    invoke-static {v3, p4, p1}, Ls7/x;->d(Landroid/text/Layout;IZ)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    iget-object v4, v2, LA1/D;->f:Landroid/text/Layout;

    .line 16
    .line 17
    invoke-virtual {v4, v3}, Landroid/text/Layout;->getLineStart(I)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {v2, v3}, LA1/D;->f(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eq p4, v4, :cond_1

    .line 26
    .line 27
    if-ne p4, v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v3, v1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v3, v0

    .line 33
    :goto_1
    mul-int/lit8 v4, p4, 0x4

    .line 34
    .line 35
    if-eqz p3, :cond_2

    .line 36
    .line 37
    if-eqz v3, :cond_4

    .line 38
    .line 39
    move v0, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    if-eqz v3, :cond_3

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    goto :goto_2

    .line 45
    :cond_3
    const/4 v0, 0x3

    .line 46
    :cond_4
    :goto_2
    add-int/2addr v4, v0

    .line 47
    iget v0, p0, LA1/m;->a:I

    .line 48
    .line 49
    if-ne v0, v4, :cond_5

    .line 50
    .line 51
    iget p0, p0, LA1/m;->b:F

    .line 52
    .line 53
    return p0

    .line 54
    :cond_5
    if-eqz p3, :cond_6

    .line 55
    .line 56
    invoke-virtual {v2, p4, p1}, LA1/D;->h(IZ)F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    goto :goto_3

    .line 61
    :cond_6
    invoke-virtual {v2, p4, p1}, LA1/D;->i(IZ)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    :goto_3
    if-eqz p2, :cond_7

    .line 66
    .line 67
    iput v4, p0, LA1/m;->a:I

    .line 68
    .line 69
    iput p1, p0, LA1/m;->b:F

    .line 70
    .line 71
    :cond_7
    return p1
.end method

.method public b(FLgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lv1/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lv1/g;

    .line 7
    .line 8
    iget v1, v0, Lv1/g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lv1/g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv1/g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lv1/g;-><init>(LA1/m;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lv1/g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lv1/g;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p2, Ljava/lang/Float;

    .line 52
    .line 53
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 54
    .line 55
    .line 56
    iput v3, v0, Lv1/g;->c:I

    .line 57
    .line 58
    iget-object p1, p0, LA1/m;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p1, Lv1/d;

    .line 61
    .line 62
    invoke-virtual {p1, p2, v0}, Lv1/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-ne p2, v1, :cond_3

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/Number;

    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget p2, p0, LA1/m;->b:F

    .line 76
    .line 77
    add-float/2addr p2, p1

    .line 78
    iput p2, p0, LA1/m;->b:F

    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
