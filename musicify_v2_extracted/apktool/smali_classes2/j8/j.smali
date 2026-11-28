.class public final synthetic Lj8/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LS/R0;LH0/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lj8/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj8/j;->b:Ljava/lang/Object;

    iput-object p2, p0, Lj8/j;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/ConcertHubRoomFragment;Lcom/apple/android/music/concerts/x;I)V
    .locals 0

    .line 2
    const/4 p3, 0x0

    iput p3, p0, Lj8/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj8/j;->b:Ljava/lang/Object;

    iput-object p2, p0, Lj8/j;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lj8/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lj8/j;->c:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget p0, p0, Lj8/j;->a:I

    .line 7
    .line 8
    check-cast p1, Lz0/n;

    .line 9
    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 11
    .line 12
    packed-switch p0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    and-int/lit8 p2, p0, 0x3

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    if-eq p2, v3, :cond_0

    .line 23
    .line 24
    move p2, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p2, 0x0

    .line 27
    :goto_0
    and-int/2addr p0, v2

    .line 28
    invoke-interface {p1, p0, p2}, Lz0/n;->s(IZ)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    sget-object p0, Lq0/i1;->b:Lz0/E1;

    .line 35
    .line 36
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lq0/h1;

    .line 41
    .line 42
    iget-object p0, p0, Lq0/h1;->k:Lz1/X;

    .line 43
    .line 44
    new-instance p2, LW/w0;

    .line 45
    .line 46
    check-cast v1, LH0/h;

    .line 47
    .line 48
    check-cast v0, LS/R0;

    .line 49
    .line 50
    invoke-direct {p2, v0, v1}, LW/w0;-><init>(LS/R0;LH0/h;)V

    .line 51
    .line 52
    .line 53
    const v0, 0x9ddf013

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v2, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const/16 v0, 0x30

    .line 61
    .line 62
    invoke-static {p0, p2, p1, v0}, Lq0/g1;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 67
    .line 68
    .line 69
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    sget p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 76
    .line 77
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    check-cast v0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

    .line 82
    .line 83
    check-cast v1, Lcom/apple/android/music/concerts/x;

    .line 84
    .line 85
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->t1(Lcom/apple/android/music/concerts/x;Lz0/n;I)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
