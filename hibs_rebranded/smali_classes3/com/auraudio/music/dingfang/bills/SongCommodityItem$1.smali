.class Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->getMusicInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$500(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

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

.method public success(Ljava/lang/Object;II)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    check-cast p1, Lorg/json/JSONObject;

    .line 4
    .line 5
    :try_start_0
    const-string p2, "artistname"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 12
    .line 13
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$000(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/TextView;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    const-string p2, "albumname"

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 27
    .line 28
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$100(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/TextView;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    const-string p2, "smallimg"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object p3, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 46
    .line 47
    invoke-static {p3}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$200(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/ImageView;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$300(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LS7/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p2, p1, p3, v0}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 61
    .line 62
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$400(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p2, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const p2, 0x7f080492

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, p2}, LI2/f;->x0(I)LI2/f;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object p2, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 82
    .line 83
    invoke-static {p2}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$200(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)Landroid/widget/ImageView;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :catch_0
    move-exception p1

    .line 92
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$500(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$500(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_1

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_1

    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/SongCommodityItem$1;->this$0:Lcom/auraudio/music/dingfang/bills/SongCommodityItem;

    .line 127
    .line 128
    invoke-static {p1}, Lcom/auraudio/music/dingfang/bills/SongCommodityItem;->access$600(Lcom/auraudio/music/dingfang/bills/SongCommodityItem;)LP6/s1;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 133
    .line 134
    .line 135
    :cond_1
    return-void
.end method
