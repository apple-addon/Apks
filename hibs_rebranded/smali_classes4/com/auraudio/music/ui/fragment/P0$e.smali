.class public Lcom/auraudio/music/ui/fragment/P0$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/P0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/P0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P0;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/fragment/P0$e;->a:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/P0$e;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/P0$e;->a:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const-string v2, "\uff01"

    .line 5
    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$e;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 34
    .line 35
    const v4, 0x7f1301e8

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->w1(Lcom/auraudio/music/ui/fragment/P0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 66
    .line 67
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$e;->b:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 86
    .line 87
    const v4, 0x7f1301ec

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v4}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->w1(Lcom/auraudio/music/ui/fragment/P0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$e;->b:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P0$e;->c:Lcom/auraudio/music/ui/fragment/P0;

    .line 119
    .line 120
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->deleteDescription(Ljava/lang/String;Landroid/content/Context;)V

    .line 125
    .line 126
    .line 127
    :goto_0
    return-void
.end method
