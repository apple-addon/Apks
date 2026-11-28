.class Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/OrderListActivity;->loadData(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/String;)V
    .locals 2

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "onError querybillsInfo fail  : "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$600(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 29
    .line 30
    const p2, 0x7f130360

    .line 31
    .line 32
    .line 33
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method public onSuccess(ILorg/json/JSONObject;)V
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_3

    .line 3
    .line 4
    const-string p1, "result"

    .line 5
    .line 6
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$000(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne p1, v1, :cond_2

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$300(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "data"

    .line 25
    .line 26
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getJSONArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 31
    .line 32
    const-string v3, "pagerSum"

    .line 33
    .line 34
    invoke-virtual {p2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-static {v2, v3}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$102(Lcom/auraudio/music/dingfang/bills/OrderListActivity;I)I

    .line 39
    .line 40
    .line 41
    const-string v2, "pagerNumber"

    .line 42
    .line 43
    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception p2

    .line 49
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 53
    .line 54
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$000(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-le v0, p2, :cond_3

    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 61
    .line 62
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$002(Lcom/auraudio/music/dingfang/bills/OrderListActivity;I)I

    .line 63
    .line 64
    .line 65
    const/4 p2, 0x0

    .line 66
    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-ge p2, v0, :cond_1

    .line 71
    .line 72
    :try_start_1
    invoke-virtual {p1, p2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v2, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;

    .line 77
    .line 78
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;-><init>(Lorg/json/JSONObject;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->getStatus()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-ne v0, v1, :cond_0

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$400(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :catch_1
    move-exception v0

    .line 99
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    :goto_2
    add-int/lit8 p2, p2, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$500(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 112
    .line 113
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$400(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/bills/OrderListAdapter;->setData(Ljava/util/List;)V

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_2
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 122
    .line 123
    const-string p2, "querybillsInfo fail"

    .line 124
    .line 125
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 129
    .line 130
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$600(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 134
    .line 135
    const p2, 0x7f13028d

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_3
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 146
    .line 147
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    if-eqz p1, :cond_4

    .line 152
    .line 153
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 154
    .line 155
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_4

    .line 164
    .line 165
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;->this$0:Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 166
    .line 167
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 172
    .line 173
    .line 174
    :cond_4
    return-void
.end method
