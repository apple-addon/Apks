.class public Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;,
        Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;,
        Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/String; = "dataType"

.field public static final h:I = 0x5733

.field public static final i:Ljava/lang/String; = "selectedSoundEffectConfig"

.field public static final j:Ljava/lang/String; = "SELECTED_SOUND_EFFECT"

.field public static k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d; = null

.field public static final l:I = 0x0

.field public static final m:I = 0x1

.field public static final n:I = 0x2

.field public static final o:I = -0x1


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lt5/a0;

.field public d:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public e:I

.field public f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->T3(Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->Z3(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->W3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->L3(Landroid/widget/FrameLayout;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lt5/a0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/SoundEffectConfig;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->M3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->g4(Ljava/util/List;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method private R3()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const-string v1, "dataType"

    .line 9
    .line 10
    const/4 v2, -0x1

    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e:I

    .line 16
    .line 17
    const-string v1, "SELECTED_SOUND_EFFECT"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 30
    .line 31
    const v1, 0x7f1303fe

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x0

    .line 39
    const-string v3, "_none_"

    .line 40
    .line 41
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method private S3()Z
    .locals 2

    .line 1
    const-string v0, "miku"

    .line 2
    .line 3
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method private synthetic V3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic W3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a08db

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "\u25bd"

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const-string v0, "\u25b3"

    .line 37
    .line 38
    :goto_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private synthetic X3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a08dc

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "\u25bd"

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const-string v0, "\u25b3"

    .line 37
    .line 38
    :goto_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static synthetic b4(Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/soundeffect/SoundEffectConfig;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;->a(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static h4(Landroid/app/Activity;ILcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Lcom/auraudio/music/soundeffect/SoundEffectConfig;I)V
    .locals 1

    .line 1
    sput-object p2, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    .line 2
    .line 3
    new-instance p2, Landroid/content/Intent;

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 6
    .line 7
    invoke-direct {p2, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "dataType"

    .line 11
    .line 12
    invoke-virtual {p2, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    const-string p1, "SELECTED_SOUND_EFFECT"

    .line 16
    .line 17
    invoke-virtual {p2, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2, p4}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->Y3(Ljava/util/List;)V

    return-void
.end method

.method private v2()V
    .locals 6

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/auraudio/music/Activity/h3;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/h3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->R3()V

    .line 17
    .line 18
    .line 19
    iget v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e:I

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "unknown data type"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const v0, 0x7f0a072b

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    const v0, 0x7f0a0730

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    .line 59
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-direct {v0, p0, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 69
    .line 70
    .line 71
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->S3()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    const v0, 0x7f0d01e1

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    const v0, 0x7f0d01e0

    .line 82
    .line 83
    .line 84
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 85
    .line 86
    new-instance v4, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;

    .line 87
    .line 88
    new-instance v5, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-direct {v4, p0, p0, v0, v5}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 97
    .line 98
    .line 99
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 100
    .line 101
    invoke-direct {v3, p0, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 105
    .line 106
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 110
    .line 111
    new-instance v2, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;

    .line 112
    .line 113
    new-instance v3, Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-direct {v2, p0, p0, v0, v3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$b;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 122
    .line 123
    .line 124
    const v0, 0x7f0a04df

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v1, Lcom/auraudio/music/Activity/i3;

    .line 132
    .line 133
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/i3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 137
    .line 138
    .line 139
    const v0, 0x7f0a04f3

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v2, Lcom/auraudio/music/Activity/j3;

    .line 147
    .line 148
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/j3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const/16 v1, 0x8

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c4()V

    .line 169
    .line 170
    .line 171
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 172
    .line 173
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V

    .line 174
    .line 175
    .line 176
    iput-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 177
    .line 178
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->X3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->V3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a4()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->U3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;)V

    return-void
.end method

.method public static synthetic z3(Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/soundeffect/SoundEffectConfig;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b4(Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/soundeffect/SoundEffectConfig;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final L3(Landroid/widget/FrameLayout;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 13

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e:I

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/ui/widgets/BezierCurveChart;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance v4, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    new-instance v5, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    const v6, 0x7f130271

    .line 31
    .line 32
    .line 33
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 38
    .line 39
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    const v6, 0x7f130272

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 50
    .line 51
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    const v6, 0x7f130274

    .line 55
    .line 56
    .line 57
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 62
    .line 63
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const v6, 0x7f130275

    .line 67
    .line 68
    .line 69
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 74
    .line 75
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    const v6, 0x7f130276

    .line 79
    .line 80
    .line 81
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 86
    .line 87
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    const v6, 0x7f130277

    .line 91
    .line 92
    .line 93
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 98
    .line 99
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    const v6, 0x7f130279

    .line 103
    .line 104
    .line 105
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 110
    .line 111
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    const v6, 0x7f13027b

    .line 115
    .line 116
    .line 117
    invoke-static {p0, v6}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    sget-object v7, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 122
    .line 123
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-interface {v5, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    check-cast p2, [F

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_0
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->O3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[F

    .line 138
    .line 139
    .line 140
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    goto :goto_0

    .line 142
    :catch_0
    move-exception p2

    .line 143
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    move-object p2, v2

    .line 147
    :goto_0
    if-eqz p2, :cond_2

    .line 148
    .line 149
    array-length v5, p2

    .line 150
    :goto_1
    if-ge v3, v5, :cond_2

    .line 151
    .line 152
    if-lez v3, :cond_1

    .line 153
    .line 154
    new-instance v6, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;

    .line 155
    .line 156
    add-int/lit8 v7, v3, -0x1

    .line 157
    .line 158
    int-to-float v7, v7

    .line 159
    aget v8, p2, v3

    .line 160
    .line 161
    const/high16 v9, 0x40000000    # 2.0f

    .line 162
    .line 163
    mul-float v8, v8, v9

    .line 164
    .line 165
    const/high16 v9, 0x41c00000    # 24.0f

    .line 166
    .line 167
    add-float/2addr v8, v9

    .line 168
    const v9, 0x3dcccccd    # 0.1f

    .line 169
    .line 170
    .line 171
    sub-float/2addr v8, v9

    .line 172
    invoke-direct {v6, v7, v8}, Lcom/auraudio/music/ui/widgets/BezierCurveChart$a;-><init>(FF)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_2
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    if-nez p2, :cond_8

    .line 186
    .line 187
    invoke-virtual {v0, v4, v2, v1}, Lcom/auraudio/music/ui/widgets/BezierCurveChart;->j(Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 191
    .line 192
    .line 193
    goto/16 :goto_5

    .line 194
    .line 195
    :cond_3
    const/4 v4, 0x1

    .line 196
    if-ne v0, v4, :cond_4

    .line 197
    .line 198
    return-void

    .line 199
    :cond_4
    const/4 v5, 0x2

    .line 200
    if-ne v0, v5, :cond_8

    .line 201
    .line 202
    new-instance v0, Lcom/auraudio/music/peq/view/LineView;

    .line 203
    .line 204
    invoke-direct {v0, p0}, Lcom/auraudio/music/peq/view/LineView;-><init>(Landroid/content/Context;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eqz v5, :cond_5

    .line 212
    .line 213
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    invoke-static {v5}, LO5/g;->h(Landroid/content/Context;)Z

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-eqz v5, :cond_5

    .line 222
    .line 223
    new-instance v1, Ljava/lang/Thread;

    .line 224
    .line 225
    new-instance v2, Lcom/auraudio/music/Activity/l3;

    .line 226
    .line 227
    invoke-direct {v2, p0, p2, p1, v0}, Lcom/auraudio/music/Activity/l3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;)V

    .line 228
    .line 229
    .line 230
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_5
    :try_start_1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->Q3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 241
    goto :goto_2

    .line 242
    :catch_1
    move-exception p2

    .line 243
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 244
    .line 245
    .line 246
    :goto_2
    if-eqz v2, :cond_8

    .line 247
    .line 248
    invoke-virtual {v0, v1, v1}, Lcom/auraudio/music/peq/view/LineView;->d(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/achart/GraphicalView;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 253
    .line 254
    const/4 v5, -0x1

    .line 255
    invoke-direct {v1, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p1, p2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 259
    .line 260
    .line 261
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    move-object v8, p1

    .line 266
    check-cast v8, Ljava/util/List;

    .line 267
    .line 268
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    move-object v9, p1

    .line 273
    check-cast v9, Ljava/util/List;

    .line 274
    .line 275
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    new-array v7, p1, [Ljava/lang/String;

    .line 280
    .line 281
    const/4 v10, 0x1

    .line 282
    const-wide/16 v11, 0x0

    .line 283
    .line 284
    move-object v6, v0

    .line 285
    invoke-virtual/range {v6 .. v12}, Lcom/auraudio/music/peq/view/LineView;->m([Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZD)V

    .line 286
    .line 287
    .line 288
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    const/4 p2, 0x3

    .line 297
    if-ne p1, p2, :cond_6

    .line 298
    .line 299
    const/4 p1, -0x1

    .line 300
    const/4 p2, 0x0

    .line 301
    goto :goto_3

    .line 302
    :cond_6
    const/high16 p1, -0x1000000

    .line 303
    .line 304
    const/4 p2, -0x1

    .line 305
    :goto_3
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->S3()Z

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    if-eqz v1, :cond_7

    .line 310
    .line 311
    const/4 v11, 0x0

    .line 312
    const/4 v12, -0x1

    .line 313
    goto :goto_4

    .line 314
    :cond_7
    move v12, p1

    .line 315
    move v11, p2

    .line 316
    :goto_4
    const/4 v9, 0x0

    .line 317
    const/4 v10, 0x0

    .line 318
    const/4 v7, 0x0

    .line 319
    const/4 v8, 0x1

    .line 320
    move-object v6, v0

    .line 321
    invoke-virtual/range {v6 .. v12}, Lcom/auraudio/music/peq/view/LineView;->i(ZZZZII)V

    .line 322
    .line 323
    .line 324
    :cond_8
    :goto_5
    return-void
.end method

.method public final M3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValue(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public N3()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public final O3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[F
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/a0;->getEqFs(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[F

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final P3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[D>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/a0;->getMsebValues(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final Q3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[D>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/a0;->getPeqValues(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final synthetic T3(Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;Ljava/util/List;)V
    .locals 10

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p2, v0, v0}, Lcom/auraudio/music/peq/view/LineView;->d(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/achart/GraphicalView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 8
    .line 9
    const/4 v2, -0x1

    .line 10
    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    move-object v5, v0

    .line 22
    check-cast v5, Ljava/util/List;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    move-object v6, p3

    .line 30
    check-cast v6, Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    new-array v4, p3, [Ljava/lang/String;

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    const-wide/16 v8, 0x0

    .line 40
    .line 41
    move-object v3, p2

    .line 42
    invoke-virtual/range {v3 .. v9}, Lcom/auraudio/music/peq/view/LineView;->m([Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZD)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p3}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    const/4 v0, 0x3

    .line 54
    if-ne p3, v0, :cond_0

    .line 55
    .line 56
    const/4 p3, -0x1

    .line 57
    const/4 v0, 0x0

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/high16 p3, -0x1000000

    .line 60
    .line 61
    const/4 v0, -0x1

    .line 62
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->S3()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, -0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move v9, p3

    .line 72
    move v8, v0

    .line 73
    :goto_1
    const/4 v6, 0x0

    .line 74
    const/4 v7, 0x0

    .line 75
    const/4 v4, 0x0

    .line 76
    const/4 v5, 0x1

    .line 77
    move-object v3, p2

    .line 78
    invoke-virtual/range {v3 .. v9}, Lcom/auraudio/music/peq/view/LineView;->i(ZZZZII)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final synthetic U3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->Q3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/Activity/k3;

    .line 14
    .line 15
    invoke-direct {v0, p0, p2, p3, p1}, Lcom/auraudio/music/Activity/k3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final synthetic Y3(Ljava/util/List;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LK6/a;

    .line 8
    .line 9
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, LK6/a;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    const/16 v3, 0x8

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x0

    .line 38
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    const v0, 0x7f0a04df

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    const/16 v2, 0x8

    .line 55
    .line 56
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final synthetic Z3(Ljava/util/List;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LK6/a;

    .line 8
    .line 9
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, LK6/a;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    const/16 v3, 0x8

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x0

    .line 38
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    const v0, 0x7f0a0979

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    const/16 v1, 0x8

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const/4 v1, 0x0

    .line 58
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    const v0, 0x7f0a04f3

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    const/16 v2, 0x8

    .line 75
    .line 76
    :cond_2
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final synthetic a4()V
    .locals 5

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;->d()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_9

    .line 8
    .line 9
    new-instance v1, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_0

    .line 57
    .line 58
    iput-object v3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    sget-object v2, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    .line 62
    .line 63
    invoke-interface {v2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;->c()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    check-cast v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 84
    .line 85
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-interface {v1, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-nez v4, :cond_3

    .line 94
    .line 95
    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-nez v4, :cond_3

    .line 100
    .line 101
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-static {v2}, LO5/g;->h(Landroid/content/Context;)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_6

    .line 121
    .line 122
    sget-object v2, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    .line 123
    .line 124
    invoke-interface {v2}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;->b()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    if-eqz v2, :cond_6

    .line 129
    .line 130
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-eqz v3, :cond_6

    .line 139
    .line 140
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    check-cast v3, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 145
    .line 146
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-interface {v1, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-nez v4, :cond_5

    .line 155
    .line 156
    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-nez v4, :cond_5

    .line 161
    .line 162
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_8

    .line 182
    .line 183
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    check-cast v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 188
    .line 189
    iget-object v3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 190
    .line 191
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    if-eqz v3, :cond_7

    .line 203
    .line 204
    iput-object v2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_8
    new-instance v1, Lcom/auraudio/music/Activity/o3;

    .line 208
    .line 209
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/o3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 213
    .line 214
    .line 215
    :cond_9
    sget-object v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    .line 216
    .line 217
    invoke-interface {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;->e()Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    :try_start_0
    sget-object v1, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->k:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    .line 222
    .line 223
    invoke-interface {v1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;->a()Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 227
    goto :goto_4

    .line 228
    :catch_0
    move-exception v1

    .line 229
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 230
    .line 231
    .line 232
    :goto_4
    if-eqz v0, :cond_f

    .line 233
    .line 234
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    if-eqz v1, :cond_c

    .line 243
    .line 244
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-eqz v2, :cond_b

    .line 253
    .line 254
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    check-cast v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 259
    .line 260
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-eqz v3, :cond_a

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_a
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c:Lt5/a0;

    .line 272
    .line 273
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v4

    .line 277
    invoke-interface {v3, v4}, Lt5/a0;->download(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setSystemData(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 282
    .line 283
    .line 284
    goto :goto_5

    .line 285
    :catch_1
    move-exception v2

    .line 286
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 287
    .line 288
    .line 289
    goto :goto_5

    .line 290
    :cond_b
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    iget v2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e:I

    .line 295
    .line 296
    invoke-static {v2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertDataType(I)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->cacheSystemPrefabs(Ljava/lang/String;Ljava/util/List;)V

    .line 301
    .line 302
    .line 303
    :cond_c
    iget-object v1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 304
    .line 305
    if-eqz v1, :cond_e

    .line 306
    .line 307
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    :cond_d
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eqz v2, :cond_e

    .line 316
    .line 317
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    check-cast v2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 322
    .line 323
    iget-object v3, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 324
    .line 325
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setChecked(Z)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    if-eqz v3, :cond_d

    .line 337
    .line 338
    iput-object v2, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_e
    new-instance v1, Lcom/auraudio/music/Activity/p3;

    .line 342
    .line 343
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/p3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 347
    .line 348
    .line 349
    :cond_f
    return-void
.end method

.method public final c4()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/n3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/n3;-><init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public d4()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->c4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "selectedSoundEffectConfig"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    const/16 p1, 0x5733

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 2
    .line 3
    return-void
.end method

.method public final g4(Ljava/util/List;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;",
            ">;",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const v3, 0x7f0a0258

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/widget/ListView;

    .line 36
    .line 37
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    new-instance v3, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v4, Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_0

    .line 65
    .line 66
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 71
    .line 72
    iget-object v6, v5, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;->a:Ljava/lang/String;

    .line 73
    .line 74
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    iget-object v6, v5, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;->a:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v5, v5, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;->b:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;

    .line 80
    .line 81
    invoke-interface {v4, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    invoke-direct {p1, p0, v3, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 92
    .line 93
    .line 94
    new-instance p1, Lcom/auraudio/music/Activity/m3;

    .line 95
    .line 96
    invoke-direct {p1, v3, v4, p2, v0}, Lcom/auraudio/music/Activity/m3;-><init>(Ljava/util/List;Ljava/util/Map;Lcom/auraudio/music/soundeffect/SoundEffectConfig;LP6/A;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, LP6/A;->show()V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->S3()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0d0064

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const p1, 0x7f0d0063

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->v2()V

    .line 21
    .line 22
    .line 23
    const p1, 0x7f0a09e9

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
