.class public Lcom/auraudio/music/onlinesource/sonyhires/c$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/user/Callback;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/auraudio/music/onlinesource/sonyhires/c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->d:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "resultCode"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/16 v2, 0xfa3

    .line 13
    .line 14
    if-ne v1, v2, :cond_3

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/16 v1, 0xc8

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getRemainingDays()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-gtz v0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getGrade()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-ne v0, v1, :cond_2

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 66
    .line 67
    const/16 v2, 0x12c

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->P(Landroid/app/Activity;I)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 74
    .line 75
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 76
    .line 77
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->P(Landroid/app/Activity;I)V

    .line 78
    .line 79
    .line 80
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 81
    .line 82
    new-instance v1, Ljava/lang/Exception;

    .line 83
    .line 84
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_3
    const/16 v2, -0x8b

    .line 92
    .line 93
    if-eq v1, v2, :cond_7

    .line 94
    .line 95
    const/16 v2, -0x77

    .line 96
    .line 97
    if-ne v1, v2, :cond_4

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    const/4 v2, -0x1

    .line 101
    if-eq v1, v2, :cond_6

    .line 102
    .line 103
    const/16 v2, -0xf

    .line 104
    .line 105
    if-ne v1, v2, :cond_5

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_5
    const-string v1, "result"

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 115
    .line 116
    invoke-static {v1, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 120
    .line 121
    new-instance v1, Ljava/lang/Exception;

    .line 122
    .line 123
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_6
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 131
    .line 132
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->N(Landroid/content/Context;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 138
    .line 139
    new-instance v1, Ljava/lang/Exception;

    .line 140
    .line 141
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_7
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->e:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 149
    .line 150
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 151
    .line 152
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/c$j$a;

    .line 153
    .line 154
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c$j$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c$j;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->O(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    .line 160
    goto :goto_4

    .line 161
    :catch_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 162
    .line 163
    new-instance v1, Ljava/lang/Exception;

    .line 164
    .line 165
    invoke-direct {v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 172
    .line 173
    invoke-static {v0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    :goto_4
    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    .line 10
    .line 11
    invoke-direct {p2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "trackInfo"

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->b:Ljava/lang/String;

    .line 27
    .line 28
    const/16 v0, 0x258

    .line 29
    .line 30
    invoke-virtual {p2, p3, p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->put(Ljava/lang/String;Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->a:Landroid/app/Activity;

    .line 38
    .line 39
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->c:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-virtual {p1, p2, p3, v0}, Lcom/auraudio/music/tools/SettingItemTool;->showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$j;->onFail(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    :goto_0
    return-void
.end method
