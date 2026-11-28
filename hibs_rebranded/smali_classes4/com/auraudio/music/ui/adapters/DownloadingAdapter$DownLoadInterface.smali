.class public Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/g$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/DownloadingAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownLoadInterface"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public UpdateUI(Ljava/lang/String;IILjava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "downloadSize : "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$000(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/HashMap;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$000(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/HashMap;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lh5/b;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iput p2, v0, Lh5/b;->c:I

    .line 50
    .line 51
    iput-object p4, v0, Lh5/b;->a:Ljava/lang/String;

    .line 52
    .line 53
    iput p3, v0, Lh5/b;->d:I

    .line 54
    .line 55
    if-eqz p3, :cond_0

    .line 56
    .line 57
    if-ne p2, p3, :cond_0

    .line 58
    .line 59
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 60
    .line 61
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    if-eqz p3, :cond_1

    .line 70
    .line 71
    div-int/2addr p2, p3

    .line 72
    const/16 p3, 0x64

    .line 73
    .line 74
    mul-int/lit8 p2, p2, 0x64

    .line 75
    .line 76
    if-ne p2, p3, :cond_1

    .line 77
    .line 78
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 79
    .line 80
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 88
    .line 89
    .line 90
    move-result-wide p1

    .line 91
    iget-wide p3, v0, Lh5/b;->e:J

    .line 92
    .line 93
    sub-long/2addr p1, p3

    .line 94
    const-wide/16 p3, 0x7d0

    .line 95
    .line 96
    cmp-long v1, p1, p3

    .line 97
    .line 98
    if-lez v1, :cond_2

    .line 99
    .line 100
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 101
    .line 102
    .line 103
    move-result-wide p1

    .line 104
    iput-wide p1, v0, Lh5/b;->e:J

    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 107
    .line 108
    new-instance p2, Lcom/auraudio/music/ui/adapters/m;

    .line 109
    .line 110
    invoke-direct {p2, p1}, Lcom/auraudio/music/ui/adapters/m;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 114
    .line 115
    .line 116
    :cond_2
    return-void
.end method

.method public downloadFail(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
