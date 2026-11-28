.class Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyContentObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 2
    .line 3
    new-instance p1, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Landroid/database/Cursor;->requery()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "_id"

    .line 42
    .line 43
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 58
    .line 59
    invoke-static {v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const-string v2, "total_size"

    .line 64
    .line 65
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 73
    .line 74
    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient$MyContentObserver;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;

    .line 79
    .line 80
    invoke-static {v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadClient;)Landroid/database/Cursor;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v2, "bytes_so_far"

    .line 85
    .line 86
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v3, "MyDataSetObserver     "

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string p1, "        "

    .line 109
    .line 110
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string v0, "DownloadClient"

    .line 121
    .line 122
    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    return-void
.end method
