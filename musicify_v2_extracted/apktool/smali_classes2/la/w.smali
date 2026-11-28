.class public final synthetic Lla/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/D1;


# direct methods
.method public synthetic constructor <init>(Lz0/D1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lla/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lla/w;->b:Lz0/D1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lla/w;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LX0/e;

    .line 8
    .line 9
    const-string p1, "$this$drawBehind"

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lla/w;->b:Lz0/D1;

    .line 15
    .line 16
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result v8

    .line 26
    const/4 p0, 0x0

    .line 27
    cmpl-float p0, v8, p0

    .line 28
    .line 29
    if-lez p0, :cond_0

    .line 30
    .line 31
    sget-wide v2, LV0/y;->b:J

    .line 32
    .line 33
    const-wide/16 v6, 0x0

    .line 34
    .line 35
    const/4 v9, 0x0

    .line 36
    const-wide/16 v4, 0x0

    .line 37
    .line 38
    const/16 v10, 0x76

    .line 39
    .line 40
    invoke-static/range {v1 .. v10}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 41
    .line 42
    .line 43
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    move-object v0, p1

    .line 47
    check-cast v0, LX0/e;

    .line 48
    .line 49
    const-string p1, "$this$drawBehind"

    .line 50
    .line 51
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lla/w;->b:Lz0/D1;

    .line 55
    .line 56
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Ljava/lang/Number;

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    const/4 p0, 0x0

    .line 67
    cmpl-float p0, v7, p0

    .line 68
    .line 69
    if-lez p0, :cond_1

    .line 70
    .line 71
    sget-wide v1, LV0/y;->b:J

    .line 72
    .line 73
    const-wide/16 v5, 0x0

    .line 74
    .line 75
    const/4 v8, 0x0

    .line 76
    const-wide/16 v3, 0x0

    .line 77
    .line 78
    const/16 v9, 0x76

    .line 79
    .line 80
    invoke-static/range {v0 .. v9}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 81
    .line 82
    .line 83
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
