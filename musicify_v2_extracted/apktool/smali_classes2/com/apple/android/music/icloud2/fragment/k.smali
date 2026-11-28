.class public final Lcom/apple/android/music/icloud2/fragment/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;


# direct methods
.method public constructor <init>(Lz0/t0;ZLcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;Z",
            "Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/k;->a:Lz0/t0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/icloud2/fragment/k;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/k;->c:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/icloud2/fragment/k;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v13, p2

    .line 8
    .line 9
    check-cast v13, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$PreferenceCard"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v13}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v13}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->f:I

    .line 43
    .line 44
    iget-object v1, v0, Lcom/apple/android/music/icloud2/fragment/k;->a:Lz0/t0;

    .line 45
    .line 46
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Ljava/lang/String;

    .line 51
    .line 52
    const v3, -0x410ec641

    .line 53
    .line 54
    .line 55
    invoke-interface {v13, v3}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 67
    .line 68
    if-nez v3, :cond_2

    .line 69
    .line 70
    if-ne v4, v5, :cond_3

    .line 71
    .line 72
    :cond_2
    new-instance v4, Lb9/W;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    invoke-direct {v4, v1, v3}, Lb9/W;-><init>(Lz0/t0;I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v13, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    move-object v3, v4

    .line 82
    check-cast v3, Loi/l;

    .line 83
    .line 84
    invoke-interface {v13}, Lz0/n;->J()V

    .line 85
    .line 86
    .line 87
    iget-boolean v4, v0, Lcom/apple/android/music/icloud2/fragment/k;->b:Z

    .line 88
    .line 89
    if-eqz v4, :cond_4

    .line 90
    .line 91
    const v4, 0x7f140536

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    const v4, 0x7f140537

    .line 96
    .line 97
    .line 98
    :goto_1
    invoke-static {v13, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    const v4, -0x410e8b35

    .line 103
    .line 104
    .line 105
    invoke-interface {v13, v4}, Lz0/n;->P(I)V

    .line 106
    .line 107
    .line 108
    iget-object v4, v0, Lcom/apple/android/music/icloud2/fragment/k;->c:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 109
    .line 110
    invoke-interface {v13, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/k;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 115
    .line 116
    invoke-interface {v13, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    or-int/2addr v6, v8

    .line 121
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    or-int/2addr v6, v8

    .line 126
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    if-nez v6, :cond_5

    .line 131
    .line 132
    if-ne v8, v5, :cond_6

    .line 133
    .line 134
    :cond_5
    new-instance v8, Lb9/X;

    .line 135
    .line 136
    invoke-direct {v8, v4, v0, v1}, Lb9/X;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Lz0/t0;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v13, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    move-object v11, v8

    .line 143
    check-cast v11, Loi/a;

    .line 144
    .line 145
    invoke-interface {v13}, Lz0/n;->J()V

    .line 146
    .line 147
    .line 148
    const/4 v15, 0x0

    .line 149
    const/16 v16, 0x45c

    .line 150
    .line 151
    const/4 v4, 0x0

    .line 152
    const/4 v5, 0x0

    .line 153
    const/4 v6, 0x0

    .line 154
    const/4 v8, 0x0

    .line 155
    const/4 v9, 0x3

    .line 156
    const/4 v10, 0x7

    .line 157
    const/4 v12, 0x0

    .line 158
    const/high16 v14, 0x6c00000

    .line 159
    .line 160
    invoke-static/range {v2 .. v16}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 161
    .line 162
    .line 163
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object v0
.end method
