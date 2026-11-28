.class public final synthetic LTa/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Serializable;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p4, p0, LTa/V;->a:I

    iput-object p1, p0, LTa/V;->c:Ljava/lang/Object;

    iput-object p2, p0, LTa/V;->d:Ljava/lang/Object;

    iput p3, p0, LTa/V;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 1

    .line 2
    const/4 v0, 0x3

    iput v0, p0, LTa/V;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa/V;->c:Ljava/lang/Object;

    iput p2, p0, LTa/V;->b:I

    iput-object p3, p0, LTa/V;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LTa/h;II)V
    .locals 0

    .line 3
    const/4 p4, 0x0

    iput p4, p0, LTa/V;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa/V;->c:Ljava/lang/Object;

    iput-object p2, p0, LTa/V;->d:Ljava/lang/Object;

    iput p3, p0, LTa/V;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lw0/N4;LO0/i;I)V
    .locals 1

    .line 4
    const/4 v0, 0x4

    iput v0, p0, LTa/V;->a:I

    sget-object v0, Lw0/u0;->a:LH0/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa/V;->c:Ljava/lang/Object;

    iput-object p2, p0, LTa/V;->d:Ljava/lang/Object;

    iput p3, p0, LTa/V;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LTa/V;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LTa/V;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, LTa/V;->b:I

    .line 6
    .line 7
    iget p0, p0, LTa/V;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lz0/n;

    .line 13
    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    or-int/lit8 p0, v2, 0x1

    .line 20
    .line 21
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    sget-object p2, Lw0/u0;->a:LH0/h;

    .line 26
    .line 27
    check-cast v1, Lw0/N4;

    .line 28
    .line 29
    check-cast v0, LO0/i;

    .line 30
    .line 31
    invoke-static {v1, v0, p1, p0}, Lw0/T4;->a(Lw0/N4;LO0/i;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    check-cast p2, Ljava/util/List;

    .line 44
    .line 45
    const-string v3, "list"

    .line 46
    .line 47
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast v1, Lla/d;

    .line 51
    .line 52
    iget-object v1, v1, Lla/d;->i:Lla/c0;

    .line 53
    .line 54
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {p2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 63
    .line 64
    invoke-virtual {v1, v2, v0, p0, p1}, Lla/c0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_1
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
    move-result p0

    .line 78
    check-cast v0, LO0/i;

    .line 79
    .line 80
    check-cast v1, Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v1, v0, v2, p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->a(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :pswitch_2
    check-cast p1, Lz0/n;

    .line 88
    .line 89
    check-cast p2, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    or-int/lit8 p0, v2, 0x1

    .line 95
    .line 96
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    check-cast v1, Lkotlin/Pair;

    .line 101
    .line 102
    check-cast v0, LTa/r;

    .line 103
    .line 104
    invoke-static {v1, v0, p1, p0}, LVa/u;->d(Lkotlin/Pair;LTa/r;Lz0/n;I)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_3
    check-cast p1, Lz0/n;

    .line 111
    .line 112
    check-cast p2, Ljava/lang/Integer;

    .line 113
    .line 114
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    const/4 p0, 0x7

    .line 118
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    check-cast v0, LTa/h;

    .line 123
    .line 124
    check-cast v1, Loi/a;

    .line 125
    .line 126
    invoke-static {v1, v0, v2, p1, p0}, LTa/a0;->a(Loi/a;LTa/h;ILz0/n;I)V

    .line 127
    .line 128
    .line 129
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
