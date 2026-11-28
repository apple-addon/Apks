.class public final synthetic LTa/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LTa/W;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LTa/W;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, LTa/W;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LTa/W;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LI/X$b;

    .line 7
    .line 8
    const-string v0, "$this$keyframes"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LTa/W;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lcom/apple/android/music/common/views/Z;

    .line 16
    .line 17
    iget-object v1, v0, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/common/EmojiModel;->getMDurationMillis()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iput v1, p1, LI/Y;->a:I

    .line 24
    .line 25
    iget-object v0, v0, Lcom/apple/android/music/common/views/Z;->k:Lcom/apple/android/music/common/EmojiModel;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/common/EmojiModel;->getMDelayMillis()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget p0, p0, LTa/W;->b:I

    .line 32
    .line 33
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ljava/lang/Number;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    iput p0, p1, LI/Y;->b:I

    .line 44
    .line 45
    const/high16 p0, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-virtual {p1, v1, v0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const/16 v0, 0x26c

    .line 60
    .line 61
    invoke-virtual {p1, v0, p0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const/16 v0, 0x398

    .line 70
    .line 71
    invoke-virtual {p1, v0, p0}, LI/X$b;->b(ILjava/lang/Object;)LI/X$a;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_0
    move-object v0, p1

    .line 78
    check-cast v0, LX0/c;

    .line 79
    .line 80
    const-string p1, "$this$onDrawWithContent"

    .line 81
    .line 82
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, LTa/W;->c:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p1, LTa/h;

    .line 88
    .line 89
    instance-of v1, p1, LTa/h$a;

    .line 90
    .line 91
    iget v8, p0, LTa/W;->b:I

    .line 92
    .line 93
    if-eqz v1, :cond_0

    .line 94
    .line 95
    check-cast p1, LTa/h$a;

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    move v9, v8

    .line 99
    const/4 v8, 0x0

    .line 100
    iget-object v1, p1, LTa/h$a;->a:LV0/v;

    .line 101
    .line 102
    const-wide/16 v2, 0x0

    .line 103
    .line 104
    const-wide/16 v4, 0x0

    .line 105
    .line 106
    const/4 v6, 0x0

    .line 107
    const/16 v10, 0x3e

    .line 108
    .line 109
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_0
    move v9, v8

    .line 114
    instance-of p0, p1, LTa/h$b;

    .line 115
    .line 116
    if-eqz p0, :cond_1

    .line 117
    .line 118
    check-cast p1, LTa/h$b;

    .line 119
    .line 120
    const-wide/16 v5, 0x0

    .line 121
    .line 122
    const/4 v7, 0x0

    .line 123
    iget-wide v1, p1, LTa/h$b;->a:J

    .line 124
    .line 125
    const-wide/16 v3, 0x0

    .line 126
    .line 127
    move v8, v9

    .line 128
    const/16 v9, 0x3e

    .line 129
    .line 130
    invoke-static/range {v0 .. v9}, LX0/e;->u1(LX0/e;JJJFII)V

    .line 131
    .line 132
    .line 133
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_1
    new-instance p0, Lai/n;

    .line 137
    .line 138
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 139
    .line 140
    .line 141
    throw p0

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
