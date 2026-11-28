.class public final synthetic LL1/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LL1/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LL1/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LL1/g;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LL1/g;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LL1/g;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LL1/g;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    check-cast p2, Ljava/lang/Float;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    check-cast v2, LO/b;

    .line 24
    .line 25
    invoke-interface {v2, p0, p1}, LO/b;->a(FF)V

    .line 26
    .line 27
    .line 28
    check-cast v1, Lkotlin/jvm/internal/C;

    .line 29
    .line 30
    iput p0, v1, Lkotlin/jvm/internal/C;->a:F

    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    move-object v8, p1

    .line 36
    check-cast v8, Lz0/n;

    .line 37
    .line 38
    check-cast p2, Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    sget p1, Landroidx/compose/ui/tooling/PreviewActivity;->W:I

    .line 45
    .line 46
    and-int/lit8 p1, p0, 0x3

    .line 47
    .line 48
    const/4 p2, 0x2

    .line 49
    const/4 v3, 0x1

    .line 50
    if-eq p1, p2, :cond_0

    .line 51
    .line 52
    move p1, v3

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move p1, v0

    .line 55
    :goto_0
    and-int/2addr p0, v3

    .line 56
    invoke-interface {v8, p0, p1}, Lz0/n;->s(IZ)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    check-cast v2, [Ljava/lang/Object;

    .line 63
    .line 64
    invoke-interface {v8, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-nez p0, :cond_1

    .line 73
    .line 74
    sget-object p0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne p1, p0, :cond_2

    .line 77
    .line 78
    :cond_1
    new-instance p1, LL1/i;

    .line 79
    .line 80
    check-cast v1, Lz0/r0;

    .line 81
    .line 82
    invoke-direct {p1, v1, v0, v2}, LL1/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v8, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    move-object v0, p1

    .line 89
    check-cast v0, Loi/a;

    .line 90
    .line 91
    const-wide/16 v5, 0x0

    .line 92
    .line 93
    const/4 v7, 0x0

    .line 94
    const/4 v1, 0x0

    .line 95
    const/4 v2, 0x0

    .line 96
    const-wide/16 v3, 0x0

    .line 97
    .line 98
    const/4 v9, 0x6

    .line 99
    invoke-static/range {v0 .. v9}, Lq0/c0;->a(Loi/a;LO0/i$a;La0/a;JJLq0/F;Lz0/n;I)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    invoke-interface {v8}, Lz0/n;->I()V

    .line 104
    .line 105
    .line 106
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
