.class public Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;
    }
.end annotation


# static fields
.field public static KEY_CLOSE_ACTIVITY:Ljava/lang/String; = "key_close_activity"

.field public static MODLE_SONG_TYPE:Ljava/lang/String; = "modle_song_type"

.field public static PAYMENT_BILLNO:Ljava/lang/String; = "payment_billNo"

.field public static PAYMENT_ID:Ljava/lang/String; = "payment_id"

.field public static PAYMENT_INDATE:Ljava/lang/String; = "payment_indate"

.field public static PAYMENT_MONEY:Ljava/lang/String; = "payment_money"

.field public static PAYMENT_MONTH:Ljava/lang/String; = "payment_month"

.field public static PAYMENT_SONGCOUNT:Ljava/lang/String; = "payment_songCount"

.field public static PLAY_MODE_ALI:Ljava/lang/String; = "ALI"

.field public static PLAY_MODE_WECHAT:Ljava/lang/String; = "WX_NATIVE"

.field public static PRICE:Ljava/lang/String; = "price"

.field public static PRODUCTID:Ljava/lang/String; = "productId"

.field public static SONG_ID:Ljava/lang/String; = "song_id"

.field public static SONG_NAME:Ljava/lang/String; = "song_name"

.field private static final TAG:Ljava/lang/String; = "QualityAuthPaymentActivity"


# instance fields
.field private final HIFI_WID:Ljava/lang/String;

.field private ailpay:Landroid/widget/LinearLayout;

.field private backBtn:Landroid/widget/ImageButton;

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

.field private currentPayMode:I

.field private indate:Ljava/lang/String;

.field private isCreateBill:Z

.field mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

.field private mRequestCommodityListeren:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;

.field private member_activated_line_layout2:Landroid/widget/LinearLayout;

.field private member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

.field private membercenter_buttomplay_bar:Landroid/widget/RelativeLayout;

.field private money:Ljava/lang/String;

.field private month:I

.field private name:Ljava/lang/String;

.field private payment_date:Landroid/widget/TextView;

.field private payment_mode:Landroid/widget/TextView;

.field private payment_modle:I

.field private payment_money:Landroid/widget/TextView;

.field private play_modle:Ljava/lang/String;

.field private price:D

.field private productId:J

.field progBarDialog:LP6/s1;

.field private songCoun:I

.field private song_id:J

.field private song_type:I

.field private title_name:Ljava/lang/String;

.field private wechat:Landroid/widget/LinearLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "a2b3c4d5e6f7g8"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->HIFI_WID:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->month:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->songCoun:I

    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->money:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->indate:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->price:D

    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->title_name:Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, "ALI"

    .line 26
    .line 27
    iput-object v2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->play_modle:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->name:Ljava/lang/String;

    .line 30
    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->isCreateBill:Z

    .line 32
    .line 33
    new-instance v0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;-><init>(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->mRequestCommodityListeren:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$RequestCommodityListeren;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_modle:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->play_modle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->isCreateBill:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$302(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;)Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_money:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method private initPaymentInfo()V
    .locals 4

    .line 1
    const v0, 0x7f0a066d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_mode:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a066a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_date:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a066e

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_money:Landroid/widget/TextView;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "payment_mode"

    .line 39
    .line 40
    const/4 v2, 0x3

    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_modle:I

    .line 46
    .line 47
    if-ne v2, v0, :cond_0

    .line 48
    .line 49
    const v0, 0x7f0a094a

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/TextView;

    .line 57
    .line 58
    const v0, 0x7f13003e

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->payment_date:Landroid/widget/TextView;

    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v0, " : "

    .line 76
    .line 77
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    const v0, 0x7f0a0549

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Landroid/widget/TextView;

    .line 110
    .line 111
    const v1, 0x7f1303d5

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 118
    .line 119
    const v1, 0x7f1303d3

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    const/4 v3, 0x1

    .line 127
    invoke-virtual {v0, v3, v1}, Lcom/auraudio/music/dingfang/MembePrivilege;->setExplain(ILjava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 131
    .line 132
    const/4 v1, 0x2

    .line 133
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/MembePrivilege;->hintExplain(I)V

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->member_privilege:Lcom/auraudio/music/dingfang/MembePrivilege;

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Lcom/auraudio/music/dingfang/MembePrivilege;->hintExplain(I)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->member_activated_line_layout2:Landroid/widget/LinearLayout;

    .line 142
    .line 143
    const/16 v1, 0x8

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 146
    .line 147
    .line 148
    :cond_0
    return-void
.end method

.method private registerBroadcast()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$3;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$3;-><init>(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 11
    .line 12
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->KEY_CLOSE_ACTIVITY:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 20
    .line 21
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private unregisterBroadcast()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->mCloseBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public getIndate(JIZ)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    cmp-long v2, p1, v0

    .line 6
    .line 7
    if-gez v2, :cond_0

    .line 8
    .line 9
    move-wide p1, v0

    .line 10
    :cond_0
    new-instance v0, Landroid/text/format/Time;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/text/format/Time;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/text/format/Time;->set(J)V

    .line 16
    .line 17
    .line 18
    iget p1, v0, Landroid/text/format/Time;->month:I

    .line 19
    .line 20
    add-int/lit8 p1, p1, 0x1

    .line 21
    .line 22
    add-int/2addr p1, p3

    .line 23
    const/16 p2, 0xc

    .line 24
    .line 25
    if-le p1, p2, :cond_1

    .line 26
    .line 27
    div-int/lit8 p2, p1, 0xc

    .line 28
    .line 29
    rem-int/lit8 p1, p1, 0xc

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p2, 0x0

    .line 33
    :goto_0
    const-string p3, "-"

    .line 34
    .line 35
    if-eqz p4, :cond_2

    .line 36
    .line 37
    new-instance p4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget v1, v0, Landroid/text/format/Time;->year:I

    .line 43
    .line 44
    add-int/2addr v1, p2

    .line 45
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget p1, v0, Landroid/text/format/Time;->monthDay:I

    .line 58
    .line 59
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p1, " "

    .line 63
    .line 64
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget p1, v0, Landroid/text/format/Time;->hour:I

    .line 68
    .line 69
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p1, ":"

    .line 73
    .line 74
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    iget p2, v0, Landroid/text/format/Time;->minute:I

    .line 78
    .line 79
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget p1, v0, Landroid/text/format/Time;->second:I

    .line 86
    .line 87
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    new-instance p4, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    iget v1, v0, Landroid/text/format/Time;->year:I

    .line 101
    .line 102
    add-int/2addr v1, p2

    .line 103
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget p1, v0, Landroid/text/format/Time;->monthDay:I

    .line 116
    .line 117
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    :goto_1
    return-object p1
.end method

.method public getTime(Ljava/lang/String;)J
    .locals 4

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance v1, Ljava/sql/Timestamp;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    invoke-direct {v1, v2, v3}, Ljava/sql/Timestamp;-><init>(J)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/sql/Timestamp;->getTime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    const-wide/16 v0, 0x0

    .line 31
    .line 32
    :goto_0
    return-wide v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    new-instance v0, LP6/s1;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const v0, 0x7f0a007c

    .line 19
    .line 20
    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const v0, 0x7f0a0a0e

    .line 24
    .line 25
    .line 26
    if-eq p1, v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->PLAY_MODE_WECHAT:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->play_modle:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->PLAY_MODE_ALI:Ljava/lang/String;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->play_modle:Ljava/lang/String;

    .line 37
    .line 38
    :goto_0
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->isCreateBill:Z

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->isCreateBill:Z

    .line 45
    .line 46
    new-instance p1, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;

    .line 47
    .line 48
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/hiby/music/sdk/Util;->getMmqFlagH()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, "_ANDROID"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->setFromchannel(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const-string v0, "null"

    .line 91
    .line 92
    :goto_1
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->setUser_id(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->setUser_name(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 99
    .line 100
    if-nez v0, :cond_4

    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    new-instance v10, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getId()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getMoney()D

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getNumber()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 122
    .line 123
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getWid()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getExplains()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->commodityItem:Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getType()I

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    move-object v1, v10

    .line 146
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;-><init>(Ljava/lang/String;DILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v10}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->addCommodity(Lcom/auraudio/music/smartplayer/online/commodity/jsonObj;)V

    .line 150
    .line 151
    .line 152
    new-instance v0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;

    .line 153
    .line 154
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;-><init>(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;)V

    .line 155
    .line 156
    .line 157
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->createPurchaseOrder(Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
        .locals 0
        # PAY-PROTECT-NEUTRALIZED: payment/redemption screen immediately closes
        invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V
        invoke-virtual {p0}, Landroid/app/Activity;->finish()V
        return-void
    
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->unregisterBroadcast()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->isCreateBill:Z

    .line 6
    .line 7
    return-void
.end method
