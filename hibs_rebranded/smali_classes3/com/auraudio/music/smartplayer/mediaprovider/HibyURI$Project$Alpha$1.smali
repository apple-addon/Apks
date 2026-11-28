.class Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onArg(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const-string v0, "index"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, ""

    .line 14
    .line 15
    const/16 v2, 0x3d

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_2

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 32
    .line 33
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$402(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;I)I

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 52
    .line 53
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_0
    move-exception p1

    .line 72
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    const-string v0, "startlocation"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_1

    .line 83
    .line 84
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-lez v0, :cond_2

    .line 89
    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 97
    .line 98
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;I)I

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 117
    .line 118
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :catch_1
    move-exception p1

    .line 137
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 142
    .line 143
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :cond_2
    :goto_0
    return-void
.end method

.method public onSource(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method
