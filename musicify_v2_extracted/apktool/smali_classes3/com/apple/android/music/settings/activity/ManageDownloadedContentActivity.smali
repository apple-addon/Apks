.class public Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public S0:I

.field public T0:J

.field public U0:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->S0:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->T0:J

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final e0()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-class v1, Lcom/apple/android/music/settings/fragment/e;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/settings/fragment/e;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/settings/fragment/e;->onBackPressed()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->e0()Z

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/apple/android/music/settings/fragment/e;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/apple/android/music/settings/fragment/e;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/android/music/settings/fragment/e;->onActivityResult(IILandroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d0203

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Landroidx/databinding/g;->e(Lk/d;I)Landroidx/databinding/ViewDataBinding;

    .line 8
    .line 9
    .line 10
    invoke-static {}, LF9/o;->t()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->v0()V

    .line 20
    .line 21
    .line 22
    new-instance v0, Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 25
    .line 26
    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v1, "medialibrary_pid"

    .line 34
    .line 35
    const-wide/16 v2, 0x0

    .line 36
    .line 37
    invoke-virtual {p1, v1, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    iput-wide v2, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->T0:J

    .line 42
    .line 43
    const-string v2, "intent_key_content_type"

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-virtual {p1, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    iput v3, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->S0:I

    .line 51
    .line 52
    const-string v3, "titleOfPage"

    .line 53
    .line 54
    invoke-virtual {p1, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->U0:Ljava/lang/String;

    .line 59
    .line 60
    iget-wide v4, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->T0:J

    .line 61
    .line 62
    invoke-virtual {v0, v1, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 63
    .line 64
    .line 65
    iget p1, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->S0:I

    .line 66
    .line 67
    invoke-virtual {v0, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;->U0:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    new-instance p1, Lcom/apple/android/music/settings/fragment/e;

    .line 76
    .line 77
    invoke-direct {p1}, Lcom/apple/android/music/settings/fragment/e;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    new-instance v2, Landroidx/fragment/app/a;

    .line 88
    .line 89
    invoke-direct {v2, v1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-class v1, Lcom/apple/android/music/settings/fragment/e;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {p0, v3}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    const v3, 0x7f0a03fd

    .line 107
    .line 108
    .line 109
    if-nez p0, :cond_2

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {v2, v3, p1, p0}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, p1}, Landroidx/fragment/app/a;->p(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    const/4 p1, 0x0

    .line 126
    invoke-virtual {v2, v3, p0, p1}, Landroidx/fragment/app/S;->e(ILandroidx/fragment/app/o;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, p0}, Landroidx/fragment/app/a;->p(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 130
    .line 131
    .line 132
    :goto_0
    const/4 p0, 0x1

    .line 133
    invoke-virtual {v2, p0}, Landroidx/fragment/app/a;->h(Z)I

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final w0()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final y0()Landroid/view/View;
    .locals 1

    .line 1
    const v0, 0x7f0a0747

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method
