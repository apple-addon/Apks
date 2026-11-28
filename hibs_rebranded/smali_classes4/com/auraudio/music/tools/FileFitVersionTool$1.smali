.class Lcom/auraudio/music/tools/FileFitVersionTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/MainMusicActivity$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileFitVersionTool;->initRequestContentProviderCallback()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileFitVersionTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileFitVersionTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public createProvicerResult(Landroid/content/Intent;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$002(Lcom/auraudio/music/tools/FileFitVersionTool;Landroid/net/Uri;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$000(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$000(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$000(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "%3A"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-lez v1, :cond_0

    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 57
    .line 58
    new-instance v3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v1, ":"

    .line 72
    .line 73
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, v2, Lcom/auraudio/music/tools/FileFitVersionTool;->rootUri:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v2, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 87
    .line 88
    iget-object v3, v2, Lcom/auraudio/music/tools/FileFitVersionTool;->rootUri:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v2}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$100(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    const-string v4, "DOCUMENT_ROOT_TREE_STRING"

    .line 95
    .line 96
    invoke-virtual {v1, v4, v3, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 97
    .line 98
    .line 99
    :cond_0
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object v1, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 107
    .line 108
    invoke-static {v1}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$100(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    const-string v2, "DOCUMENT_TREE_STRING"

    .line 113
    .line 114
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$100(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool$1;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 128
    .line 129
    invoke-static {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$000(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/net/Uri;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const/4 v1, 0x3

    .line 134
    invoke-virtual {p1, v0, v1}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    .line 135
    .line 136
    .line 137
    return-void
.end method
