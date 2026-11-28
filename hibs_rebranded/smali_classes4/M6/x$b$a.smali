.class public LM6/x$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/x$b;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

.field public final synthetic d:LM6/x$b;


# direct methods
.method public constructor <init>(LM6/x$b;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 2
    .line 3
    iput p2, p0, LM6/x$b$a;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LM6/x$b$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, LM6/x$b$a;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget v0, p0, LM6/x$b$a;->a:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v1, "Get AudioDetail failed , code < 0"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, LM6/x$b$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 20
    .line 21
    iget-object v0, v0, LM6/x$b;->b:LM6/x;

    .line 22
    .line 23
    invoke-static {v0}, LM6/x;->G1(LM6/x;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 28
    .line 29
    iget-object v2, v2, LM6/x$b;->b:LM6/x;

    .line 30
    .line 31
    invoke-static {v2}, LM6/x;->t1(LM6/x;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, p0, LM6/x$b$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 36
    .line 37
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 38
    .line 39
    invoke-static {v0, v1, v2, v3}, LM6/x;->Q1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v0, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 44
    .line 45
    iget-object v0, v0, LM6/x$b;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-object v0, p0, LM6/x$b$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 54
    .line 55
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    iget-object v0, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 61
    .line 62
    iget-object v0, v0, LM6/x$b;->b:LM6/x;

    .line 63
    .line 64
    invoke-static {v0}, LM6/x;->G1(LM6/x;)Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iget-object v2, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 69
    .line 70
    iget-object v2, v2, LM6/x$b;->b:LM6/x;

    .line 71
    .line 72
    invoke-static {v2}, LM6/x;->t1(LM6/x;)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    iget-object v3, p0, LM6/x$b$a;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 77
    .line 78
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {v0, v1, v2, v3}, LM6/x;->S1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    iget-object v0, p0, LM6/x$b$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 87
    .line 88
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    iget-object v0, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 93
    .line 94
    iget-object v0, v0, LM6/x$b;->b:LM6/x;

    .line 95
    .line 96
    invoke-static {v0}, LM6/x;->G1(LM6/x;)Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v2, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 101
    .line 102
    iget-object v2, v2, LM6/x$b;->b:LM6/x;

    .line 103
    .line 104
    invoke-static {v2}, LM6/x;->t1(LM6/x;)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    iget-object v3, p0, LM6/x$b$a;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 109
    .line 110
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 111
    .line 112
    iget-object v4, p0, LM6/x$b$a;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 113
    .line 114
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {v0, v1, v2, v3, v4}, LM6/x;->T1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_4
    iget-object v0, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 123
    .line 124
    iget-object v0, v0, LM6/x$b;->b:LM6/x;

    .line 125
    .line 126
    invoke-static {v0}, LM6/x;->G1(LM6/x;)Landroid/content/Context;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iget-object v2, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 131
    .line 132
    iget-object v2, v2, LM6/x$b;->b:LM6/x;

    .line 133
    .line 134
    invoke-static {v2}, LM6/x;->t1(LM6/x;)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    iget-object v3, p0, LM6/x$b$a;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 139
    .line 140
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-static {v0, v1, v2, v3}, LM6/x;->S1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 145
    .line 146
    .line 147
    :goto_0
    iget-object v0, p0, LM6/x$b$a;->d:LM6/x$b;

    .line 148
    .line 149
    iget-object v0, v0, LM6/x$b;->b:LM6/x;

    .line 150
    .line 151
    invoke-static {v0}, LM6/x;->U1(LM6/x;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method
