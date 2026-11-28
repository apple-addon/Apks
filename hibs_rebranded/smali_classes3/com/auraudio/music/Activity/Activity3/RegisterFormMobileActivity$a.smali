.class public Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->T3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->getPhoneCodeTime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->B3(Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;J)J

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->X3()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 26
    .line 27
    const v0, 0x7f1305f4

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput-boolean v0, p1, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->o:Z

    .line 41
    .line 42
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->o:Z

    .line 5
    .line 6
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "resultCode"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/16 v2, -0x9e

    .line 22
    .line 23
    if-ne v1, v2, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 26
    .line 27
    const v0, 0x7f1303ee

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :catch_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    const/16 v2, -0x93

    .line 37
    .line 38
    const v3, 0x7f1307cb

    .line 39
    .line 40
    .line 41
    if-eq v1, v2, :cond_4

    .line 42
    .line 43
    const/16 v2, -0x94

    .line 44
    .line 45
    if-ne v1, v2, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/16 v2, -0x96

    .line 49
    .line 50
    if-ne v1, v2, :cond_2

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 53
    .line 54
    const v0, 0x7f130512

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;->X3()V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    const-string v1, "RegisterFormMobile"

    .line 71
    .line 72
    new-instance v2, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v4, "onError: "

    .line 78
    .line 79
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    const-string p1, "result"

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_3

    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 109
    .line 110
    invoke-static {v0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 115
    .line 116
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity;

    .line 125
    .line 126
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-static {p1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 135
    .line 136
    .line 137
    :goto_2
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterFormMobileActivity$a;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
