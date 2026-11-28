.class public Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/DeviceInfoActivity$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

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
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->b(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)Landroid/widget/EditText;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    const-string v0, ""

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->v3(Lcom/auraudio/music/Activity/DeviceInfoActivity;)Landroid/widget/RelativeLayout;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/16 v1, 0x8

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 48
    .line 49
    iget-object v0, v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->w3(Lcom/auraudio/music/Activity/DeviceInfoActivity;)Landroid/widget/ListView;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->c(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->getData()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 70
    .line 71
    iget-object v1, v1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->u3(Lcom/auraudio/music/Activity/DeviceInfoActivity;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const/4 v2, 0x1

    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;

    .line 81
    .line 82
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v3, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 86
    .line 87
    iget-object v3, v3, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 88
    .line 89
    new-instance v4, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;

    .line 90
    .line 91
    invoke-direct {v4, p0, v0, v1, p1}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$a;-><init>(Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;Ljava/util/List;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v3, v1, v2, v4}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;

    .line 99
    .line 100
    const/4 v3, 0x0

    .line 101
    invoke-direct {v1, v3, v3, p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 105
    .line 106
    iget-object p1, p1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 107
    .line 108
    new-instance v3, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$b;

    .line 109
    .line 110
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b$b;-><init>(Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;Ljava/util/List;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;->sendUsbInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;ZLcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;)V

    .line 114
    .line 115
    .line 116
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)LP6/A;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;->a:Lcom/auraudio/music/Activity/DeviceInfoActivity$a;

    .line 127
    .line 128
    iget-object p1, p1, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const v1, 0x7f130333

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method
