.class Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PeqActivityPresenter;->getAllPeqValuesFromUsbHid(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

.field final synthetic val$no:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->val$no:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->lambda$onSuccess$0()V

    return-void
.end method

.method private synthetic lambda$onSuccess$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v1, v0}, Lt5/K$a;->g1(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 4
    .line 5
    invoke-interface {p1}, Lt5/K$a;->I()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess([B)V
    .locals 11

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->val$no:I

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/16 v3, 0x9

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    aget-byte p1, p1, v4

    .line 12
    .line 13
    and-int/lit16 p1, p1, 0xff

    .line 14
    .line 15
    if-ne p1, v4, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lt5/K$a;->Z(Z)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v1, 0xa

    .line 29
    .line 30
    const/high16 v5, 0x42c80000    # 100.0f

    .line 31
    .line 32
    if-ne v0, v1, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 35
    .line 36
    invoke-static {p1, v4}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$202(Lcom/auraudio/music/Presenter/PeqActivityPresenter;I)I

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    int-to-float v0, v0

    .line 56
    div-float/2addr v0, v5

    .line 57
    float-to-double v0, v0

    .line 58
    iput-wide v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    if-gt v0, v3, :cond_3

    .line 62
    .line 63
    invoke-static {p1, v4}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/4 v1, 0x5

    .line 68
    invoke-static {p1, v1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-static {p1, v3}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    const/16 v7, 0xd

    .line 77
    .line 78
    invoke-static {p1, v7}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 79
    .line 80
    .line 81
    const/16 v7, 0x11

    .line 82
    .line 83
    invoke-static {p1, v7}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    const/16 v8, 0x15

    .line 88
    .line 89
    invoke-static {p1, v8}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle([BI)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    new-instance v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 94
    .line 95
    invoke-direct {v8}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 96
    .line 97
    .line 98
    int-to-double v9, v0

    .line 99
    iput-wide v9, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 100
    .line 101
    iput v1, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 102
    .line 103
    iput v6, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 104
    .line 105
    int-to-float v0, v7

    .line 106
    div-float/2addr v0, v5

    .line 107
    float-to-double v0, v0

    .line 108
    iput-wide v0, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 109
    .line 110
    int-to-float p1, p1

    .line 111
    div-float/2addr p1, v5

    .line 112
    float-to-double v0, p1

    .line 113
    iput-wide v0, v8, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Ljava/util/Map;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iget v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->val$no:I

    .line 122
    .line 123
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-interface {p1, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    :cond_3
    :goto_1
    iget p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->val$no:I

    .line 131
    .line 132
    if-nez p1, :cond_6

    .line 133
    .line 134
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 135
    .line 136
    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->peqActivity:Lt5/K$a;

    .line 137
    .line 138
    invoke-interface {p1}, Lt5/K$a;->I()V

    .line 139
    .line 140
    .line 141
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Ljava/lang/Runnable;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 156
    .line 157
    .line 158
    :goto_2
    if-gt v2, v3, :cond_5

    .line 159
    .line 160
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 161
    .line 162
    invoke-static {p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Ljava/util/Map;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 175
    .line 176
    if-eqz p1, :cond_4

    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 185
    .line 186
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 193
    .line 194
    iget-object p1, p1, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 195
    .line 196
    new-instance v0, Lcom/auraudio/music/Presenter/K2;

    .line 197
    .line 198
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/K2;-><init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PeqActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    .line 206
    .line 207
    sub-int/2addr p1, v4

    .line 208
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/PeqActivityPresenter;I)V

    .line 209
    .line 210
    .line 211
    return-void
.end method
