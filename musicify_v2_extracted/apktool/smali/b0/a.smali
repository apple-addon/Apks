.class public final synthetic Lb0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(FLV0/O;LV0/r;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lb0/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lb0/a;->b:F

    iput-object p2, p0, Lb0/a;->c:Ljava/lang/Object;

    iput-object p3, p0, Lb0/a;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lm1/y0;Lw0/U5;F)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lb0/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/a;->c:Ljava/lang/Object;

    iput-object p2, p0, Lb0/a;->d:Ljava/lang/Object;

    iput p3, p0, Lb0/a;->b:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lb0/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lm1/y0$a;

    .line 7
    .line 8
    iget-object v0, p0, Lb0/a;->d:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lw0/U5;

    .line 11
    .line 12
    iget-object v0, v0, Lw0/U5;->U:LI/c;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    :goto_0
    float-to-int v0, v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget v0, p0, Lb0/a;->b:F

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object p0, p0, Lb0/a;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Lm1/y0;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-static {p1, p0, v0, v1}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    iget v0, p0, Lb0/a;->b:F

    .line 43
    .line 44
    iget-object v1, p0, Lb0/a;->c:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v3, v1

    .line 47
    check-cast v3, LV0/O;

    .line 48
    .line 49
    iget-object p0, p0, Lb0/a;->d:Ljava/lang/Object;

    .line 50
    .line 51
    move-object v7, p0

    .line 52
    check-cast v7, LV0/r;

    .line 53
    .line 54
    move-object v2, p1

    .line 55
    check-cast v2, LX0/c;

    .line 56
    .line 57
    invoke-interface {v2}, LX0/c;->Z1()V

    .line 58
    .line 59
    .line 60
    invoke-interface {v2}, LX0/e;->E1()LX0/a$b;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, LX0/a$b;->d()J

    .line 65
    .line 66
    .line 67
    move-result-wide v10

    .line 68
    invoke-virtual {p0}, LX0/a$b;->a()LV0/x;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-interface {p1}, LV0/x;->save()V

    .line 73
    .line 74
    .line 75
    :try_start_0
    iget-object p1, p0, LX0/a$b;->a:LX0/b;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    const/4 v4, 0x2

    .line 79
    invoke-static {p1, v0, v1, v4}, LX0/g;->e(LX0/g;FFI)V

    .line 80
    .line 81
    .line 82
    const/high16 v0, 0x42340000    # 45.0f

    .line 83
    .line 84
    const-wide/16 v4, 0x0

    .line 85
    .line 86
    invoke-virtual {p1, v4, v5, v0}, LX0/b;->d(JF)V

    .line 87
    .line 88
    .line 89
    const/4 v8, 0x0

    .line 90
    const/16 v9, 0x2e

    .line 91
    .line 92
    const-wide/16 v4, 0x0

    .line 93
    .line 94
    const/4 v6, 0x0

    .line 95
    invoke-static/range {v2 .. v9}, LX0/e;->U0(LX0/e;LV0/O;JFLV0/z;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    invoke-static {p0, v10, v11}, LH/a;->i(LX0/a$b;J)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    move-object p1, v0

    .line 106
    invoke-static {p0, v10, v11}, LH/a;->i(LX0/a$b;J)V

    .line 107
    .line 108
    .line 109
    throw p1

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
