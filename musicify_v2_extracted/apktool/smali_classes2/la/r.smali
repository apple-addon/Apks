.class public final synthetic Lla/r;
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
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lla/r;->a:I

    iput-object p3, p0, Lla/r;->c:Ljava/lang/Object;

    iput-object p4, p0, Lla/r;->d:Ljava/lang/Object;

    iput p1, p0, Lla/r;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/ArrayList;Ljava/lang/String;II)V
    .locals 0

    .line 2
    const/4 p3, 0x2

    iput p3, p0, Lla/r;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lla/r;->c:Ljava/lang/Object;

    iput-object p2, p0, Lla/r;->d:Ljava/lang/Object;

    iput p4, p0, Lla/r;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    iput v0, p0, Lla/r;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lla/r;->c:Ljava/lang/Object;

    iput p2, p0, Lla/r;->b:I

    iput-object p3, p0, Lla/r;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lla/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    iget p2, p0, Lla/r;->b:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Lla/r;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget-object p0, p0, Lla/r;->d:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Loi/a;

    .line 28
    .line 29
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/replayinapp/e;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    const/4 p2, 0x7

    .line 43
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    iget-object v0, p0, Lla/r;->d:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Ljava/lang/String;

    .line 50
    .line 51
    iget v1, p0, Lla/r;->b:I

    .line 52
    .line 53
    iget-object p0, p0, Lla/r;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-static {p0, v0, p1, p2, v1}, Luc/G;->e(Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 64
    .line 65
    check-cast p2, Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    iget p2, p0, Lla/r;->b:I

    .line 71
    .line 72
    or-int/lit8 p2, p2, 0x1

    .line 73
    .line 74
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    iget-object v0, p0, Lla/r;->c:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v0, Lmh/w;

    .line 81
    .line 82
    iget-object p0, p0, Lla/r;->d:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, Lla/c;

    .line 85
    .line 86
    invoke-static {v0, p0, p1, p2}, Lla/p0;->b(Lmh/w;Lla/c;Lz0/n;I)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    check-cast p2, Ljava/util/List;

    .line 99
    .line 100
    const-string v1, "list"

    .line 101
    .line 102
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lla/r;->c:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v1, Lla/d;

    .line 108
    .line 109
    iget-object v1, v1, Lla/d;->i:Lla/c0;

    .line 110
    .line 111
    iget v2, p0, Lla/r;->b:I

    .line 112
    .line 113
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iget-object p0, p0, Lla/r;->d:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 124
    .line 125
    invoke-virtual {v1, v2, p0, p2, p1}, Lla/c0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
