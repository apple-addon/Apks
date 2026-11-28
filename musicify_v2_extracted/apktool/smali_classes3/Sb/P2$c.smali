.class public final LSb/P2$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/P2;->a(Ljava/util/List;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/P2$c;->a:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v4, p3

    .line 10
    check-cast v4, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    and-int/lit8 p4, p3, 0x6

    .line 19
    .line 20
    if-nez p4, :cond_1

    .line 21
    .line 22
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    :goto_0
    or-int/2addr p1, p3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move p1, p3

    .line 34
    :goto_1
    and-int/lit8 p3, p3, 0x30

    .line 35
    .line 36
    if-nez p3, :cond_3

    .line 37
    .line 38
    invoke-interface {v4, p2}, Lz0/n;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    const/16 p3, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 p3, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr p1, p3

    .line 50
    :cond_3
    and-int/lit16 p3, p1, 0x93

    .line 51
    .line 52
    const/16 p4, 0x92

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    if-eq p3, p4, :cond_4

    .line 56
    .line 57
    move p3, v0

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const/4 p3, 0x0

    .line 60
    :goto_3
    and-int/2addr p1, v0

    .line 61
    invoke-interface {v4, p1, p3}, Lz0/n;->s(IZ)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_8

    .line 66
    .line 67
    iget-object p0, p0, LSb/P2$c;->a:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Lcom/apple/android/music/ui/modal/e1;

    .line 74
    .line 75
    const p1, 0x92895ae

    .line 76
    .line 77
    .line 78
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 79
    .line 80
    .line 81
    move p1, v0

    .line 82
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/e1;->e:Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    const p2, 0x73e88ffb    # 3.6850987E31f

    .line 85
    .line 86
    .line 87
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    if-eqz v0, :cond_7

    .line 91
    .line 92
    const p2, -0x58500597

    .line 93
    .line 94
    .line 95
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 96
    .line 97
    .line 98
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 99
    .line 100
    invoke-interface {v4, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    check-cast p2, Landroid/content/res/Configuration;

    .line 105
    .line 106
    iget p2, p2, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 107
    .line 108
    int-to-float p2, p2

    .line 109
    sget p3, LSb/Q2;->a:F

    .line 110
    .line 111
    sub-float/2addr p2, p3

    .line 112
    const/high16 p4, 0x40900000    # 4.5f

    .line 113
    .line 114
    float-to-double v1, p4

    .line 115
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 116
    .line 117
    .line 118
    move-result-wide v1

    .line 119
    double-to-float v1, v1

    .line 120
    float-to-int v1, v1

    .line 121
    sub-int/2addr v1, p1

    .line 122
    int-to-float p1, v1

    .line 123
    mul-float/2addr p3, p1

    .line 124
    sub-float/2addr p2, p3

    .line 125
    div-float v1, p2, p4

    .line 126
    .line 127
    invoke-interface {v4}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    const p1, 0x73e8acad

    .line 131
    .line 132
    .line 133
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    if-nez p1, :cond_5

    .line 145
    .line 146
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 147
    .line 148
    if-ne p2, p1, :cond_6

    .line 149
    .line 150
    :cond_5
    new-instance p2, LSb/P2$a;

    .line 151
    .line 152
    invoke-direct {p2, p0}, LSb/P2$a;-><init>(Lcom/apple/android/music/ui/modal/e1;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v4, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_6
    move-object v3, p2

    .line 159
    check-cast v3, Loi/a;

    .line 160
    .line 161
    invoke-interface {v4}, Lz0/n;->J()V

    .line 162
    .line 163
    .line 164
    iget-object v2, p0, Lcom/apple/android/music/ui/modal/e1;->b:Ljava/lang/String;

    .line 165
    .line 166
    const/4 v5, 0x0

    .line 167
    invoke-static/range {v0 .. v5}, LSb/M2;->a(Landroid/graphics/drawable/Drawable;FLjava/lang/String;Loi/a;Lz0/n;I)V

    .line 168
    .line 169
    .line 170
    :cond_7
    invoke-interface {v4}, Lz0/n;->J()V

    .line 171
    .line 172
    .line 173
    invoke-interface {v4}, Lz0/n;->J()V

    .line 174
    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_8
    invoke-interface {v4}, Lz0/n;->I()V

    .line 178
    .line 179
    .line 180
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0
.end method
