.class public Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->o(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    return-void
.end method

.method private synthetic o(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 30
    .line 31
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->G3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 48
    .line 49
    invoke-static {p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->K3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Landroidx/recyclerview/widget/RecyclerView;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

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


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->n(LL6/c;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V
    .locals 2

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
    const/4 v0, 0x4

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
    const v0, 0x7f0a0453

    .line 34
    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, LL6/c;->B(II)LL6/c;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    check-cast p3, Landroid/widget/ImageView;

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/4 v1, 0x3

    .line 56
    if-ne v0, v1, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f060414

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const v1, 0x7f060030

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 89
    .line 90
    .line 91
    :goto_1
    iget-object p3, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 92
    .line 93
    new-instance v0, Lcom/auraudio/music/Activity/t3;

    .line 94
    .line 95
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/t3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    .line 100
    .line 101
    const p3, 0x7f0a035f

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p3}, LL6/c;->e(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Landroid/widget/FrameLayout;

    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 111
    .line 112
    .line 113
    iget-object p3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;->i:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 114
    .line 115
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->D3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method
