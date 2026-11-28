.class public final Lw0/S3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:LQ/k;

.field public final synthetic d:Lw0/u5;

.field public final synthetic e:LV0/f0;


# direct methods
.method public synthetic constructor <init>(ZLQ/k;Lw0/u5;LV0/f0;I)V
    .locals 0

    .line 1
    iput p5, p0, Lw0/S3;->a:I

    .line 2
    .line 3
    iput-boolean p1, p0, Lw0/S3;->b:Z

    .line 4
    .line 5
    iput-object p2, p0, Lw0/S3;->c:LQ/k;

    .line 6
    .line 7
    iput-object p3, p0, Lw0/S3;->d:Lw0/u5;

    .line 8
    .line 9
    iput-object p4, p0, Lw0/S3;->e:LV0/f0;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, Lw0/S3;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v10, p1

    .line 7
    check-cast v10, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 p2, p1, 0x3

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq p2, v0, :cond_0

    .line 20
    .line 21
    move p2, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p2, 0x0

    .line 24
    :goto_0
    and-int/2addr p1, v1

    .line 25
    invoke-interface {v10, p1, p2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    sget-object v1, Lw0/B5;->a:Lw0/B5;

    .line 32
    .line 33
    iget-object v6, p0, Lw0/S3;->d:Lw0/u5;

    .line 34
    .line 35
    const/high16 v11, 0x6000000

    .line 36
    .line 37
    const/16 v12, 0xc8

    .line 38
    .line 39
    iget-boolean v2, p0, Lw0/S3;->b:Z

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    iget-object v4, p0, Lw0/S3;->c:LQ/k;

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    iget-object v7, p0, Lw0/S3;->e:LV0/f0;

    .line 46
    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    invoke-virtual/range {v1 .. v12}, Lw0/B5;->a(ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFLz0/n;II)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-interface {v10}, Lz0/n;->I()V

    .line 54
    .line 55
    .line 56
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_0
    move-object v9, p1

    .line 60
    check-cast v9, Lz0/n;

    .line 61
    .line 62
    check-cast p2, Ljava/lang/Number;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    and-int/lit8 p2, p1, 0x3

    .line 69
    .line 70
    const/4 v0, 0x2

    .line 71
    const/4 v1, 0x1

    .line 72
    if-eq p2, v0, :cond_2

    .line 73
    .line 74
    move p2, v1

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/4 p2, 0x0

    .line 77
    :goto_2
    and-int/2addr p1, v1

    .line 78
    invoke-interface {v9, p1, p2}, Lz0/n;->s(IZ)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    sget-object v0, Lw0/B5;->a:Lw0/B5;

    .line 85
    .line 86
    iget-object v5, p0, Lw0/S3;->d:Lw0/u5;

    .line 87
    .line 88
    const/high16 v10, 0x6000000

    .line 89
    .line 90
    const/16 v11, 0xc8

    .line 91
    .line 92
    iget-boolean v1, p0, Lw0/S3;->b:Z

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    iget-object v3, p0, Lw0/S3;->c:LQ/k;

    .line 96
    .line 97
    const/4 v4, 0x0

    .line 98
    iget-object v6, p0, Lw0/S3;->e:LV0/f0;

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    const/4 v8, 0x0

    .line 102
    invoke-virtual/range {v0 .. v11}, Lw0/B5;->a(ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFLz0/n;II)V

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_3
    invoke-interface {v9}, Lz0/n;->I()V

    .line 107
    .line 108
    .line 109
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
