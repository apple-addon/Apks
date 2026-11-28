.class public final synthetic LC3/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC3/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/d;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LC3/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/d;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Le7/a;

    .line 9
    .line 10
    iget-object v0, v0, Le7/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getGuid()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    :cond_0
    const-string v0, ""

    .line 33
    .line 34
    :cond_1
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;

    .line 40
    .line 41
    sget-object v3, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;->Removed:Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    .line 42
    .line 43
    invoke-direct {v2, v3, v1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;-><init>(Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V

    .line 44
    .line 45
    .line 46
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;

    .line 47
    .line 48
    invoke-direct {v1, v0, v2}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, LC3/d;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;->notify(Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_0
    iget-object v0, p0, LC3/d;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lcom/google/firebase/messaging/ImageDownload;

    .line 62
    .line 63
    iget-object p0, p0, LC3/d;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, LVe/l;

    .line 66
    .line 67
    invoke-static {v0, p0}, Lcom/google/firebase/messaging/ImageDownload;->a(Lcom/google/firebase/messaging/ImageDownload;LVe/l;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_1
    iget-object v0, p0, LC3/d;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Lq8/Bb;

    .line 74
    .line 75
    iget-object v1, v0, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {v1}, Landroid/widget/TextView;->getLineCount()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iget-object p0, p0, LC3/d;->b:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

    .line 88
    .line 89
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->a:Ljava/lang/Integer;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->b:Ljava/lang/Integer;

    .line 92
    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->a(Lq8/Bb;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    return-void

    .line 99
    :pswitch_2
    iget-object v0, p0, LC3/d;->b:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, LJ4/G2;

    .line 102
    .line 103
    iget-object v0, v0, LJ4/G2;->g:LJ4/i4;

    .line 104
    .line 105
    iget-object p0, p0, LC3/d;->c:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p0, LJ4/q2$e;

    .line 108
    .line 109
    new-instance v1, LH4/a;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-static {v1}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const/16 v2, 0xb

    .line 119
    .line 120
    const/high16 v3, -0x80000000

    .line 121
    .line 122
    invoke-virtual {v0, p0, v3, v2, v1}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_3
    iget-object v0, p0, LC3/d;->b:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v0, LC3/f;

    .line 129
    .line 130
    iget-object v1, v0, LC3/f;->e:Ljava/lang/Object;

    .line 131
    .line 132
    iget-object p0, p0, LC3/d;->c:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p0, LI3/N;

    .line 135
    .line 136
    invoke-virtual {p0, v1}, LI3/N;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    iput-object p0, v0, LC3/f;->e:Ljava/lang/Object;

    .line 141
    .line 142
    new-instance v1, LC3/e;

    .line 143
    .line 144
    const/4 v2, 0x0

    .line 145
    invoke-direct {v1, v0, v2, p0}, LC3/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object p0, v0, LC3/f;->b:LC3/t;

    .line 149
    .line 150
    invoke-interface {p0}, LC3/t;->getLooper()Landroid/os/Looper;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_3

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_3
    invoke-interface {p0, v1}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 166
    .line 167
    .line 168
    :goto_0
    return-void

    .line 169
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
