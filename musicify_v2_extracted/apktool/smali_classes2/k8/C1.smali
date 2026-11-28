.class public final synthetic Lk8/C1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:F

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Loi/l;

.field public final synthetic e:Lj8/C;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Lj8/C;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;FLandroid/content/Context;Loi/l;Lj8/C;Loi/l;Lj8/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/C1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lk8/C1;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lk8/C1;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/C1;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/C1;->e:Lj8/C;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/C1;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/C1;->g:Lj8/C;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    const-string v0, "view"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 9
    .line 10
    invoke-static {p1}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lq8/O0;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const v1, 0x7f14077c

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lq8/O0;->x0(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, Lk8/C1;->a:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lq8/O0;->w0(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lq8/O0;->t0(Z)V

    .line 35
    .line 36
    .line 37
    :cond_2
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget v2, p0, Lk8/C1;->b:F

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Lq8/O0;->u0(F)V

    .line 42
    .line 43
    .line 44
    :cond_3
    if-eqz v0, :cond_4

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const v3, 0x7f0705e8

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v0, v2}, Lq8/O0;->v0(F)V

    .line 58
    .line 59
    .line 60
    :cond_4
    if-eqz v0, :cond_5

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lq8/O0;->y0(Z)V

    .line 63
    .line 64
    .line 65
    :cond_5
    if-eqz v0, :cond_6

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const v3, 0x7f07013a

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {v0, v2}, Lq8/O0;->o0(F)V

    .line 79
    .line 80
    .line 81
    :cond_6
    if-eqz v0, :cond_7

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const v3, 0x7f0705ed

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-virtual {v0, v2}, Lq8/O0;->s0(F)V

    .line 95
    .line 96
    .line 97
    :cond_7
    if-eqz v0, :cond_8

    .line 98
    .line 99
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const v3, 0x7f0705ec

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    invoke-virtual {v0, v2}, Lq8/O0;->p0(F)V

    .line 111
    .line 112
    .line 113
    :cond_8
    iget-object v2, p0, Lk8/C1;->c:Landroid/content/Context;

    .line 114
    .line 115
    if-eqz v0, :cond_9

    .line 116
    .line 117
    const v3, 0x7f0603f2

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, v3}, Landroid/content/Context;->getColor(I)I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v0, v3}, Lq8/O0;->r0(Ljava/lang/Integer;)V

    .line 129
    .line 130
    .line 131
    :cond_9
    if-eqz v0, :cond_a

    .line 132
    .line 133
    const v3, 0x7f08041d

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v0, v2}, Lq8/O0;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 141
    .line 142
    .line 143
    :cond_a
    iget-object v2, p0, Lk8/C1;->d:Loi/l;

    .line 144
    .line 145
    iget-object v3, p0, Lk8/C1;->f:Loi/l;

    .line 146
    .line 147
    iget-object v4, p0, Lk8/C1;->g:Lj8/C;

    .line 148
    .line 149
    if-eqz v0, :cond_b

    .line 150
    .line 151
    iget-object v0, v0, Lq8/O0;->Y:Landroid/widget/ImageView;

    .line 152
    .line 153
    if-eqz v0, :cond_b

    .line 154
    .line 155
    new-instance v5, Lk8/D1;

    .line 156
    .line 157
    iget-object p0, p0, Lk8/C1;->e:Lj8/C;

    .line 158
    .line 159
    invoke-direct {v5, v2, p0, v3, v4}, Lk8/D1;-><init>(Loi/l;Lj8/C;Loi/l;Lj8/C;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 163
    .line 164
    .line 165
    :cond_b
    const p0, 0x7f0a028f

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    check-cast p0, Landroidx/compose/ui/platform/ComposeView;

    .line 173
    .line 174
    new-instance p1, Lk8/F1;

    .line 175
    .line 176
    invoke-direct {p1, v2, v4, v3}, Lk8/F1;-><init>(Loi/l;Lj8/C;Loi/l;)V

    .line 177
    .line 178
    .line 179
    new-instance v0, LH0/h;

    .line 180
    .line 181
    const v2, -0x3e910c32

    .line 182
    .line 183
    .line 184
    invoke-direct {v0, v2, p1, v1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 188
    .line 189
    .line 190
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 191
    .line 192
    return-object p0
.end method
