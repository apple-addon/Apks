.class Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->getMusicInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSearchFailed(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$500(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public onSearchResult(ILjava/lang/Object;I)V
    .locals 2

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    check-cast p2, Lorg/json/JSONObject;

    .line 4
    .line 5
    :try_start_0
    const-string p1, "musiccount"

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string p3, "artists"

    .line 12
    .line 13
    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    const-string v0, "smallimg"

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const v1, 0x7f130737

    .line 28
    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 33
    .line 34
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$100(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto :goto_2

    .line 54
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$100(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-eqz p3, :cond_1

    .line 68
    .line 69
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 70
    .line 71
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$200(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 76
    .line 77
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-virtual {p3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 90
    .line 91
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$200(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/TextView;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    :goto_1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 103
    .line 104
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$300(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)Landroid/widget/ImageView;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 109
    .line 110
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$400(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LS7/c;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {p1, p2, p3, v0}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 122
    .line 123
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$500(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 128
    .line 129
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$500(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)V

    .line 130
    .line 131
    .line 132
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 133
    .line 134
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_3

    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 141
    .line 142
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_3

    .line 151
    .line 152
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;

    .line 153
    .line 154
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/AlbumCommodityItem;)LP6/s1;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 159
    .line 160
    .line 161
    :cond_3
    return-void
.end method
