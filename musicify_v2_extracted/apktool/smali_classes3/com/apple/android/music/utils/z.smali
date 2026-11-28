.class public final Lcom/apple/android/music/utils/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/utils/C;

.field public final synthetic d:Lcom/apple/android/music/commerce/WebViewModel$b$b;


# direct methods
.method public constructor <init>(ZZLcom/apple/android/music/utils/C;Lcom/apple/android/music/commerce/WebViewModel$b$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/utils/z;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/utils/z;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/utils/z;->c:Lcom/apple/android/music/utils/C;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/utils/z;->d:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;

    .line 2
    .line 3
    const-string v0, "carrierCheck"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isBundlePartner()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    sput-boolean v0, Lcom/apple/android/music/utils/y;->s:Z

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isSuccess()Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->isSuccess()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_7

    .line 29
    .line 30
    sget-boolean v0, Lcom/apple/android/music/utils/y;->s:Z

    .line 31
    .line 32
    if-eqz v0, :cond_7

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_7

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;->UNKNOWN:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 45
    .line 46
    if-eq v0, v1, :cond_7

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierDisplayName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierCodeName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierCodeName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, ""

    .line 59
    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    move-object v0, v1

    .line 63
    :cond_0
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    sget-object v3, Lja/a1;->b:LO2/e$a;

    .line 73
    .line 74
    invoke-virtual {v2, v3, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierDisplayName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-nez v0, :cond_1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    move-object v1, v0

    .line 85
    :goto_0
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sget-object v2, Lja/a1;->c:LO2/e$a;

    .line 90
    .line 91
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_2

    .line 99
    .line 100
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget-object v2, Lja/a1;->e:LO2/e$a;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getFuseCarrierOfferMonths()I

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sget-object v1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;->IN_PILOT:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 121
    .line 122
    if-ne v0, v1, :cond_4

    .line 123
    .line 124
    iget-boolean v0, p0, Lcom/apple/android/music/utils/z;->a:Z

    .line 125
    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    iget-boolean v0, p0, Lcom/apple/android/music/utils/z;->b:Z

    .line 129
    .line 130
    if-eqz v0, :cond_4

    .line 131
    .line 132
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/utils/z;->c:Lcom/apple/android/music/utils/C;

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/utils/C;->a()V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-ne v0, v1, :cond_5

    .line 143
    .line 144
    iget-boolean v0, p0, Lcom/apple/android/music/utils/z;->a:Z

    .line 145
    .line 146
    if-eqz v0, :cond_5

    .line 147
    .line 148
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 149
    .line 150
    sput-object v0, Lja/c;->b0:Ljava/lang/Boolean;

    .line 151
    .line 152
    sget-object v1, Lja/c;->a:Lja/c;

    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    sget-object v2, Lja/c;->O:LO2/e$a;

    .line 162
    .line 163
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/utils/z;->d:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 167
    .line 168
    if-eqz v0, :cond_6

    .line 169
    .line 170
    iget-object v0, v0, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 171
    .line 172
    const-string v1, "javascript:Android.carrierCheckRequestFinished();"

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/utils/z;->c:Lcom/apple/android/music/utils/C;

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierCodeName()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    iget-object p0, p0, Lcom/apple/android/music/utils/C;->a:Lcom/apple/android/music/utils/y;

    .line 183
    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierCheckResponse;->getCarrierStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->e:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->b()V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/utils/z;->c:Lcom/apple/android/music/utils/C;

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/utils/C;->a()V

    .line 197
    .line 198
    .line 199
    return-void
.end method
