.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->b4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/online/sony/SonyVipData;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/online/sony/SonyVipData;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Lcom/auraudio/music/online/sony/SonyVipData;)Lcom/auraudio/music/online/sony/SonyVipData;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyVipData;->getSonyVipTypeList()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/util/List;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyVipData;->getSonyVipTypeList()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyVipData;->getSonyVipTypeList()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 51
    .line 52
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/util/List;Ljava/util/List;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyVipData;->getSonyVipTypeList()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/util/List;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    const/4 v0, 0x2

    .line 82
    if-ge p1, v0, :cond_1

    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Lh6/a0;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Lh6/a0;->F1(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->P3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Lh6/W;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 114
    .line 115
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const/4 v1, 0x1

    .line 120
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcom/auraudio/music/online/sony/SonyVipTypeInfo;

    .line 125
    .line 126
    invoke-virtual {p1, v0}, Lh6/W;->F1(Lcom/auraudio/music/online/sony/SonyVipTypeInfo;)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 130
    .line 131
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/util/List;)V

    .line 136
    .line 137
    .line 138
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 139
    .line 140
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->Q3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_3

    .line 149
    .line 150
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 151
    .line 152
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Lcom/auraudio/music/online/sony/SonyVipData;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyVipData;->getPageUrl()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->R3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 164
    .line 165
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->S3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Landroid/webkit/WebView;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 170
    .line 171
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->Q3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->T3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/SonyVipData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$a;->a(Lcom/auraudio/music/online/sony/SonyVipData;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
