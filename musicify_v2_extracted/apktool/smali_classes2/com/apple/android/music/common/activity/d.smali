.class public final synthetic Lcom/apple/android/music/common/activity/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic b:Z

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/d;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/common/activity/d;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/common/activity/d;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/activity/d;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroidx/fragment/app/G;->Q()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/common/activity/d;->b:Z

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 36
    .line 37
    .line 38
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 39
    .line 40
    const v3, 0x7f140b4c

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    new-instance v4, Lcom/apple/android/music/common/activity/q;

    .line 48
    .line 49
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    const v2, 0x7f140b4e

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 66
    .line 67
    new-instance v4, Lcom/apple/android/music/common/activity/r;

    .line 68
    .line 69
    invoke-direct {v4, v0}, Lcom/apple/android/music/common/activity/r;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {v3, v2, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-nez v2, :cond_1

    .line 83
    .line 84
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 85
    .line 86
    invoke-direct {v2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 87
    .line 88
    .line 89
    const v3, 0x7f140b52

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iput-object v3, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 97
    .line 98
    const v3, 0x7f140b50

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    iput-object v3, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 108
    .line 109
    new-instance v1, Lcom/apple/android/music/common/activity/s;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object v1, v2, Lcom/apple/android/music/commerce/fragments/b$c;->e:Landroid/content/DialogInterface$OnDismissListener;

    .line 115
    .line 116
    invoke-static {v2}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const-string v2, "SendLogsDialog"

    .line 125
    .line 126
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_1
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/d;->c:Z

    .line 130
    .line 131
    if-eqz p0, :cond_2

    .line 132
    .line 133
    sget-object p0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 134
    .line 135
    :cond_2
    :goto_0
    return-void
.end method
