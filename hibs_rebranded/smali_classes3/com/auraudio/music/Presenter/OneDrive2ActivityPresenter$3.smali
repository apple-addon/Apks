.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

.field final synthetic val$mediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->val$mediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->val$position:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->lambda$onCompleted$0()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->lambda$onCompleted$1(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    return-void
.end method

.method private synthetic lambda$onCompleted$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->showTracksDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCompleted$1(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)LP6/r1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 10
    .line 11
    new-instance v1, LP6/r1;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 18
    .line 19
    invoke-static {v3}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, 0x1

    .line 24
    invoke-direct {v1, v2, v3, v4}, LP6/r1;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Z)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$702(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;LP6/r1;)LP6/r1;

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)LP6/r1;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-virtual {v0, p1, p2}, LP6/r1;->z(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)LP6/r1;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance p2, Lcom/auraudio/music/Presenter/q2;

    .line 48
    .line 49
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/q2;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, LP6/r1;->setOnTracksUIStyleListener(LP6/r1$d;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)LP6/r1;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, LP6/r1;->B()V

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->k()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_4

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 45
    .line 46
    const v1, 0x7f13047f

    .line 47
    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v2, "mediaFileAudioInfo:"

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v2, " ,size:"

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 90
    .line 91
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->val$mediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 112
    .line 113
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_2

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 126
    .line 127
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 140
    .line 141
    iget v2, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->val$position:I

    .line 142
    .line 143
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$402(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;I)I

    .line 144
    .line 145
    .line 146
    invoke-static {}, LP6/r1;->o()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_3

    .line 151
    .line 152
    new-instance v1, Lcom/auraudio/music/Presenter/p2;

    .line 153
    .line 154
    invoke-direct {v1, p0, v0, p1}, Lcom/auraudio/music/Presenter/p2;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 162
    .line 163
    const/4 v2, 0x2

    .line 164
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;I)I

    .line 165
    .line 166
    .line 167
    iget-object v1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 168
    .line 169
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 170
    .line 171
    invoke-static {v1, p1, v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;Landroid/util/SparseArray;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "error:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f13047f

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Lt5/H$a;->k()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->l()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
