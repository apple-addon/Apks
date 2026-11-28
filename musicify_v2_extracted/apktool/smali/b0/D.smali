.class public final synthetic Lb0/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lb0/D;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/D;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb0/D;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lb0/D;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb0/D;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lz0/D1;

    .line 9
    .line 10
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object p0, p0, Lb0/D;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lz0/D1;

    .line 23
    .line 24
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    mul-float/2addr p0, v0

    .line 35
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :pswitch_0
    iget-object v0, p0, Lb0/D;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Loi/l;

    .line 43
    .line 44
    iget-object p0, p0, Lb0/D;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_1
    iget-object v0, p0, Lb0/D;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, LE1/L;

    .line 57
    .line 58
    iget-object p0, p0, Lb0/D;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Lz0/t0;

    .line 61
    .line 62
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, LE1/L;

    .line 67
    .line 68
    iget-wide v1, v1, LE1/L;->b:J

    .line 69
    .line 70
    iget-wide v3, v0, LE1/L;->b:J

    .line 71
    .line 72
    invoke-static {v3, v4, v1, v2}, Lz1/W;->c(JJ)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_0

    .line 77
    .line 78
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, LE1/L;

    .line 83
    .line 84
    iget-object v1, v1, LE1/L;->c:Lz1/W;

    .line 85
    .line 86
    iget-object v2, v0, LE1/L;->c:Lz1/W;

    .line 87
    .line 88
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_1

    .line 93
    .line 94
    :cond_0
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
