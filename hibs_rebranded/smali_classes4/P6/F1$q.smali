.class public LP6/F1$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/F1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "q"
.end annotation


# instance fields
.field public final synthetic a:LP6/F1;


# direct methods
.method public constructor <init>(LP6/F1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/F1$q;->a:LP6/F1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    sparse-switch p1, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :sswitch_0
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 22
    .line 23
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-class v1, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :sswitch_1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 39
    .line 40
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-class v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity;

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :sswitch_2
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 56
    .line 57
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-class v1, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :sswitch_3
    iget-object p1, p0, LP6/F1$q;->a:LP6/F1;

    .line 68
    .line 69
    invoke-static {p1}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const/16 v0, 0x1f

    .line 74
    .line 75
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/PEQActivity;->S5(Landroid/content/Context;I)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :sswitch_4
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 84
    .line 85
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-class v1, Lcom/auraudio/music/Activity/EqActivity;

    .line 90
    .line 91
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :sswitch_5
    iget-object p1, p0, LP6/F1$q;->a:LP6/F1;

    .line 96
    .line 97
    invoke-static {p1}, LP6/F1;->i(LP6/F1;)Lq/rorbin/badgeview/QBadgeView;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_1

    .line 102
    .line 103
    invoke-static {}, Lcom/auraudio/music/tools/UpdateTool;->hideMenuBadge()V

    .line 104
    .line 105
    .line 106
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 111
    .line 112
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-class v1, Lcom/auraudio/music/Activity/Activity3/AboutActivity;

    .line 117
    .line 118
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :sswitch_6
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 127
    .line 128
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->startSkinManager(Landroid/content/Context;)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :sswitch_7
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 141
    .line 142
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-class v1, Lcom/auraudio/music/Activity/Activity3/DownloadActivity;

    .line 147
    .line 148
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :sswitch_8
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iget-object v0, p0, LP6/F1$q;->a:LP6/F1;

    .line 157
    .line 158
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->startAppStoreManager(Landroid/content/Context;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :sswitch_9
    iget-object p1, p0, LP6/F1$q;->a:LP6/F1;

    .line 167
    .line 168
    invoke-static {p1}, LP6/F1;->j(LP6/F1;)V

    .line 169
    .line 170
    .line 171
    :goto_0
    return-void

    .line 172
    nop

    .line 173
    :sswitch_data_0
    .sparse-switch
        0x7f0a000e -> :sswitch_9
        0x7f0a00ae -> :sswitch_8
        0x7f0a00c0 -> :sswitch_7
        0x7f0a015c -> :sswitch_6
        0x7f0a07a6 -> :sswitch_5
        0x7f0a07a7 -> :sswitch_4
        0x7f0a07a8 -> :sswitch_3
        0x7f0a07a9 -> :sswitch_2
        0x7f0a07b2 -> :sswitch_1
        0x7f0a0a2c -> :sswitch_0
    .end sparse-switch
.end method
