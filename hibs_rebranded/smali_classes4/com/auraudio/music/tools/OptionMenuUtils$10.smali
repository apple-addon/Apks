.class Lcom/auraudio/music/tools/OptionMenuUtils$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->createM3uSaveToLocal(Landroid/content/Context;Ljava/util/ArrayList;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$allSongPath:Ljava/util/ArrayList;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$isCreateRelatieM3u:Z

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$name:Ljava/lang/String;

.field final synthetic val$radiaoButtonInfos:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;ZLP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$radiaoButtonInfos:Ljava/util/ArrayList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$allSongPath:Ljava/util/ArrayList;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$name:Ljava/lang/String;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$isCreateRelatieM3u:Z

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$mDialog:LP6/A;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$context:Landroid/content/Context;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v2, "select_position_of_m3u_path"

    .line 9
    .line 10
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$radiaoButtonInfos:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, LE4/h;

    .line 21
    .line 22
    invoke-virtual {p1}, LE4/h;->a()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, LE4/h;->b()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, "/HibyMusic/Playlist/Re"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$602(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, LE4/h;->b()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p1, "/HibyMusic/Playlist/Ab"

    .line 63
    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$702(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$context:Landroid/content/Context;

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const v1, 0x7f130664

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_0

    .line 92
    .line 93
    new-instance p1, Ljava/io/File;

    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$600()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentsUtils;->mkdirs(Ljava/io/File;)Z

    .line 103
    .line 104
    .line 105
    new-instance p1, Ljava/io/File;

    .line 106
    .line 107
    invoke-static {}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$700()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentsUtils;->mkdirs(Ljava/io/File;)Z

    .line 115
    .line 116
    .line 117
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$context:Landroid/content/Context;

    .line 118
    .line 119
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$allSongPath:Ljava/util/ArrayList;

    .line 120
    .line 121
    iget-object v1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$name:Ljava/lang/String;

    .line 122
    .line 123
    iget-boolean v2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$isCreateRelatieM3u:Z

    .line 124
    .line 125
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$800(Landroid/content/Context;Ljava/util/ArrayList;Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$10;->val$mDialog:LP6/A;

    .line 129
    .line 130
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 131
    .line 132
    .line 133
    return-void
.end method
