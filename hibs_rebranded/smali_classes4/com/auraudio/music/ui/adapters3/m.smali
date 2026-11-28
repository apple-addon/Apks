.class public Lcom/auraudio/music/ui/adapters3/m;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters3/m$e;,
        Lcom/auraudio/music/ui/adapters3/m$d;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/String; = "MenuListAdapter"


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LE4/g;",
            ">;"
        }
    .end annotation
.end field

.field public b:Landroid/content/Context;

.field public c:Ljava/lang/String;

.field public d:J

.field public e:J

.field public f:Lcom/auraudio/music/ui/adapters3/m$d;


# direct methods
.method public constructor <init>(Landroid/widget/ListView;Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/auraudio/music/ui/adapters3/m;->d:J

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/auraudio/music/ui/adapters3/m;->e:J

    .line 16
    .line 17
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/m;->b:Landroid/content/Context;

    .line 18
    .line 19
    new-instance p2, Lcom/auraudio/music/ui/adapters3/m$a;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/adapters3/m$a;-><init>(Lcom/auraudio/music/ui/adapters3/m;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/adapters3/m;Lcom/auraudio/music/ui/adapters3/m$e;IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/m;->k(Lcom/auraudio/music/ui/adapters3/m$e;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters3/m;ILjava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/m;->h(ILjava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lcom/auraudio/music/ui/adapters3/m$e;LE4/g;)V
    .locals 7

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p2}, LE4/g;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, LE4/g;->a()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getLinkType(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p2}, LE4/g;->e()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p2}, LE4/g;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p2}, LE4/g;->f()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-virtual {p2}, LE4/g;->c()Ljava/util/HashMap;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iget-object v4, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 35
    .line 36
    invoke-virtual {v4, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iget-object v5, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 44
    .line 45
    const v6, 0x7f0804dc

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v5, v6}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    iget-object v5, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 56
    .line 57
    const/4 v6, 0x1

    .line 58
    invoke-virtual {v4, v5, v6}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 59
    .line 60
    .line 61
    iget-object v4, p1, Lcom/auraudio/music/ui/adapters3/m$e;->d:Landroid/widget/LinearLayout;

    .line 62
    .line 63
    invoke-virtual {v4, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 64
    .line 65
    .line 66
    if-eqz v3, :cond_0

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-object v4, p1, Lcom/auraudio/music/ui/adapters3/m$e;->a:Landroid/widget/TextView;

    .line 73
    .line 74
    const v5, 0x7f0603e2

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    iget-object v4, p1, Lcom/auraudio/music/ui/adapters3/m$e;->a:Landroid/widget/TextView;

    .line 86
    .line 87
    const v5, 0x7f0603e3

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 91
    .line 92
    .line 93
    :goto_0
    const/16 v3, 0x8

    .line 94
    .line 95
    const/4 v4, 0x0

    .line 96
    packed-switch v0, :pswitch_data_0

    .line 97
    .line 98
    .line 99
    goto/16 :goto_2

    .line 100
    .line 101
    :pswitch_0
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->d:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 107
    .line 108
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 112
    .line 113
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 117
    .line 118
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_2

    .line 122
    .line 123
    :pswitch_1
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-nez p2, :cond_1

    .line 128
    .line 129
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 130
    .line 131
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    :cond_1
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->d:Landroid/widget/LinearLayout;

    .line 135
    .line 136
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 140
    .line 141
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 142
    .line 143
    .line 144
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 145
    .line 146
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 147
    .line 148
    .line 149
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 150
    .line 151
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :pswitch_2
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 156
    .line 157
    const-string v5, "1"

    .line 158
    .line 159
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 164
    .line 165
    .line 166
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-nez v0, :cond_3

    .line 171
    .line 172
    const-string v0, "state_change_show"

    .line 173
    .line 174
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_3

    .line 179
    .line 180
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->d:Landroid/widget/LinearLayout;

    .line 181
    .line 182
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 183
    .line 184
    .line 185
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 186
    .line 187
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 191
    .line 192
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_2

    .line 197
    .line 198
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 199
    .line 200
    const-string v1, "value1"

    .line 201
    .line 202
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    check-cast p2, Ljava/lang/CharSequence;

    .line 207
    .line 208
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_2
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 213
    .line 214
    const-string v1, "value0"

    .line 215
    .line 216
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    check-cast p2, Ljava/lang/CharSequence;

    .line 221
    .line 222
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    :goto_1
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 226
    .line 227
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 228
    .line 229
    .line 230
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 231
    .line 232
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_3
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->d:Landroid/widget/LinearLayout;

    .line 237
    .line 238
    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 239
    .line 240
    .line 241
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 242
    .line 243
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 244
    .line 245
    .line 246
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 247
    .line 248
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 249
    .line 250
    .line 251
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 252
    .line 253
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    :goto_2
    return-void

    .line 257
    :pswitch_data_0
    .packed-switch 0x65
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const-string v0, "#&#"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    aget-object v1, p1, v0

    .line 9
    .line 10
    const-string v2, "state_change_show"

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    array-length p1, p1

    .line 19
    const/4 v1, 0x1

    .line 20
    if-le p1, v1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    :cond_0
    return v0
.end method

.method public final e(Lcom/auraudio/music/ui/adapters3/m$e;Ljava/util/HashMap;ZLjava/lang/String;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/ui/adapters3/m$e;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;Z",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "value0"

    .line 5
    .line 6
    invoke-virtual {p2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/String;

    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2, p4, p5}, Lcom/auraudio/music/ui/adapters3/m;->g(Lcom/auraudio/music/ui/adapters3/m$e;Ljava/util/HashMap;Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters3/m$e;->b:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p5, p4, p2}, Lcom/auraudio/music/ui/adapters3/m;->h(ILjava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LE4/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(Lcom/auraudio/music/ui/adapters3/m$e;Ljava/util/HashMap;Ljava/lang/String;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/ui/adapters3/m$e;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 1
    new-instance v7, LP6/A;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->b:Landroid/content/Context;

    .line 4
    .line 5
    const v1, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x60

    .line 9
    .line 10
    invoke-direct {v7, v0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->b:Landroid/content/Context;

    .line 14
    .line 15
    const v1, 0x7f0d0206

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f0a0947

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroid/widget/TextView;

    .line 31
    .line 32
    const-string v2, "value1"

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    move-object v3, v2

    .line 39
    check-cast v3, Ljava/lang/String;

    .line 40
    .line 41
    const-string v2, "value0"

    .line 42
    .line 43
    invoke-virtual {p2, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    move-object v8, v2

    .line 48
    check-cast v8, Ljava/lang/String;

    .line 49
    .line 50
    const-string v2, "message"

    .line 51
    .line 52
    invoke-virtual {p2, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    check-cast p2, Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v7, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    iget-object p2, v7, LP6/A;->f:Landroid/widget/TextView;

    .line 65
    .line 66
    const/4 v0, 0x4

    .line 67
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    iget-object p2, v7, LP6/A;->c:Landroid/widget/TextView;

    .line 71
    .line 72
    const v0, 0x7f13025e

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 76
    .line 77
    .line 78
    iget-object p2, v7, LP6/A;->d:Landroid/widget/TextView;

    .line 79
    .line 80
    const v0, 0x7f1300ec

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 84
    .line 85
    .line 86
    iget-object p2, v7, LP6/A;->c:Landroid/widget/TextView;

    .line 87
    .line 88
    new-instance v9, Lcom/auraudio/music/ui/adapters3/m$b;

    .line 89
    .line 90
    move-object v0, v9

    .line 91
    move-object v1, p0

    .line 92
    move-object v2, p1

    .line 93
    move v4, p4

    .line 94
    move-object v5, p3

    .line 95
    move-object v6, v7

    .line 96
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/ui/adapters3/m$b;-><init>(Lcom/auraudio/music/ui/adapters3/m;Lcom/auraudio/music/ui/adapters3/m$e;Ljava/lang/String;ILjava/lang/String;LP6/A;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    iget-object p2, v7, LP6/A;->d:Landroid/widget/TextView;

    .line 103
    .line 104
    new-instance v9, Lcom/auraudio/music/ui/adapters3/m$c;

    .line 105
    .line 106
    move-object v0, v9

    .line 107
    move-object v3, v8

    .line 108
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/ui/adapters3/m$c;-><init>(Lcom/auraudio/music/ui/adapters3/m;Lcom/auraudio/music/ui/adapters3/m$e;Ljava/lang/String;ILjava/lang/String;LP6/A;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7}, LP6/A;->show()V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE4/g;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const p3, 0x7f0d0185

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {p2, p3, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    new-instance p3, Lcom/auraudio/music/ui/adapters3/m$e;

    .line 24
    .line 25
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/ui/adapters3/m$e;-><init>(Lcom/auraudio/music/ui/adapters3/m;Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p3, p1}, Lcom/auraudio/music/ui/adapters3/m$e;->b(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p3, v0}, Lcom/auraudio/music/ui/adapters3/m;->a(Lcom/auraudio/music/ui/adapters3/m$e;LE4/g;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    check-cast p3, Lcom/auraudio/music/ui/adapters3/m$e;

    .line 43
    .line 44
    invoke-virtual {p3, p1}, Lcom/auraudio/music/ui/adapters3/m$e;->b(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p3, v0}, Lcom/auraudio/music/ui/adapters3/m;->a(Lcom/auraudio/music/ui/adapters3/m$e;LE4/g;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-object p2
.end method

.method public final h(ILjava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->f:Lcom/auraudio/music/ui/adapters3/m$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/m$d;->a(ILjava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final i(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->f:Lcom/auraudio/music/ui/adapters3/m$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/m$d;->c(ILjava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->f:Lcom/auraudio/music/ui/adapters3/m$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/m$d;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final k(Lcom/auraudio/music/ui/adapters3/m$e;IZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE4/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LE4/g;->f()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0}, LE4/g;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getLinkType(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    invoke-virtual {v0}, LE4/g;->b()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0}, LE4/g;->c()Ljava/util/HashMap;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    packed-switch v2, :pswitch_data_0

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :pswitch_0
    invoke-virtual {v0}, LE4/g;->d()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p2, p1, v8}, Lcom/auraudio/music/ui/adapters3/m;->j(ILjava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :pswitch_1
    invoke-virtual {v0}, LE4/g;->d()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p2, p1, v8}, Lcom/auraudio/music/ui/adapters3/m;->i(ILjava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :pswitch_2
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/adapters3/m;->d(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    iget-object p3, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 70
    .line 71
    invoke-virtual {p3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    xor-int/lit8 v7, p3, 0x1

    .line 76
    .line 77
    move-object v4, p0

    .line 78
    move-object v5, p1

    .line 79
    move v9, p2

    .line 80
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/ui/adapters3/m;->e(Lcom/auraudio/music/ui/adapters3/m$e;Ljava/util/HashMap;ZLjava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_1
    if-eqz p3, :cond_2

    .line 85
    .line 86
    iget-object p3, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 87
    .line 88
    invoke-virtual {p3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-virtual {p3, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    iget-object p3, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 97
    .line 98
    invoke-virtual {p3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    xor-int/2addr v1, v3

    .line 103
    invoke-virtual {p3, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 104
    .line 105
    .line 106
    :goto_0
    iget-object p3, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 107
    .line 108
    invoke-virtual {p3}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 109
    .line 110
    .line 111
    move-result p3

    .line 112
    if-eqz p3, :cond_3

    .line 113
    .line 114
    const-string p3, "1"

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    const-string p3, "0"

    .line 118
    .line 119
    :goto_1
    invoke-virtual {v0, p3}, LE4/g;->k(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/m$e;->c:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 123
    .line 124
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    invoke-virtual {p0, p2, v8, p1}, Lcom/auraudio/music/ui/adapters3/m;->h(ILjava/lang/String;Z)V

    .line 129
    .line 130
    .line 131
    :goto_2
    return-void

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x65
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public l(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LE4/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public n(Lcom/auraudio/music/ui/adapters3/m$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m;->f:Lcom/auraudio/music/ui/adapters3/m$d;

    .line 2
    .line 3
    return-void
.end method

.method public o(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LE4/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/m;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/ui/adapters3/m$e;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/m$e;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/ui/adapters3/m;->k(Lcom/auraudio/music/ui/adapters3/m$e;IZ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
