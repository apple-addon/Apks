.class public final synthetic LS/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lj8/C;I)V
    .locals 0

    .line 1
    const/4 p2, 0x2

    iput p2, p0, LS/O;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/O;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LS/O;->a:I

    iput-object p1, p0, LS/O;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LS/O;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 7
    .line 8
    check-cast p2, Landroid/content/Context;

    .line 9
    .line 10
    const-string p2, "<unused var>"

    .line 11
    .line 12
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LS/O;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lw9/Q;

    .line 18
    .line 19
    invoke-virtual {p0}, Lw9/Q;->G0()V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 26
    .line 27
    check-cast p2, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    const/4 p2, 0x1

    .line 33
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    iget-object p0, p0, LS/O;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lj8/C;

    .line 40
    .line 41
    invoke-static {p0, p1, p2}, Lk8/A1;->a(Lj8/C;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 48
    .line 49
    check-cast p2, Ljava/lang/Integer;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const p2, 0x27b3a34e

    .line 55
    .line 56
    .line 57
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, LS/O;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Le0/d;

    .line 63
    .line 64
    iget-object p0, p0, Le0/d;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-interface {p1}, Lz0/n;->J()V

    .line 67
    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_2
    check-cast p1, Lz0/n;

    .line 71
    .line 72
    check-cast p2, Ljava/lang/Integer;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    and-int/lit8 v0, p2, 0x3

    .line 79
    .line 80
    const/4 v1, 0x2

    .line 81
    const/4 v2, 0x1

    .line 82
    if-eq v0, v1, :cond_0

    .line 83
    .line 84
    move v0, v2

    .line 85
    goto :goto_0

    .line 86
    :cond_0
    const/4 v0, 0x0

    .line 87
    :goto_0
    and-int/2addr p2, v2

    .line 88
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-eqz p2, :cond_1

    .line 93
    .line 94
    sget-object p2, LS/d0;->a:LS/d0;

    .line 95
    .line 96
    const/4 v0, 0x6

    .line 97
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object p0, p0, LS/O;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, LH0/h;

    .line 104
    .line 105
    invoke-virtual {p0, p2, p1, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 110
    .line 111
    .line 112
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
