.class public Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 14
    .line 15
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->w3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->y3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 40
    .line 41
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->A3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Ljava/lang/String;

    .line 50
    .line 51
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 52
    .line 53
    const-string p5, "sp_key_sort_policy_setting"

    .line 54
    .line 55
    invoke-virtual {p1, p5, p2, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->B3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->clearSortPolicy()V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setStopAndPlaylistNull()V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 94
    .line 95
    .line 96
    new-instance p2, Lcom/auraudio/music/helpers/SortAllAudioHelper;

    .line 97
    .line 98
    invoke-direct {p2}, Lcom/auraudio/music/helpers/SortAllAudioHelper;-><init>()V

    .line 99
    .line 100
    .line 101
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 102
    .line 103
    new-instance p5, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a$a;

    .line 104
    .line 105
    invoke-direct {p5, p0}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a$a;-><init>(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, p4, p1, p5}, Lcom/auraudio/music/helpers/SortAllAudioHelper;->startSortAllAudio(Landroid/app/Activity;ILcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_2

    .line 120
    .line 121
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    new-instance p2, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 131
    .line 132
    const p5, 0x7f130131

    .line 133
    .line 134
    .line 135
    invoke-virtual {p4, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p4

    .line 139
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 143
    .line 144
    invoke-static {p4}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object p5

    .line 148
    invoke-interface {p5, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    check-cast p3, Ljava/lang/String;

    .line 153
    .line 154
    invoke-static {p4, p3}, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;->E3(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :catchall_0
    move-exception p1

    .line 170
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    :cond_2
    :goto_0
    return-void
.end method
