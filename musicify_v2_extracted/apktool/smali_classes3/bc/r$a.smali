.class public final Lbc/r$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbc/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbc/r$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LW8/c;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LW8/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lbc/r$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lbc/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbc/r$a;->a:Lbc/r$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LW8/c;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const p0, -0x1bed36cd

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    sget-object p1, Lbc/l;->H:LW8/c;

    .line 19
    .line 20
    :cond_0
    invoke-static {p2}, LRb/I;->a(Lz0/n;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const p3, 0x7f050014

    .line 25
    .line 26
    .line 27
    invoke-static {p2, p3}, LE1/M;->e(Lz0/n;I)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    sget-object v0, Lbc/r$a$a;->a:[I

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    aget v0, v0, v1

    .line 38
    .line 39
    const/high16 v1, 0x40a00000    # 5.0f

    .line 40
    .line 41
    const/high16 v2, 0x40800000    # 4.0f

    .line 42
    .line 43
    const/high16 v3, 0x40e00000    # 7.0f

    .line 44
    .line 45
    const/high16 v4, 0x40400000    # 3.0f

    .line 46
    .line 47
    const/high16 v5, 0x40c00000    # 6.0f

    .line 48
    .line 49
    const/high16 v6, 0x40000000    # 2.0f

    .line 50
    .line 51
    const/high16 v7, 0x41100000    # 9.0f

    .line 52
    .line 53
    const/high16 v8, 0x3f800000    # 1.0f

    .line 54
    .line 55
    packed-switch v0, :pswitch_data_0

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    new-instance p0, LW8/b;

    .line 62
    .line 63
    invoke-direct {p0, v6, v8, v6}, LW8/b;-><init>(FFF)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :pswitch_0
    if-eqz p3, :cond_1

    .line 69
    .line 70
    new-instance p0, LW8/b;

    .line 71
    .line 72
    invoke-direct {p0, v5, v8, v5}, LW8/b;-><init>(FFF)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    new-instance p0, LW8/b;

    .line 77
    .line 78
    invoke-direct {p0, v7, v8, v7}, LW8/b;-><init>(FFF)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_1
    new-instance p0, LW8/b;

    .line 83
    .line 84
    invoke-direct {p0, v3, v8, v3}, LW8/b;-><init>(FFF)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_2
    new-instance p0, LW8/b;

    .line 89
    .line 90
    invoke-direct {p0, v5, v8, v5}, LW8/b;-><init>(FFF)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_3
    new-instance p0, LW8/b;

    .line 95
    .line 96
    invoke-direct {p0, v6, v8, v6}, LW8/b;-><init>(FFF)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_4
    new-instance p0, LW8/b;

    .line 101
    .line 102
    invoke-direct {p0, v4, v8, v4}, LW8/b;-><init>(FFF)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :pswitch_5
    new-instance p0, LW8/b;

    .line 107
    .line 108
    invoke-direct {p0, v7, v8, v7}, LW8/b;-><init>(FFF)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :pswitch_6
    new-instance p0, LW8/b;

    .line 113
    .line 114
    invoke-direct {p0, v1, v8, v1}, LW8/b;-><init>(FFF)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :pswitch_7
    new-instance p0, LW8/b;

    .line 119
    .line 120
    invoke-direct {p0, v7, v8, v7}, LW8/b;-><init>(FFF)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :pswitch_8
    new-instance p0, LW8/b;

    .line 125
    .line 126
    invoke-direct {p0, v2, v8, v2}, LW8/b;-><init>(FFF)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :pswitch_9
    if-eqz p0, :cond_2

    .line 131
    .line 132
    new-instance p0, LW8/b;

    .line 133
    .line 134
    invoke-direct {p0, v2, v8, v2}, LW8/b;-><init>(FFF)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_2
    new-instance p0, LW8/b;

    .line 139
    .line 140
    invoke-direct {p0, v7, v6, v1}, LW8/b;-><init>(FFF)V

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :pswitch_a
    new-instance p0, LW8/b;

    .line 145
    .line 146
    invoke-direct {p0, v3, v8, v3}, LW8/b;-><init>(FFF)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :pswitch_b
    new-instance p0, LW8/b;

    .line 151
    .line 152
    invoke-direct {p0, v5, v8, v5}, LW8/b;-><init>(FFF)V

    .line 153
    .line 154
    .line 155
    goto :goto_0

    .line 156
    :pswitch_c
    new-instance p0, LW8/b;

    .line 157
    .line 158
    invoke-direct {p0, v4, v8, v6}, LW8/b;-><init>(FFF)V

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :pswitch_d
    new-instance p0, LW8/b;

    .line 163
    .line 164
    invoke-direct {p0, v4, v8, v4}, LW8/b;-><init>(FFF)V

    .line 165
    .line 166
    .line 167
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 168
    .line 169
    .line 170
    return-object p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
