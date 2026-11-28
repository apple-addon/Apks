.class public final synthetic Lcom/apple/android/music/browse/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/browse/m;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, Lcom/apple/android/music/browse/i;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/browse/i;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lcom/apple/android/music/browse/i;->a:I

    iput-object p1, p0, Lcom/apple/android/music/browse/i;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/browse/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    instance-of p1, p2, Lz0/j;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/browse/i;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LH0/o;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    move-object p1, p2

    .line 20
    check-cast p1, Lz0/j;

    .line 21
    .line 22
    iget-object v0, p0, LH0/o;->h:LF/L;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-static {}, LF/Y;->a()LF/L;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, LH0/o;->h:LF/L;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {v0, p1}, LF/L;->k(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LH0/o;->f:LB0/c;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    instance-of p1, p2, Lz0/d1;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    move-object p1, p2

    .line 45
    check-cast p1, Lz0/d1;

    .line 46
    .line 47
    invoke-virtual {p0, p1}, LH0/o;->e(Lz0/d1;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    instance-of p0, p2, Lz0/S0;

    .line 51
    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    check-cast p2, Lz0/S0;

    .line 55
    .line 56
    invoke-virtual {p2}, Lz0/S0;->d()V

    .line 57
    .line 58
    .line 59
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    check-cast p2, Ljava/lang/Float;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lcom/apple/android/music/browse/i;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Lu0/m;

    .line 76
    .line 77
    iget-object p0, p0, Lu0/m;->e:Lz0/z0;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lz0/p1;->o(F)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 86
    .line 87
    check-cast p2, LNj/G;

    .line 88
    .line 89
    iget-object p0, p0, Lcom/apple/android/music/browse/i;->b:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 92
    .line 93
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->b(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :pswitch_2
    check-cast p1, Lz0/n;

    .line 99
    .line 100
    check-cast p2, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    const/4 p2, 0x7

    .line 106
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    iget-object p0, p0, Lcom/apple/android/music/browse/i;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p0, Lcom/apple/android/music/browse/m;

    .line 113
    .line 114
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/browse/m;->b(Lz0/n;I)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
