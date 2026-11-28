.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->C3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "tag-e 19-2-18, download upload lrc and cover data type faile , not to upload"

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public b(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->C3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "tag-e 19-2-18, start to uplod cover and lrc, dataType:"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, ", code: "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    if-nez p2, :cond_0

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->j()Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->D3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 54
    .line 55
    iget-object v1, v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 56
    .line 57
    invoke-static {v1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->E3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p1, v0, v1, p2}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->m(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    const/4 p1, 0x1

    .line 66
    if-ne p1, p2, :cond_1

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->j()Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 73
    .line 74
    iget-object v0, v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->D3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 81
    .line 82
    iget-object v1, v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 83
    .line 84
    invoke-static {v1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->E3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {p1, v0, v1, p2}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->n(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->a()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 97
    .line 98
    iget-object p1, p1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->C3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string p2, "tag-e 19-2-18, start to uplod cover and lrc, dataType is error"

    .line 105
    .line 106
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 111
    .line 112
    iget-object p1, p1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 113
    .line 114
    invoke-static {p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->C3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-string p2, "tag-e 19-2-18, The dataType value error get form server , not to upload"

    .line 119
    .line 120
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    :goto_0
    return-void
.end method
