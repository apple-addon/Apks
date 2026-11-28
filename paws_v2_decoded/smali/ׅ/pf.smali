.class public final synthetic Lׅ/pf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

.field public final synthetic X:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;ILcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pf;->B:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 5
    .line 6
    iput p2, p0, Lׅ/pf;->A:I

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/pf;->X:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    .line 1
    sget p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m0:I

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/pf;->B:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_3

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/pf;->X:Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->F:[F

    .line 14
    .line 15
    invoke-static {v1}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget v0, v0, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->J:I

    .line 20
    .line 21
    const v2, 0x7f0d0361

    .line 22
    .line 23
    .line 24
    iget v3, p0, Lׅ/pf;->A:I

    .line 25
    .line 26
    if-ne v3, v2, :cond_0

    .line 27
    .line 28
    iget p2, p2, Lׅ/s92;->x:I

    .line 29
    .line 30
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {p2, v2, v3, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    iput p2, v1, Lׅ/s92;->x:I

    .line 57
    .line 58
    iput v0, v1, Lׅ/s92;->y:I

    .line 59
    .line 60
    iget-object v0, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->J:Lׅ/bg;

    .line 61
    .line 62
    invoke-static {p2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    const v2, 0x7f0d036b

    .line 70
    .line 71
    .line 72
    if-ne v3, v2, :cond_1

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-eqz p2, :cond_3

    .line 79
    .line 80
    iput v1, p2, Lׅ/s92;->K:I

    .line 81
    .line 82
    iput v0, p2, Lׅ/s92;->H:I

    .line 83
    .line 84
    iget-object v0, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->L:Lׅ/bg;

    .line 85
    .line 86
    invoke-static {v1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_1
    const v2, 0x7f0d034f

    .line 94
    .line 95
    .line 96
    if-ne v3, v2, :cond_2

    .line 97
    .line 98
    iget p2, p2, Lׅ/s92;->Р:I

    .line 99
    .line 100
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-static {p2, v2, v3, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    if-eqz v1, :cond_3

    .line 125
    .line 126
    iput p2, v1, Lׅ/s92;->Р:I

    .line 127
    .line 128
    iput v0, v1, Lׅ/s92;->P:I

    .line 129
    .line 130
    iget-object v0, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->M:Lׅ/bg;

    .line 131
    .line 132
    invoke-static {p2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_2
    const p2, 0x7f0d0507

    .line 140
    .line 141
    .line 142
    if-ne v3, p2, :cond_3

    .line 143
    .line 144
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    if-eqz p2, :cond_3

    .line 149
    .line 150
    iput v1, p2, Lׅ/s92;->d:I

    .line 151
    .line 152
    iput v0, p2, Lׅ/s92;->e:I

    .line 153
    .line 154
    iget-object v0, p1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->N:Lׅ/bg;

    .line 155
    .line 156
    invoke-static {v1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 160
    .line 161
    .line 162
    :cond_3
    return-void
.end method
