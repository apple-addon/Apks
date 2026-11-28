.class public Lcom/auraudio/music/ui/fragment/T1;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/RelativeLayout;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/ImageView;

.field public h:Landroid/app/Activity;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->h:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0312

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->a:Landroid/view/View;

    .line 10
    .line 11
    const p2, 0x7f0a0576

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/widget/ImageView;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->f:Landroid/widget/ImageView;

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->a:Landroid/view/View;

    .line 23
    .line 24
    const p2, 0x7f0a08a8

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/widget/ImageView;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->g:Landroid/widget/ImageView;

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const/4 p2, 0x3

    .line 44
    const p3, 0x7f080563

    .line 45
    .line 46
    .line 47
    if-ne p1, p2, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const/4 p2, 0x2

    .line 59
    if-ne p1, p2, :cond_1

    .line 60
    .line 61
    const p3, 0x7f080564

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    const/4 p2, 0x4

    .line 74
    if-ne p1, p2, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const p3, 0x7f080562

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {p1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p1, p2}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, LI2/g;->L0()LI2/k;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    sget-object p2, LI2/p;->b:LI2/p;

    .line 101
    .line 102
    invoke-virtual {p1, p2}, LI2/j;->y0(LI2/p;)LI2/j;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sget-object p3, LO2/c;->d:LO2/c;

    .line 107
    .line 108
    invoke-virtual {p1, p3}, LI2/j;->k0(LO2/c;)LI2/j;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/T1;->g:Landroid/widget/ImageView;

    .line 113
    .line 114
    invoke-virtual {p1, p3}, LI2/h;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 115
    .line 116
    .line 117
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->h:Landroid/app/Activity;

    .line 121
    .line 122
    invoke-static {p1}, Lcom/hiby/music/sdk/util/DspUtil;->getAPPLanguage(Landroid/content/Context;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    const-string p3, "zh"

    .line 127
    .line 128
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_3

    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {p1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    const-string p3, "https://otaserver.hiby.com/upload/file/20210119/4c340b01295e4b1ea38a46d7f31f9e11.gif"

    .line 143
    .line 144
    invoke-virtual {p1, p3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1}, LI2/g;->L0()LI2/k;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1, p2}, LI2/j;->y0(LI2/p;)LI2/j;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    sget-object p2, LO2/c;->e:LO2/c;

    .line 157
    .line 158
    invoke-virtual {p1, p2}, LI2/j;->k0(LO2/c;)LI2/j;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/T1;->f:Landroid/widget/ImageView;

    .line 163
    .line 164
    invoke-virtual {p1, p2}, LI2/h;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    const-string p3, "https://otaserver.hiby.com/upload/file/20210119/969ffd1c8864440c8dd18fd6d7af0666.gif"

    .line 177
    .line 178
    invoke-virtual {p1, p3}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, LI2/g;->L0()LI2/k;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p1, p2}, LI2/j;->y0(LI2/p;)LI2/j;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    sget-object p2, LO2/c;->e:LO2/c;

    .line 191
    .line 192
    invoke-virtual {p1, p2}, LI2/j;->k0(LO2/c;)LI2/j;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/T1;->f:Landroid/widget/ImageView;

    .line 197
    .line 198
    invoke-virtual {p1, p2}, LI2/h;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 199
    .line 200
    .line 201
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/T1;->a:Landroid/view/View;

    .line 202
    .line 203
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/T1;->h:Landroid/app/Activity;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
