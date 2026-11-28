.class public final synthetic LWb/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LWb/A;LWb/b;Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/C;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LWb/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWb/v;->b:Ljava/lang/Object;

    iput-object p2, p0, LWb/v;->c:Ljava/lang/Object;

    iput-object p3, p0, LWb/v;->d:Ljava/lang/Object;

    iput-object p4, p0, LWb/v;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lw0/o0;Lw0/c4;Lw0/n6;LH0/h;I)V
    .locals 0

    .line 2
    const/4 p5, 0x1

    iput p5, p0, LWb/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWb/v;->b:Ljava/lang/Object;

    iput-object p2, p0, LWb/v;->c:Ljava/lang/Object;

    iput-object p3, p0, LWb/v;->d:Ljava/lang/Object;

    iput-object p4, p0, LWb/v;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LWb/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/16 p1, 0xc01

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-object p1, p0, LWb/v;->e:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v4, p1

    .line 23
    check-cast v4, LH0/h;

    .line 24
    .line 25
    iget-object p1, p0, LWb/v;->b:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v1, p1

    .line 28
    check-cast v1, Lw0/o0;

    .line 29
    .line 30
    iget-object p1, p0, LWb/v;->c:Ljava/lang/Object;

    .line 31
    .line 32
    move-object v2, p1

    .line 33
    check-cast v2, Lw0/c4;

    .line 34
    .line 35
    iget-object p0, p0, LWb/v;->d:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    check-cast v3, Lw0/n6;

    .line 39
    .line 40
    invoke-static/range {v1 .. v6}, Lw0/Z1;->b(Lw0/o0;Lw0/c4;Lw0/n6;LH0/h;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    check-cast p1, Li1/x;

    .line 47
    .line 48
    check-cast p2, Ljava/lang/Float;

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-static {p1, v0}, LOc/c;->m(Li1/x;Z)J

    .line 56
    .line 57
    .line 58
    move-result-wide v1

    .line 59
    sget-object v3, LWb/C;->Companion:LWb/C$a;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {p2}, LWb/C$a;->a(F)LWb/C;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    iget-object v4, p0, LWb/v;->b:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v4, LWb/A;

    .line 73
    .line 74
    invoke-virtual {v4, v3}, LWb/A;->a(LWb/C;)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-lez v3, :cond_0

    .line 79
    .line 80
    const/16 v3, 0x20

    .line 81
    .line 82
    shr-long v3, v1, v3

    .line 83
    .line 84
    long-to-int v3, v3

    .line 85
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const-wide v4, 0xffffffffL

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    and-long/2addr v1, v4

    .line 95
    long-to-int v1, v1

    .line 96
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    iget-object v2, p0, LWb/v;->c:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v2, LWb/b;

    .line 103
    .line 104
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    float-to-double v4, v1

    .line 109
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    float-to-double v6, v1

    .line 114
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 115
    .line 116
    .line 117
    move-result-wide v3

    .line 118
    double-to-float v1, v3

    .line 119
    iget v2, v2, LWb/b;->g:F

    .line 120
    .line 121
    float-to-double v2, v2

    .line 122
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 123
    .line 124
    .line 125
    move-result-wide v2

    .line 126
    double-to-float v2, v2

    .line 127
    cmpg-float v1, v1, v2

    .line 128
    .line 129
    if-gez v1, :cond_0

    .line 130
    .line 131
    iget-object v1, p0, LWb/v;->d:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v1, Lkotlin/jvm/internal/B;

    .line 134
    .line 135
    iput-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 136
    .line 137
    iget-object p0, p0, LWb/v;->e:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p0, Lkotlin/jvm/internal/C;

    .line 140
    .line 141
    iput p2, p0, Lkotlin/jvm/internal/C;->a:F

    .line 142
    .line 143
    invoke-virtual {p1}, Li1/x;->a()V

    .line 144
    .line 145
    .line 146
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
