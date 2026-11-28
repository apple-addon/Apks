.class public Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->r(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->s(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method public static synthetic o(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->q(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->p(LL6/c;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p(LL6/c;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const v0, 0x7f0a0949

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x4

    .line 21
    :goto_0
    const v1, 0x7f0a0452

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1, p3}, LL6/c;->B(II)LL6/c;

    .line 25
    .line 26
    .line 27
    const p3, 0x7f0a044b

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p3, v0}, LL6/c;->B(II)LL6/c;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v0, 0x8

    .line 41
    .line 42
    :goto_1
    const v1, 0x7f0a0453

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, LL6/c;->B(II)LL6/c;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/ImageView;

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    const v2, 0x7f060030

    .line 63
    .line 64
    .line 65
    const v3, 0x7f060414

    .line 66
    .line 67
    .line 68
    const/4 v4, 0x3

    .line 69
    if-ne v1, v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_2
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 104
    .line 105
    .line 106
    :goto_2
    new-instance v0, Lcom/auraudio/music/Activity/q3;

    .line 107
    .line 108
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/q3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p3, v0}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    check-cast p3, Landroid/widget/ImageView;

    .line 119
    .line 120
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-ne v0, v4, :cond_3

    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 155
    .line 156
    .line 157
    :goto_3
    iget-object p3, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 158
    .line 159
    new-instance v0, Lcom/auraudio/music/Activity/r3;

    .line 160
    .line 161
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/r3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    iget-object p3, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 168
    .line 169
    new-instance v0, Lcom/auraudio/music/Activity/s3;

    .line 170
    .line 171
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/s3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 175
    .line 176
    .line 177
    const p3, 0x7f0a035f

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    check-cast p1, Landroid/widget/FrameLayout;

    .line 185
    .line 186
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 187
    .line 188
    .line 189
    iget-object p3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 190
    .line 191
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->D3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 192
    .line 193
    .line 194
    return-void
.end method

.method public final synthetic q(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->E3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lt5/a0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lt5/a0;->getActions(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2, v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->J3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic r(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->F3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 20
    .line 21
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->F3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p2, v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 30
    .line 31
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->G3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 35
    .line 36
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->F3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-virtual {p2, v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 45
    .line 46
    .line 47
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 48
    .line 49
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->H3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Landroidx/recyclerview/widget/RecyclerView;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 58
    .line 59
    .line 60
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 61
    .line 62
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->I3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception p1

    .line 67
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method public final synthetic s(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string v0, "_none_"

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->E3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lt5/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->showPluginEditFormDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1
.end method
