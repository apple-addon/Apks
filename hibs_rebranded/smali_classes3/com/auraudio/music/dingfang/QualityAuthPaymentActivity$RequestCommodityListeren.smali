.class Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "RequestCommodityListeren"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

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
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "GET_COMMODITYLIST_INFO_TYPE : "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 31
    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v1, "GET_COMMODITYLIST_TYPE : "

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 65
    .line 66
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
.end method

.method public onSuccess(ILorg/json/JSONObject;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_1

    .line 7
    .line 8
    :cond_0
    const-string p1, "result"

    .line 9
    .line 10
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ne p1, v0, :cond_3

    .line 15
    .line 16
    const-string p1, "data"

    .line 17
    .line 18
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 23
    .line 24
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v1, "GET_COMMODITYLIST_INFO_TYPE \uff1a "

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    new-instance p1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;

    .line 55
    .line 56
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;-><init>(Lorg/json/JSONObject;)V

    .line 57
    .line 58
    .line 59
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v1, "GET_COMMODITYLIST_TYPE  result : "

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->getResult()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityList;->getData()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_3

    .line 98
    .line 99
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    check-cast p2, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getType()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    const/4 v1, 0x3

    .line 110
    if-ne v0, v1, :cond_2

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 113
    .line 114
    invoke-static {v0, p2}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->access$302(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;)Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getList()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 121
    .line 122
    invoke-static {v0}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->access$400(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)Landroid/widget/TextView;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-instance v1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    iget-object v2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 132
    .line 133
    const v3, 0x7f1304de

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v2, " "

    .line 144
    .line 145
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getMoney()D

    .line 149
    .line 150
    .line 151
    move-result-wide v2

    .line 152
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_3
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 164
    .line 165
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 166
    .line 167
    if-eqz p1, :cond_4

    .line 168
    .line 169
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_4

    .line 174
    .line 175
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 176
    .line 177
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 178
    .line 179
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 180
    .line 181
    .line 182
    :cond_4
    return-void
.end method
