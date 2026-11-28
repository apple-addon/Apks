.class Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->queueDownTask()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 5
    .line 6
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ge v0, v2, :cond_2

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isDownComplete()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isStop()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    add-int/lit8 v0, v0, -0x1

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    :cond_1
    add-int/2addr v0, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$100(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-lez v0, :cond_3

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 68
    .line 69
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 78
    .line 79
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$200(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-ge v0, v2, :cond_3

    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$100(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-lez v0, :cond_3

    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 98
    .line 99
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$100(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->startDownload()V

    .line 110
    .line 111
    .line 112
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 113
    .line 114
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 122
    .line 123
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$100(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    const/4 v1, 0x1

    .line 131
    goto :goto_1

    .line 132
    :cond_3
    if-eqz v1, :cond_4

    .line 133
    .line 134
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 135
    .line 136
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$000(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 150
    .line 151
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$300(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 156
    .line 157
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$100(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 165
    .line 166
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$400(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)V

    .line 167
    .line 168
    .line 169
    :cond_4
    return-void
.end method
