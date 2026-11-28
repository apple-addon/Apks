.class public final synthetic LU5/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LU5/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LU5/i;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LU5/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/S;

    .line 7
    .line 8
    const-string v0, "$this$DisposableEffect"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, LN8/c$b;

    .line 14
    .line 15
    invoke-direct {p1}, LN8/c$b;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LU5/i;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p1, LN8/c$b;->a:Ljava/lang/String;

    .line 27
    .line 28
    const-string v1, "ShelfItem"

    .line 29
    .line 30
    iput-object v1, p1, LN8/c$b;->b:Ljava/lang/String;

    .line 31
    .line 32
    sget-object v1, LN8/c;->Companion:LN8/c$c;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, p1, LN8/c$b;->c:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, p1, LN8/c$b;->i:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 54
    .line 55
    .line 56
    move-result-wide v1

    .line 57
    invoke-virtual {p1, v1, v2}, LN8/c$b;->b(J)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p1, LN8/c$b;->h:Ljava/lang/String;

    .line 65
    .line 66
    iget-object p0, p0, LU5/i;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, LN8/d;

    .line 69
    .line 70
    if-eqz p0, :cond_0

    .line 71
    .line 72
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-virtual {p0, p1, v0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_0
    new-instance p0, LS1/o;

    .line 81
    .line 82
    const/4 p1, 0x1

    .line 83
    invoke-direct {p0, p1}, LS1/o;-><init>(I)V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_0
    iget-object p1, p0, LU5/i;->b:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    const/4 v1, 0x1

    .line 93
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_1

    .line 98
    .line 99
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    iget-object p0, p0, LU5/i;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, LPj/c;

    .line 104
    .line 105
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_1
    check-cast p1, Lo5/a;

    .line 112
    .line 113
    const-string v0, "_connection"

    .line 114
    .line 115
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, LU5/i;->b:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, LU5/j;

    .line 121
    .line 122
    iget-object v0, v0, LU5/j;->b:LU5/j$a;

    .line 123
    .line 124
    iget-object p0, p0, LU5/i;->c:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p0, LU5/g;

    .line 127
    .line 128
    invoke-virtual {v0, p1, p0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0

    .line 134
    nop

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
