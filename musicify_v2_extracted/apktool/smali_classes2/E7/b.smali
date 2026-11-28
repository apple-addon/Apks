.class public final synthetic LE7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LE7/b;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LE7/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lgk/g;

    .line 7
    .line 8
    const-string p0, "$this$Json"

    .line 9
    .line 10
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    iput-boolean p0, p1, Lgk/g;->c:Z

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p1, Lgk/g;->b:Z

    .line 18
    .line 19
    iput-boolean p0, p1, Lgk/g;->d:Z

    .line 20
    .line 21
    iput-boolean v0, p1, Lgk/g;->e:Z

    .line 22
    .line 23
    iput-boolean p0, p1, Lgk/g;->g:Z

    .line 24
    .line 25
    iput-boolean p0, p1, Lgk/g;->a:Z

    .line 26
    .line 27
    new-instance p0, Lik/e;

    .line 28
    .line 29
    invoke-direct {p0}, Lik/e;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 33
    .line 34
    const-class v1, Lcom/apple/android/music/model/notifications/Payload;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lik/b;

    .line 41
    .line 42
    invoke-direct {v3, v2}, Lik/b;-><init>(Lvi/d;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, Lcom/apple/android/music/model/notifications/Payload;->Companion:Lcom/apple/android/music/model/notifications/Payload$Companion;

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/model/notifications/Payload$Companion;->serializer()Lbk/c;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v3, v1, v2}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 56
    .line 57
    .line 58
    const-class v1, Lcom/apple/android/music/model/notifications/PUPayload;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/apple/android/music/model/notifications/PUPayload;->Companion:Lcom/apple/android/music/model/notifications/PUPayload$Companion;

    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/PUPayload$Companion;->serializer()Lbk/c;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v3, v0, v1}, Lik/b;->c(Lvi/d;Lbk/c;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, p0}, Lik/b;->a(Lik/e;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lik/e;->a()Lik/c;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    iput-object p0, p1, Lgk/g;->k:Lik/c;

    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    invoke-static {p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->c(I)Ljava/lang/CharSequence;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_1
    check-cast p1, LX2/s$b;

    .line 97
    .line 98
    instance-of p0, p1, Lg3/E;

    .line 99
    .line 100
    if-nez p0, :cond_1

    .line 101
    .line 102
    instance-of p0, p1, Lg3/r;

    .line 103
    .line 104
    if-nez p0, :cond_1

    .line 105
    .line 106
    instance-of p0, p1, LZ2/I;

    .line 107
    .line 108
    if-nez p0, :cond_1

    .line 109
    .line 110
    instance-of p0, p1, LZ2/h;

    .line 111
    .line 112
    if-eqz p0, :cond_0

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_0
    const/4 p0, 0x0

    .line 116
    goto :goto_1

    .line 117
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 118
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
    :pswitch_2
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_3
    check-cast p1, Ljava/lang/String;

    .line 127
    .line 128
    if-eqz p1, :cond_2

    .line 129
    .line 130
    sget-object p0, Li7/j;->INSTANCE:Li7/j;

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    goto :goto_2

    .line 137
    :cond_2
    const/4 p0, 0x0

    .line 138
    :goto_2
    return-object p0

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
