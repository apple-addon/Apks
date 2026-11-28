.class public Lcom/auraudio/music/ui/fragment/S0$j;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/S0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "refsh_Sacn_file"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 19
    .line 20
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/S0;->t1(Lcom/auraudio/music/ui/fragment/S0;)Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string v1, "PATH"

    .line 25
    .line 26
    invoke-virtual {p1, v1, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getSringArraySharedPreference(Ljava/lang/String;Landroid/content/Context;)[Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    array-length p2, p1

    .line 31
    if-lez p2, :cond_0

    .line 32
    .line 33
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 34
    .line 35
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 36
    .line 37
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata([Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 50
    .line 51
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 52
    .line 53
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 57
    .line 58
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->Scan_appoint:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/S0;->w1(Lcom/auraudio/music/ui/fragment/S0;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 82
    .line 83
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 89
    .line 90
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/S0;->x1(Lcom/auraudio/music/ui/fragment/S0;Ljava/util/List;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 94
    .line 95
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$j;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 101
    .line 102
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 103
    .line 104
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 105
    .line 106
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 107
    .line 108
    .line 109
    :cond_2
    :goto_1
    return-void
.end method
