.class public final Lpa/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lpa/e$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LY9/f;

.field public final c:LY9/e;

.field public final d:Ljava/lang/String;

.field public final e:Lsa/f;

.field public final f:Lpa/d;

.field public g:I

.field public h:Z

.field public i:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LY9/f;LY9/e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpa/e;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lpa/e;->b:LY9/f;

    .line 7
    .line 8
    iput-object p3, p0, Lpa/e;->c:LY9/e;

    .line 9
    .line 10
    const-class p2, Lpa/e;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iput-object p2, p0, Lpa/e;->d:Ljava/lang/String;

    .line 17
    .line 18
    new-instance p2, Lsa/l;

    .line 19
    .line 20
    invoke-direct {p2, p1}, Lsa/l;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Lsa/f;

    .line 24
    .line 25
    new-instance v0, Lpa/e$a;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lpa/e$a;-><init>(Lpa/e;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p1, p2, v0}, Lsa/f;-><init>(Lsa/l;Lpa/e$a;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lpa/e;->e:Lsa/f;

    .line 34
    .line 35
    new-instance p2, Lpa/d;

    .line 36
    .line 37
    invoke-direct {p2, p1, p3}, Lpa/d;-><init>(Lsa/f;LY9/e;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lpa/e;->f:Lpa/d;

    .line 41
    .line 42
    const/4 p1, -0x1

    .line 43
    iput p1, p0, Lpa/e;->g:I

    .line 44
    .line 45
    return-void
.end method

.method public static final a(Lpa/e;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lpa/i;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lpa/i;

    .line 10
    .line 11
    iget v1, v0, Lpa/i;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lpa/i;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lpa/i;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lpa/i;-><init>(Lpa/e;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, v0, Lpa/i;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, Lpa/i;->d:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/i;->a:Lpa/e;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object p0, v0, Lpa/i;->a:Lpa/e;

    .line 57
    .line 58
    iput v3, v0, Lpa/i;->d:I

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Lpa/e;->f(Lgi/c;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v1, :cond_3

    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Float;

    .line 68
    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget-object v0, p0, Lpa/e;->a:Landroid/content/Context;

    .line 76
    .line 77
    const-string v1, "audio"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v1, "null cannot be cast to non-null type android.media.AudioManager"

    .line 84
    .line 85
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    check-cast v0, Landroid/media/AudioManager;

    .line 89
    .line 90
    const/4 v1, 0x3

    .line 91
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    iput v3, p0, Lpa/e;->g:I

    .line 100
    .line 101
    int-to-float p0, v2

    .line 102
    mul-float/2addr p1, p0

    .line 103
    float-to-int p0, p1

    .line 104
    const/4 p1, 0x0

    .line 105
    invoke-virtual {v0, v1, p0, p1}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 106
    .line 107
    .line 108
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0
.end method


# virtual methods
.method public final b(ZLgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, Lpa/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/f;

    .line 7
    .line 8
    iget v1, v0, Lpa/f;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/f;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/f;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/f;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/f;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/f;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/f;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :catch_0
    move-exception p0

    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-object p0, v0, Lpa/f;->b:Lpa/e;

    .line 60
    .line 61
    iget-object p1, v0, Lpa/f;->a:Lpa/e;

    .line 62
    .line 63
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 64
    .line 65
    .line 66
    move-object v6, p1

    .line 67
    move-object p1, p0

    .line 68
    move-object p0, v6

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->AutoPlay:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_1
    move-exception p1

    .line 79
    move-object v6, p1

    .line 80
    move-object p1, p0

    .line 81
    move-object p0, v6

    .line 82
    goto :goto_5

    .line 83
    :cond_4
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->Reset:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 84
    .line 85
    :goto_1
    const-string p2, "newEndAction"

    .line 86
    .line 87
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 91
    .line 92
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    const-string v5, "newBuilder(...)"

    .line 97
    .line 98
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setQueueEndAction(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeQueueEndAction:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 113
    .line 114
    invoke-static {p2, p1}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 119
    .line 120
    iput-object p0, v0, Lpa/f;->a:Lpa/e;

    .line 121
    .line 122
    iput-object p0, v0, Lpa/f;->b:Lpa/e;

    .line 123
    .line 124
    iput v4, v0, Lpa/f;->e:I

    .line 125
    .line 126
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    if-ne p2, v1, :cond_5

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_5
    move-object p1, p0

    .line 134
    :goto_2
    check-cast p2, LNj/N;

    .line 135
    .line 136
    iput-object p0, v0, Lpa/f;->a:Lpa/e;

    .line 137
    .line 138
    iput-object p1, v0, Lpa/f;->b:Lpa/e;

    .line 139
    .line 140
    iput v3, v0, Lpa/f;->e:I

    .line 141
    .line 142
    invoke-interface {p2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 146
    if-ne p2, v1, :cond_6

    .line 147
    .line 148
    :goto_3
    return-object v1

    .line 149
    :cond_6
    move-object v6, p1

    .line 150
    move-object p1, p0

    .line 151
    move-object p0, v6

    .line 152
    :goto_4
    :try_start_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 153
    .line 154
    invoke-virtual {p0, p2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 155
    .line 156
    .line 157
    goto :goto_6

    .line 158
    :goto_5
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 159
    .line 160
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 161
    .line 162
    .line 163
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0
.end method

.method public final c(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lpa/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/g;

    .line 7
    .line 8
    iget v1, v0, Lpa/g;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/g;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/g;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/g;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/g;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/g;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/g;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/g;->b:Lpa/e;

    .line 58
    .line 59
    iget-object p1, v0, Lpa/g;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    :try_start_2
    invoke-static {p1}, Lsa/e;->e(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 79
    .line 80
    iput-object p0, v0, Lpa/g;->a:Lpa/e;

    .line 81
    .line 82
    iput-object p0, v0, Lpa/g;->b:Lpa/e;

    .line 83
    .line 84
    iput v4, v0, Lpa/g;->e:I

    .line 85
    .line 86
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    if-ne p2, v1, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move-object p1, p0

    .line 94
    :goto_1
    check-cast p2, LNj/N;

    .line 95
    .line 96
    iput-object p0, v0, Lpa/g;->a:Lpa/e;

    .line 97
    .line 98
    iput-object p1, v0, Lpa/g;->b:Lpa/e;

    .line 99
    .line 100
    iput v3, v0, Lpa/g;->e:I

    .line 101
    .line 102
    invoke-interface {p2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 106
    if-ne p2, v1, :cond_5

    .line 107
    .line 108
    :goto_2
    return-object v1

    .line 109
    :cond_5
    move-object v5, p1

    .line 110
    move-object p1, p0

    .line 111
    move-object p0, v5

    .line 112
    :goto_3
    :try_start_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 113
    .line 114
    invoke-virtual {p0, p2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 115
    .line 116
    .line 117
    goto :goto_5

    .line 118
    :catch_1
    move-exception p1

    .line 119
    move-object v5, p1

    .line 120
    move-object p1, p0

    .line 121
    move-object p0, v5

    .line 122
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 123
    .line 124
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 125
    .line 126
    .line 127
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method

.method public final d(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lpa/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/h;

    .line 7
    .line 8
    iget v1, v0, Lpa/h;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/h;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/h;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/h;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/h;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/h;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/h;->b:Lpa/e;

    .line 58
    .line 59
    iget-object p1, v0, Lpa/h;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    :try_start_2
    invoke-static {p1}, Lsa/e;->f(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 79
    .line 80
    iput-object p0, v0, Lpa/h;->a:Lpa/e;

    .line 81
    .line 82
    iput-object p0, v0, Lpa/h;->b:Lpa/e;

    .line 83
    .line 84
    iput v4, v0, Lpa/h;->e:I

    .line 85
    .line 86
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    if-ne p2, v1, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move-object p1, p0

    .line 94
    :goto_1
    check-cast p2, LNj/N;

    .line 95
    .line 96
    iput-object p0, v0, Lpa/h;->a:Lpa/e;

    .line 97
    .line 98
    iput-object p1, v0, Lpa/h;->b:Lpa/e;

    .line 99
    .line 100
    iput v3, v0, Lpa/h;->e:I

    .line 101
    .line 102
    invoke-interface {p2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 106
    if-ne p2, v1, :cond_5

    .line 107
    .line 108
    :goto_2
    return-object v1

    .line 109
    :cond_5
    move-object v5, p1

    .line 110
    move-object p1, p0

    .line 111
    move-object p0, v5

    .line 112
    :goto_3
    :try_start_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 113
    .line 114
    invoke-virtual {p0, p2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 115
    .line 116
    .line 117
    goto :goto_5

    .line 118
    :catch_1
    move-exception p1

    .line 119
    move-object v5, p1

    .line 120
    move-object p1, p0

    .line 121
    move-object p0, v5

    .line 122
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 123
    .line 124
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 125
    .line 126
    .line 127
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method

.method public final e(ILgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p2, Lpa/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/j;

    .line 7
    .line 8
    iget v1, v0, Lpa/j;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/j;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/j;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lpa/j;->a:Lpa/e;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object p0, v0, Lpa/j;->a:Lpa/e;

    .line 54
    .line 55
    iput v3, v0, Lpa/j;->d:I

    .line 56
    .line 57
    iget-object p2, p0, Lpa/e;->f:Lpa/d;

    .line 58
    .line 59
    invoke-virtual {p2, p1, v0}, Lpa/d;->d(ILgi/c;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-ne p2, v1, :cond_3

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 67
    .line 68
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 69
    .line 70
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    const-string p1, "queueProtobuf"

    .line 74
    .line 75
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lsa/f;->e:Lra/a;

    .line 79
    .line 80
    invoke-static {p0, p2}, LF2/a;->k(Lra/a;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getQueueIdentifier()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    return-object p2
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lpa/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lpa/k;

    .line 7
    .line 8
    iget v1, v0, Lpa/k;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/k;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lpa/k;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lpa/k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/k;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/k;->a:Lpa/e;

    .line 40
    .line 41
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :catch_0
    move-exception p1

    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p0, v0, Lpa/k;->a:Lpa/e;

    .line 57
    .line 58
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const-string v5, "newBuilder(...)"

    .line 72
    .line 73
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_GetVolume:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 83
    .line 84
    .line 85
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufKt$Dsl$Companion;

    .line 86
    .line 87
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-static {v6, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v6}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufKt$Dsl;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p1, v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setGetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/GetVolumeMessageProtobuf;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget-object v2, p0, Lpa/e;->e:Lsa/f;

    .line 110
    .line 111
    iput-object p0, v0, Lpa/k;->a:Lpa/e;

    .line 112
    .line 113
    iput v4, v0, Lpa/k;->d:I

    .line 114
    .line 115
    invoke-static {p1, v2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v1, :cond_4

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    :goto_1
    check-cast p1, LNj/N;

    .line 123
    .line 124
    iput-object p0, v0, Lpa/k;->a:Lpa/e;

    .line 125
    .line 126
    iput v3, v0, Lpa/k;->d:I

    .line 127
    .line 128
    invoke-interface {p1, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v1, :cond_5

    .line 133
    .line 134
    :goto_2
    return-object v1

    .line 135
    :cond_5
    :goto_3
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_7

    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasGetVolumeResultMessage()Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_7

    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->hasVolume()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_6

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getGetVolumeResultMessage()Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GetVolumeResultMessageProtobuf;->getVolume()F

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    new-instance v0, Ljava/lang/Float;

    .line 169
    .line 170
    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 171
    .line 172
    .line 173
    return-object v0

    .line 174
    :goto_4
    iget-object p0, p0, Lpa/e;->b:LY9/f;

    .line 175
    .line 176
    invoke-virtual {p0, p1}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 177
    .line 178
    .line 179
    :cond_7
    :goto_5
    const/4 p0, 0x0

    .line 180
    return-object p0
.end method

.method public final g(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;Lsa/b;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    iget-object v1, p0, Lpa/e;->e:Lsa/f;

    .line 4
    .line 5
    instance-of v2, v0, Lpa/l;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lpa/l;

    .line 11
    .line 12
    iget v3, v2, Lpa/l;->f:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lpa/l;->f:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lpa/l;

    .line 25
    .line 26
    invoke-direct {v2, p0, v0}, Lpa/l;-><init>(Lpa/e;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v2, Lpa/l;->d:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lpa/l;->f:I

    .line 34
    .line 35
    const/4 v5, 0x2

    .line 36
    const/4 v6, 0x1

    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    if-eq v4, v6, :cond_2

    .line 40
    .line 41
    if-ne v4, v5, :cond_1

    .line 42
    .line 43
    iget-object p0, v2, Lpa/l;->c:Lpa/e;

    .line 44
    .line 45
    iget-object v1, v2, Lpa/l;->b:Lpa/e;

    .line 46
    .line 47
    iget-object v2, v2, Lpa/l;->a:Lpa/e;

    .line 48
    .line 49
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :catch_0
    move-exception v0

    .line 55
    :goto_1
    move-object p0, v0

    .line 56
    goto/16 :goto_8

    .line 57
    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    iget-object p0, v2, Lpa/l;->c:Lpa/e;

    .line 67
    .line 68
    iget-object v1, v2, Lpa/l;->b:Lpa/e;

    .line 69
    .line 70
    iget-object v4, v2, Lpa/l;->a:Lpa/e;

    .line 71
    .line 72
    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 73
    .line 74
    .line 75
    move-object v13, v0

    .line 76
    move-object v0, p0

    .line 77
    move-object p0, v4

    .line 78
    move-object v4, v13

    .line 79
    goto :goto_4

    .line 80
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    :try_start_2
    iget-object v0, v1, Lsa/f;->j:Lpa/a;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    iget-object v0, v0, Lpa/a;->d:Ljava/lang/String;

    .line 94
    .line 95
    :goto_2
    move-object v11, v0

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    const/4 v0, 0x0

    .line 98
    goto :goto_2

    .line 99
    :goto_3
    iget-object v0, p0, Lpa/e;->c:LY9/e;

    .line 100
    .line 101
    invoke-virtual {v0}, LY9/e;->invoke()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    move-object v7, p1

    .line 112
    move-object/from16 v8, p2

    .line 113
    .line 114
    move-object/from16 v9, p3

    .line 115
    .line 116
    move-object/from16 v10, p4

    .line 117
    .line 118
    invoke-static/range {v7 .. v12}, Lsa/e;->i(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;Lsa/b;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object p0, v2, Lpa/l;->a:Lpa/e;

    .line 123
    .line 124
    iput-object p0, v2, Lpa/l;->b:Lpa/e;

    .line 125
    .line 126
    iput-object p0, v2, Lpa/l;->c:Lpa/e;

    .line 127
    .line 128
    iput v6, v2, Lpa/l;->f:I

    .line 129
    .line 130
    invoke-static {v0, v1, v2}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 134
    if-ne v0, v3, :cond_5

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_5
    move-object v1, p0

    .line 138
    move-object v4, v0

    .line 139
    move-object v0, v1

    .line 140
    :goto_4
    :try_start_3
    check-cast v4, LNj/N;

    .line 141
    .line 142
    iput-object p0, v2, Lpa/l;->a:Lpa/e;

    .line 143
    .line 144
    iput-object v1, v2, Lpa/l;->b:Lpa/e;

    .line 145
    .line 146
    iput-object v0, v2, Lpa/l;->c:Lpa/e;

    .line 147
    .line 148
    iput v5, v2, Lpa/l;->f:I

    .line 149
    .line 150
    invoke-interface {v4, v2}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    if-ne v2, v3, :cond_6

    .line 155
    .line 156
    :goto_5
    return-object v3

    .line 157
    :cond_6
    move-object v13, v2

    .line 158
    move-object v2, p0

    .line 159
    move-object p0, v0

    .line 160
    move-object v0, v13

    .line 161
    :goto_6
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 162
    .line 163
    invoke-virtual {p0, v0}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V

    .line 164
    .line 165
    .line 166
    const/4 p0, 0x0

    .line 167
    iput-boolean p0, v2, Lpa/e;->i:Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 168
    .line 169
    goto :goto_9

    .line 170
    :goto_7
    move-object v1, p0

    .line 171
    goto :goto_1

    .line 172
    :catch_1
    move-exception v0

    .line 173
    goto :goto_7

    .line 174
    :goto_8
    iget-object v0, v1, Lpa/e;->b:LY9/f;

    .line 175
    .line 176
    invoke-virtual {v0, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 177
    .line 178
    .line 179
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    .line 181
    return-object p0
.end method

.method public final h(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lpa/e;->f:Lpa/d;

    .line 2
    .line 3
    iget-object p0, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getContentItemList(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p3, Lpa/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lpa/m;

    .line 7
    .line 8
    iget v1, v0, Lpa/m;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/m;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lpa/m;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lpa/m;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/m;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/m;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/m;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-object p0, v0, Lpa/m;->b:Lpa/e;

    .line 59
    .line 60
    iget-object p1, v0, Lpa/m;->a:Lpa/e;

    .line 61
    .line 62
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    .line 64
    .line 65
    move-object v6, p1

    .line 66
    move-object p1, p0

    .line 67
    move-object p0, v6

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :try_start_2
    const-string p3, "contentItemIdToOperateOn"

    .line 73
    .line 74
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 78
    .line 79
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const-string v5, "newBuilder(...)"

    .line 84
    .line 85
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    invoke-virtual {p3, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setContentItemID(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    if-eqz p2, :cond_4

    .line 96
    .line 97
    invoke-virtual {p3, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setInsertAfterContentItemID(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_4
    invoke-virtual {p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ReorderPlaybackQueue:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 105
    .line 106
    invoke-static {p2, p1}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 111
    .line 112
    iput-object p0, v0, Lpa/m;->a:Lpa/e;

    .line 113
    .line 114
    iput-object p0, v0, Lpa/m;->b:Lpa/e;

    .line 115
    .line 116
    iput v4, v0, Lpa/m;->e:I

    .line 117
    .line 118
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    if-ne p3, v1, :cond_5

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    move-object p1, p0

    .line 126
    :goto_1
    check-cast p3, LNj/N;

    .line 127
    .line 128
    iput-object p0, v0, Lpa/m;->a:Lpa/e;

    .line 129
    .line 130
    iput-object p1, v0, Lpa/m;->b:Lpa/e;

    .line 131
    .line 132
    iput v3, v0, Lpa/m;->e:I

    .line 133
    .line 134
    invoke-interface {p3, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 138
    if-ne p3, v1, :cond_6

    .line 139
    .line 140
    :goto_2
    return-object v1

    .line 141
    :cond_6
    move-object v6, p1

    .line 142
    move-object p1, p0

    .line 143
    move-object p0, v6

    .line 144
    :goto_3
    :try_start_3
    check-cast p3, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 145
    .line 146
    invoke-virtual {p0, p3}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 147
    .line 148
    .line 149
    goto :goto_5

    .line 150
    :catch_1
    move-exception p1

    .line 151
    move-object v6, p1

    .line 152
    move-object p1, p0

    .line 153
    move-object p0, v6

    .line 154
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 155
    .line 156
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 157
    .line 158
    .line 159
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0
.end method

.method public final j(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lpa/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lpa/n;

    .line 7
    .line 8
    iget v1, v0, Lpa/n;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/n;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lpa/n;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lpa/n;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/n;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/n;->b:Lpa/e;

    .line 40
    .line 41
    iget-object v0, v0, Lpa/n;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/n;->b:Lpa/e;

    .line 58
    .line 59
    iget-object v2, v0, Lpa/n;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v2

    .line 67
    move-object v2, v5

    .line 68
    goto :goto_1

    .line 69
    :catch_1
    move-exception p0

    .line 70
    move-object v0, v2

    .line 71
    goto :goto_4

    .line 72
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_NextTrack:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 76
    .line 77
    invoke-static {p1}, Lsa/e;->n(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v2, p0, Lpa/e;->e:Lsa/f;

    .line 82
    .line 83
    iput-object p0, v0, Lpa/n;->a:Lpa/e;

    .line 84
    .line 85
    iput-object p0, v0, Lpa/n;->b:Lpa/e;

    .line 86
    .line 87
    iput v3, v0, Lpa/n;->e:I

    .line 88
    .line 89
    invoke-static {p1, v2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-object v2, p1

    .line 97
    move-object p1, p0

    .line 98
    :goto_1
    check-cast v2, LNj/N;

    .line 99
    .line 100
    iput-object p0, v0, Lpa/n;->a:Lpa/e;

    .line 101
    .line 102
    iput-object p1, v0, Lpa/n;->b:Lpa/e;

    .line 103
    .line 104
    iput v4, v0, Lpa/n;->e:I

    .line 105
    .line 106
    invoke-interface {v2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v5, v0

    .line 114
    move-object v0, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v5

    .line 117
    :goto_3
    :try_start_3
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :catch_2
    move-exception p1

    .line 124
    move-object v0, p0

    .line 125
    move-object p0, p1

    .line 126
    :goto_4
    iget-object p1, v0, Lpa/e;->b:LY9/f;

    .line 127
    .line 128
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method

.method public final k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasError()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getError(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/lang/RuntimeException;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getError()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getLocalizedDescription()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lpa/e;->b:LY9/f;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final l(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lpa/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lpa/o;

    .line 7
    .line 8
    iget v1, v0, Lpa/o;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/o;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lpa/o;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lpa/o;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/o;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/o;->b:Lpa/e;

    .line 40
    .line 41
    iget-object v0, v0, Lpa/o;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/o;->b:Lpa/e;

    .line 58
    .line 59
    iget-object v2, v0, Lpa/o;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v2

    .line 67
    move-object v2, v5

    .line 68
    goto :goto_1

    .line 69
    :catch_1
    move-exception p0

    .line 70
    move-object v0, v2

    .line 71
    goto :goto_4

    .line 72
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_Pause:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 76
    .line 77
    invoke-static {p1}, Lsa/e;->n(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v2, p0, Lpa/e;->e:Lsa/f;

    .line 82
    .line 83
    iput-object p0, v0, Lpa/o;->a:Lpa/e;

    .line 84
    .line 85
    iput-object p0, v0, Lpa/o;->b:Lpa/e;

    .line 86
    .line 87
    iput v3, v0, Lpa/o;->e:I

    .line 88
    .line 89
    invoke-static {p1, v2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-object v2, p1

    .line 97
    move-object p1, p0

    .line 98
    :goto_1
    check-cast v2, LNj/N;

    .line 99
    .line 100
    iput-object p0, v0, Lpa/o;->a:Lpa/e;

    .line 101
    .line 102
    iput-object p1, v0, Lpa/o;->b:Lpa/e;

    .line 103
    .line 104
    iput v4, v0, Lpa/o;->e:I

    .line 105
    .line 106
    invoke-interface {v2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v5, v0

    .line 114
    move-object v0, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v5

    .line 117
    :goto_3
    :try_start_3
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :catch_2
    move-exception p1

    .line 124
    move-object v0, p0

    .line 125
    move-object p0, p1

    .line 126
    :goto_4
    iget-object p1, v0, Lpa/e;->b:LY9/f;

    .line 127
    .line 128
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method

.method public final m(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lpa/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lpa/p;

    .line 7
    .line 8
    iget v1, v0, Lpa/p;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/p;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lpa/p;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lpa/p;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/p;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/p;->b:Lpa/e;

    .line 40
    .line 41
    iget-object v0, v0, Lpa/p;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/p;->b:Lpa/e;

    .line 58
    .line 59
    iget-object v2, v0, Lpa/p;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v2

    .line 67
    move-object v2, v5

    .line 68
    goto :goto_1

    .line 69
    :catch_1
    move-exception p0

    .line 70
    move-object v0, v2

    .line 71
    goto :goto_4

    .line 72
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_Play:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 76
    .line 77
    invoke-static {p1}, Lsa/e;->n(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v2, p0, Lpa/e;->e:Lsa/f;

    .line 82
    .line 83
    iput-object p0, v0, Lpa/p;->a:Lpa/e;

    .line 84
    .line 85
    iput-object p0, v0, Lpa/p;->b:Lpa/e;

    .line 86
    .line 87
    iput v3, v0, Lpa/p;->e:I

    .line 88
    .line 89
    invoke-virtual {v2, p1, v0}, Lsa/f;->e(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-object v2, p1

    .line 97
    move-object p1, p0

    .line 98
    :goto_1
    check-cast v2, LNj/N;

    .line 99
    .line 100
    iput-object p0, v0, Lpa/p;->a:Lpa/e;

    .line 101
    .line 102
    iput-object p1, v0, Lpa/p;->b:Lpa/e;

    .line 103
    .line 104
    iput v4, v0, Lpa/p;->e:I

    .line 105
    .line 106
    invoke-interface {v2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v5, v0

    .line 114
    move-object v0, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v5

    .line 117
    :goto_3
    :try_start_3
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :catch_2
    move-exception p1

    .line 124
    move-object v0, p0

    .line 125
    move-object p0, p1

    .line 126
    :goto_4
    iget-object p1, v0, Lpa/e;->b:LY9/f;

    .line 127
    .line 128
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method

.method public final n(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lpa/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lpa/q;

    .line 7
    .line 8
    iget v1, v0, Lpa/q;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/q;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lpa/q;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lpa/q;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/q;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/q;->b:Lpa/e;

    .line 40
    .line 41
    iget-object v0, v0, Lpa/q;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/q;->b:Lpa/e;

    .line 58
    .line 59
    iget-object v2, v0, Lpa/q;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v2

    .line 67
    move-object v2, v5

    .line 68
    goto :goto_1

    .line 69
    :catch_1
    move-exception p0

    .line 70
    move-object v0, v2

    .line 71
    goto :goto_4

    .line 72
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_PreviousTrack:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 76
    .line 77
    invoke-static {p1}, Lsa/e;->n(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v2, p0, Lpa/e;->e:Lsa/f;

    .line 82
    .line 83
    iput-object p0, v0, Lpa/q;->a:Lpa/e;

    .line 84
    .line 85
    iput-object p0, v0, Lpa/q;->b:Lpa/e;

    .line 86
    .line 87
    iput v3, v0, Lpa/q;->e:I

    .line 88
    .line 89
    invoke-static {p1, v2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-object v2, p1

    .line 97
    move-object p1, p0

    .line 98
    :goto_1
    check-cast v2, LNj/N;

    .line 99
    .line 100
    iput-object p0, v0, Lpa/q;->a:Lpa/e;

    .line 101
    .line 102
    iput-object p1, v0, Lpa/q;->b:Lpa/e;

    .line 103
    .line 104
    iput v4, v0, Lpa/q;->e:I

    .line 105
    .line 106
    invoke-interface {v2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v5, v0

    .line 114
    move-object v0, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v5

    .line 117
    :goto_3
    :try_start_3
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :catch_2
    move-exception p1

    .line 124
    move-object v0, p0

    .line 125
    move-object p0, p1

    .line 126
    :goto_4
    iget-object p1, v0, Lpa/e;->b:LY9/f;

    .line 127
    .line 128
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method

.method public final o(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, Lpa/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/r;

    .line 7
    .line 8
    iget v1, v0, Lpa/r;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/r;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/r;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/r;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/r;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/r;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/r;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/r;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-object p0, v0, Lpa/r;->b:Lpa/e;

    .line 59
    .line 60
    iget-object p1, v0, Lpa/r;->a:Lpa/e;

    .line 61
    .line 62
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    .line 64
    .line 65
    move-object v6, p1

    .line 66
    move-object p1, p0

    .line 67
    move-object p0, v6

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :try_start_2
    const-string p2, "contentItemId"

    .line 73
    .line 74
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 78
    .line 79
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const-string v5, "newBuilder(...)"

    .line 84
    .line 85
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setContentItemID(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_RemoveFromPlaybackQueue:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 100
    .line 101
    invoke-static {p2, p1}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 106
    .line 107
    iput-object p0, v0, Lpa/r;->a:Lpa/e;

    .line 108
    .line 109
    iput-object p0, v0, Lpa/r;->b:Lpa/e;

    .line 110
    .line 111
    iput v4, v0, Lpa/r;->e:I

    .line 112
    .line 113
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    if-ne p2, v1, :cond_4

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_4
    move-object p1, p0

    .line 121
    :goto_1
    check-cast p2, LNj/N;

    .line 122
    .line 123
    iput-object p0, v0, Lpa/r;->a:Lpa/e;

    .line 124
    .line 125
    iput-object p1, v0, Lpa/r;->b:Lpa/e;

    .line 126
    .line 127
    iput v3, v0, Lpa/r;->e:I

    .line 128
    .line 129
    invoke-interface {p2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 133
    if-ne p2, v1, :cond_5

    .line 134
    .line 135
    :goto_2
    return-object v1

    .line 136
    :cond_5
    move-object v6, p1

    .line 137
    move-object p1, p0

    .line 138
    move-object p0, v6

    .line 139
    :goto_3
    :try_start_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 140
    .line 141
    invoke-virtual {p0, p2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 142
    .line 143
    .line 144
    goto :goto_5

    .line 145
    :catch_1
    move-exception p1

    .line 146
    move-object v6, p1

    .line 147
    move-object p1, p0

    .line 148
    move-object p0, v6

    .line 149
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 150
    .line 151
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 152
    .line 153
    .line 154
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0
.end method

.method public final p(Ljava/lang/String;Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    instance-of v3, v2, Lpa/s;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lpa/s;

    .line 13
    .line 14
    iget v4, v3, Lpa/s;->f:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lpa/s;->f:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lpa/s;

    .line 27
    .line 28
    invoke-direct {v3, v1, v2}, Lpa/s;-><init>(Lpa/e;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Lpa/s;->d:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lpa/s;->f:I

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x4

    .line 39
    const/4 v8, 0x3

    .line 40
    const/4 v9, 0x2

    .line 41
    const/4 v10, 0x1

    .line 42
    if-eqz v5, :cond_5

    .line 43
    .line 44
    if-eq v5, v10, :cond_4

    .line 45
    .line 46
    if-eq v5, v9, :cond_3

    .line 47
    .line 48
    if-eq v5, v8, :cond_2

    .line 49
    .line 50
    if-ne v5, v7, :cond_1

    .line 51
    .line 52
    iget-object v0, v3, Lpa/s;->c:Lpa/e;

    .line 53
    .line 54
    iget-object v1, v3, Lpa/s;->b:Lpa/e;

    .line 55
    .line 56
    iget-object v3, v3, Lpa/s;->a:Lpa/e;

    .line 57
    .line 58
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :catch_0
    move-exception v0

    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v0

    .line 74
    :cond_2
    iget-object v0, v3, Lpa/s;->c:Lpa/e;

    .line 75
    .line 76
    iget-object v1, v3, Lpa/s;->b:Lpa/e;

    .line 77
    .line 78
    iget-object v5, v3, Lpa/s;->a:Lpa/e;

    .line 79
    .line 80
    :try_start_1
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 81
    .line 82
    .line 83
    move-object/from16 v19, v2

    .line 84
    .line 85
    move-object v2, v1

    .line 86
    move-object v1, v5

    .line 87
    move-object/from16 v5, v19

    .line 88
    .line 89
    goto/16 :goto_3

    .line 90
    .line 91
    :cond_3
    iget-object v0, v3, Lpa/s;->c:Lpa/e;

    .line 92
    .line 93
    iget-object v1, v3, Lpa/s;->b:Lpa/e;

    .line 94
    .line 95
    iget-object v3, v3, Lpa/s;->a:Lpa/e;

    .line 96
    .line 97
    :try_start_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 98
    .line 99
    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :cond_4
    iget-object v0, v3, Lpa/s;->c:Lpa/e;

    .line 103
    .line 104
    iget-object v1, v3, Lpa/s;->b:Lpa/e;

    .line 105
    .line 106
    iget-object v5, v3, Lpa/s;->a:Lpa/e;

    .line 107
    .line 108
    :try_start_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 109
    .line 110
    .line 111
    move-object/from16 v19, v2

    .line 112
    .line 113
    move-object v2, v1

    .line 114
    move-object v1, v5

    .line 115
    move-object/from16 v5, v19

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    invoke-static/range {p3 .. p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    iget-object v2, v1, Lpa/e;->c:LY9/e;

    .line 128
    .line 129
    const/4 v5, 0x0

    .line 130
    iget-object v11, v1, Lpa/e;->e:Lsa/f;

    .line 131
    .line 132
    if-eqz v0, :cond_9

    .line 133
    .line 134
    :try_start_4
    const-string v12, "ra."

    .line 135
    .line 136
    invoke-static {v0, v12, v6}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 137
    .line 138
    .line 139
    move-result v12

    .line 140
    if-ne v12, v10, :cond_9

    .line 141
    .line 142
    iget-boolean v7, v1, Lpa/e;->h:Z

    .line 143
    .line 144
    iget-object v8, v11, Lsa/f;->j:Lpa/a;

    .line 145
    .line 146
    if-eqz v8, :cond_6

    .line 147
    .line 148
    iget-object v5, v8, Lpa/a;->d:Ljava/lang/String;

    .line 149
    .line 150
    :cond_6
    invoke-virtual {v2}, LY9/e;->invoke()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    invoke-static {v0, v7, v5, v2}, Lsa/e;->k(Ljava/lang/String;ZLjava/lang/String;Z)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iput-object v1, v3, Lpa/s;->a:Lpa/e;

    .line 165
    .line 166
    iput-object v1, v3, Lpa/s;->b:Lpa/e;

    .line 167
    .line 168
    iput-object v1, v3, Lpa/s;->c:Lpa/e;

    .line 169
    .line 170
    iput v10, v3, Lpa/s;->f:I

    .line 171
    .line 172
    invoke-static {v0, v11, v3}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 176
    if-ne v2, v4, :cond_7

    .line 177
    .line 178
    goto/16 :goto_4

    .line 179
    .line 180
    :cond_7
    move-object v0, v1

    .line 181
    move-object v5, v2

    .line 182
    move-object v2, v0

    .line 183
    :goto_1
    :try_start_5
    check-cast v5, LNj/N;

    .line 184
    .line 185
    iput-object v1, v3, Lpa/s;->a:Lpa/e;

    .line 186
    .line 187
    iput-object v2, v3, Lpa/s;->b:Lpa/e;

    .line 188
    .line 189
    iput-object v0, v3, Lpa/s;->c:Lpa/e;

    .line 190
    .line 191
    iput v9, v3, Lpa/s;->f:I

    .line 192
    .line 193
    invoke-interface {v5, v3}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v3
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 197
    if-ne v3, v4, :cond_8

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_8
    move-object/from16 v19, v3

    .line 201
    .line 202
    move-object v3, v1

    .line 203
    move-object v1, v2

    .line 204
    move-object/from16 v2, v19

    .line 205
    .line 206
    :goto_2
    :try_start_6
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 207
    .line 208
    invoke-virtual {v0, v2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V

    .line 209
    .line 210
    .line 211
    goto :goto_6

    .line 212
    :catch_1
    move-exception v0

    .line 213
    move-object v1, v2

    .line 214
    goto :goto_7

    .line 215
    :cond_9
    iget-boolean v14, v1, Lpa/e;->h:Z

    .line 216
    .line 217
    iget-object v0, v11, Lsa/f;->j:Lpa/a;

    .line 218
    .line 219
    if-eqz v0, :cond_a

    .line 220
    .line 221
    iget-object v5, v0, Lpa/a;->d:Ljava/lang/String;

    .line 222
    .line 223
    :cond_a
    move-object/from16 v16, v5

    .line 224
    .line 225
    invoke-virtual {v2}, LY9/e;->invoke()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    check-cast v0, Ljava/lang/Boolean;

    .line 230
    .line 231
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 232
    .line 233
    .line 234
    move-result v17

    .line 235
    iget-boolean v0, v1, Lpa/e;->i:Z

    .line 236
    .line 237
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 238
    .line 239
    .line 240
    move-result-object v18

    .line 241
    move-object/from16 v12, p2

    .line 242
    .line 243
    move-object/from16 v13, p3

    .line 244
    .line 245
    move-object/from16 v15, p4

    .line 246
    .line 247
    invoke-static/range {v12 .. v18}, Lsa/e;->j(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    iput-object v1, v3, Lpa/s;->a:Lpa/e;

    .line 252
    .line 253
    iput-object v1, v3, Lpa/s;->b:Lpa/e;

    .line 254
    .line 255
    iput-object v1, v3, Lpa/s;->c:Lpa/e;

    .line 256
    .line 257
    iput v8, v3, Lpa/s;->f:I

    .line 258
    .line 259
    invoke-static {v0, v11, v3}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 263
    if-ne v2, v4, :cond_b

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_b
    move-object v0, v1

    .line 267
    move-object v5, v2

    .line 268
    move-object v2, v0

    .line 269
    :goto_3
    :try_start_7
    check-cast v5, LNj/N;

    .line 270
    .line 271
    iput-object v1, v3, Lpa/s;->a:Lpa/e;

    .line 272
    .line 273
    iput-object v2, v3, Lpa/s;->b:Lpa/e;

    .line 274
    .line 275
    iput-object v0, v3, Lpa/s;->c:Lpa/e;

    .line 276
    .line 277
    iput v7, v3, Lpa/s;->f:I

    .line 278
    .line 279
    invoke-interface {v5, v3}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v3
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 283
    if-ne v3, v4, :cond_c

    .line 284
    .line 285
    :goto_4
    return-object v4

    .line 286
    :cond_c
    move-object/from16 v19, v3

    .line 287
    .line 288
    move-object v3, v1

    .line 289
    move-object v1, v2

    .line 290
    move-object/from16 v2, v19

    .line 291
    .line 292
    :goto_5
    :try_start_8
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 293
    .line 294
    invoke-virtual {v0, v2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V

    .line 295
    .line 296
    .line 297
    :goto_6
    iput-boolean v6, v3, Lpa/e;->i:Z
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    .line 298
    .line 299
    goto :goto_8

    .line 300
    :goto_7
    iget-object v1, v1, Lpa/e;->b:LY9/f;

    .line 301
    .line 302
    invoke-virtual {v1, v0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 303
    .line 304
    .line 305
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    return-object v0
.end method

.method public final q(DLgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, Lpa/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lpa/t;

    .line 7
    .line 8
    iget v1, v0, Lpa/t;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/t;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/t;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lpa/t;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lpa/t;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/t;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/t;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/t;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/t;->b:Lpa/e;

    .line 58
    .line 59
    iget-object p1, v0, Lpa/t;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :try_start_2
    invoke-static {p1, p2}, Lsa/e;->h(D)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 76
    .line 77
    iput-object p0, v0, Lpa/t;->a:Lpa/e;

    .line 78
    .line 79
    iput-object p0, v0, Lpa/t;->b:Lpa/e;

    .line 80
    .line 81
    iput v4, v0, Lpa/t;->e:I

    .line 82
    .line 83
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    if-ne p3, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object p1, p0

    .line 91
    :goto_1
    check-cast p3, LNj/N;

    .line 92
    .line 93
    iput-object p0, v0, Lpa/t;->a:Lpa/e;

    .line 94
    .line 95
    iput-object p1, v0, Lpa/t;->b:Lpa/e;

    .line 96
    .line 97
    iput v3, v0, Lpa/t;->e:I

    .line 98
    .line 99
    invoke-interface {p3, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 103
    if-ne p3, v1, :cond_5

    .line 104
    .line 105
    :goto_2
    return-object v1

    .line 106
    :cond_5
    move-object v5, p1

    .line 107
    move-object p1, p0

    .line 108
    move-object p0, v5

    .line 109
    :goto_3
    :try_start_3
    check-cast p3, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 110
    .line 111
    invoke-virtual {p0, p3}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :catch_1
    move-exception p1

    .line 116
    move-object v5, p1

    .line 117
    move-object p1, p0

    .line 118
    move-object p0, v5

    .line 119
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 120
    .line 121
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 122
    .line 123
    .line 124
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method

.method public final r(FLgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lpa/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/u;

    .line 7
    .line 8
    iget v1, v0, Lpa/u;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/u;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/u;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/u;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/u;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/u;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/u;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/u;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/u;->b:Lpa/e;

    .line 58
    .line 59
    iget-object p1, v0, Lpa/u;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :try_start_2
    invoke-static {p1}, Lsa/e;->l(F)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 76
    .line 77
    iput-object p0, v0, Lpa/u;->a:Lpa/e;

    .line 78
    .line 79
    iput-object p0, v0, Lpa/u;->b:Lpa/e;

    .line 80
    .line 81
    iput v4, v0, Lpa/u;->e:I

    .line 82
    .line 83
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-ne p2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object p1, p0

    .line 91
    :goto_1
    check-cast p2, LNj/N;

    .line 92
    .line 93
    iput-object p0, v0, Lpa/u;->a:Lpa/e;

    .line 94
    .line 95
    iput-object p1, v0, Lpa/u;->b:Lpa/e;

    .line 96
    .line 97
    iput v3, v0, Lpa/u;->e:I

    .line 98
    .line 99
    invoke-interface {p2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 103
    if-ne p2, v1, :cond_5

    .line 104
    .line 105
    :goto_2
    return-object v1

    .line 106
    :cond_5
    move-object v5, p1

    .line 107
    move-object p1, p0

    .line 108
    move-object p0, v5

    .line 109
    :goto_3
    :try_start_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 110
    .line 111
    invoke-virtual {p0, p2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :catch_1
    move-exception p1

    .line 116
    move-object v5, p1

    .line 117
    move-object p1, p0

    .line 118
    move-object p0, v5

    .line 119
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 120
    .line 121
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 122
    .line 123
    .line 124
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method

.method public final s(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Lpa/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lpa/v;

    .line 7
    .line 8
    iget v1, v0, Lpa/v;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/v;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/v;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lpa/v;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lpa/v;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/v;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/v;->b:Lpa/e;

    .line 40
    .line 41
    iget-object p1, v0, Lpa/v;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/v;->b:Lpa/e;

    .line 58
    .line 59
    iget-object p1, v0, Lpa/v;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :try_start_2
    invoke-static {p1}, Lsa/e;->g(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p2, p0, Lpa/e;->e:Lsa/f;

    .line 76
    .line 77
    iput-object p0, v0, Lpa/v;->a:Lpa/e;

    .line 78
    .line 79
    iput-object p0, v0, Lpa/v;->b:Lpa/e;

    .line 80
    .line 81
    iput v4, v0, Lpa/v;->e:I

    .line 82
    .line 83
    invoke-static {p1, p2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-ne p2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object p1, p0

    .line 91
    :goto_1
    check-cast p2, LNj/N;

    .line 92
    .line 93
    iput-object p0, v0, Lpa/v;->a:Lpa/e;

    .line 94
    .line 95
    iput-object p1, v0, Lpa/v;->b:Lpa/e;

    .line 96
    .line 97
    iput v3, v0, Lpa/v;->e:I

    .line 98
    .line 99
    invoke-interface {p2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 103
    if-ne p2, v1, :cond_5

    .line 104
    .line 105
    :goto_2
    return-object v1

    .line 106
    :cond_5
    move-object v5, p1

    .line 107
    move-object p1, p0

    .line 108
    move-object p0, v5

    .line 109
    :goto_3
    :try_start_3
    check-cast p2, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 110
    .line 111
    invoke-virtual {p0, p2}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :catch_1
    move-exception p1

    .line 116
    move-object v5, p1

    .line 117
    move-object p1, p0

    .line 118
    move-object p0, v5

    .line 119
    :goto_4
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 120
    .line 121
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 122
    .line 123
    .line 124
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method

.method public final t(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Lpa/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lpa/w;

    .line 7
    .line 8
    iget v1, v0, Lpa/w;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lpa/w;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lpa/w;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lpa/w;-><init>(Lpa/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lpa/w;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lpa/w;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lpa/w;->b:Lpa/e;

    .line 40
    .line 41
    iget-object v0, v0, Lpa/w;->a:Lpa/e;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :catch_0
    move-exception p0

    .line 48
    goto :goto_4

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lpa/w;->b:Lpa/e;

    .line 58
    .line 59
    iget-object v2, v0, Lpa/w;->a:Lpa/e;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 62
    .line 63
    .line 64
    move-object v5, p1

    .line 65
    move-object p1, p0

    .line 66
    move-object p0, v2

    .line 67
    move-object v2, v5

    .line 68
    goto :goto_1

    .line 69
    :catch_1
    move-exception p0

    .line 70
    move-object v0, v2

    .line 71
    goto :goto_4

    .line 72
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :try_start_2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_Stop:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 76
    .line 77
    invoke-static {p1}, Lsa/e;->n(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v2, p0, Lpa/e;->e:Lsa/f;

    .line 82
    .line 83
    iput-object p0, v0, Lpa/w;->a:Lpa/e;

    .line 84
    .line 85
    iput-object p0, v0, Lpa/w;->b:Lpa/e;

    .line 86
    .line 87
    iput v3, v0, Lpa/w;->e:I

    .line 88
    .line 89
    invoke-static {p1, v2, v0}, LGj/f;->n(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/f;Lgi/c;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-object v2, p1

    .line 97
    move-object p1, p0

    .line 98
    :goto_1
    check-cast v2, LNj/N;

    .line 99
    .line 100
    iput-object p0, v0, Lpa/w;->a:Lpa/e;

    .line 101
    .line 102
    iput-object p1, v0, Lpa/w;->b:Lpa/e;

    .line 103
    .line 104
    iput v4, v0, Lpa/w;->e:I

    .line 105
    .line 106
    invoke-interface {v2, v0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 110
    if-ne v0, v1, :cond_5

    .line 111
    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v5, v0

    .line 114
    move-object v0, p0

    .line 115
    move-object p0, p1

    .line 116
    move-object p1, v5

    .line 117
    :goto_3
    :try_start_3
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lpa/e;->k(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_5

    .line 123
    :catch_2
    move-exception p1

    .line 124
    move-object v0, p0

    .line 125
    move-object p0, p1

    .line 126
    :goto_4
    iget-object p1, v0, Lpa/e;->b:LY9/f;

    .line 127
    .line 128
    invoke-virtual {p1, p0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method
