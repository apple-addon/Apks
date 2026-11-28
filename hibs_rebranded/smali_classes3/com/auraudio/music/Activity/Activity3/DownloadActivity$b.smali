.class public Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/DownloadActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 6

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->L3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const v3, 0x7f13022c

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, "("

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 40
    .line 41
    invoke-static {v3}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->J3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)LM6/w0;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, LM6/w0;->B1()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v3, ")"

    .line 53
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 65
    .line 66
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->M3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_1

    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 73
    .line 74
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->N3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Landroid/widget/TextView;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 84
    .line 85
    invoke-virtual {v4}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const v5, 0x7f130228

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/DownloadActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 103
    .line 104
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;->M3(Lcom/auraudio/music/Activity/Activity3/DownloadActivity;)Lcom/auraudio/music/dingfang/DownloadingFragment3;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->getDownloadingCount()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method
