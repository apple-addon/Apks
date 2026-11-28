.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->lambda$run$0()V

    return-void
.end method

.method private synthetic lambda$run$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    check-cast v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/AudioPlayActivity;->d5()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)LZ6/n;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LZ6/n;->P0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)LZ6/n;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)LZ6/n;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, LZ6/n;->w0()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v0, 0x0

    .line 54
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 55
    .line 56
    invoke-static {v2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)LZ6/n;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2}, LZ6/n;->R0()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    const/4 v1, 0x5

    .line 75
    if-ge v0, v1, :cond_2

    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$508(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 83
    .line 84
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v2, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v3, "*** getUsbHidVersion not verified, retry "

    .line 94
    .line 95
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 99
    .line 100
    invoke-static {v3}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v3, "/"

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v1, " gqz"

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/utils/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 128
    .line 129
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Landroid/os/Handler;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-wide/16 v1, 0x1f4

    .line 134
    .line 135
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 140
    .line 141
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const-string v1, "*** getUsbHidVersion not verified after 5 retries, give up gqz"

    .line 146
    .line 147
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/utils/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :goto_1
    return-void

    .line 151
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 152
    .line 153
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 157
    .line 158
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 159
    .line 160
    instance-of v1, v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 161
    .line 162
    if-eqz v1, :cond_4

    .line 163
    .line 164
    new-instance v1, Lcom/auraudio/music/Presenter/C0;

    .line 165
    .line 166
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/C0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 170
    .line 171
    .line 172
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 173
    .line 174
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    if-eqz v0, :cond_5

    .line 179
    .line 180
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 181
    .line 182
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_5

    .line 191
    .line 192
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 193
    .line 194
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->showOutputInfoDialog()V

    .line 195
    .line 196
    .line 197
    :cond_5
    return-void
.end method
