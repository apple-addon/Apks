.class public final synthetic LX6/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p6, p0, LX6/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX6/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LX6/f;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LX6/f;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LX6/f;->e:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LX6/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/16 p1, 0x181

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-object p1, p0, LX6/f;->b:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Lv7/F;

    .line 24
    .line 25
    iget-object p1, p0, LX6/f;->e:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v4, p1

    .line 28
    check-cast v4, Lmh/w;

    .line 29
    .line 30
    iget-object p1, p0, LX6/f;->c:Ljava/lang/Object;

    .line 31
    .line 32
    move-object v2, p1

    .line 33
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 34
    .line 35
    iget-object p0, p0, LX6/f;->d:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    check-cast v3, LB7/c;

    .line 39
    .line 40
    invoke-static/range {v1 .. v6}, Lv7/r;->a(Lv7/F;Lcom/apple/android/music/collection/mediaapi/viewmodel/b;LB7/c;Lmh/w;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    move-object v4, p1

    .line 47
    check-cast v4, Lz0/n;

    .line 48
    .line 49
    check-cast p2, Ljava/lang/Integer;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    iget-object p1, p0, LX6/f;->d:Ljava/lang/Object;

    .line 60
    .line 61
    move-object v2, p1

    .line 62
    check-cast v2, Lz1/c;

    .line 63
    .line 64
    iget-object p1, p0, LX6/f;->e:Ljava/lang/Object;

    .line 65
    .line 66
    move-object v3, p1

    .line 67
    check-cast v3, Loi/a;

    .line 68
    .line 69
    iget-object p1, p0, LX6/f;->b:Ljava/lang/Object;

    .line 70
    .line 71
    move-object v0, p1

    .line 72
    check-cast v0, LO0/i$a;

    .line 73
    .line 74
    iget-object p0, p0, LX6/f;->c:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v1, p0

    .line 77
    check-cast v1, Lcom/apple/android/music/profiles/d0;

    .line 78
    .line 79
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/profiles/e0;->a(LO0/i$a;Lcom/apple/android/music/profiles/d0;Lz1/c;Loi/a;Lz0/n;I)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_1
    move-object v4, p1

    .line 86
    check-cast v4, Lz0/n;

    .line 87
    .line 88
    check-cast p2, Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    const/4 p1, 0x1

    .line 94
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    iget-object p1, p0, LX6/f;->b:Ljava/lang/Object;

    .line 99
    .line 100
    move-object v0, p1

    .line 101
    check-cast v0, Ljava/lang/String;

    .line 102
    .line 103
    iget-object p1, p0, LX6/f;->d:Ljava/lang/Object;

    .line 104
    .line 105
    move-object v2, p1

    .line 106
    check-cast v2, Ljava/util/ArrayList;

    .line 107
    .line 108
    iget-object p1, p0, LX6/f;->e:Ljava/lang/Object;

    .line 109
    .line 110
    move-object v3, p1

    .line 111
    check-cast v3, Loi/l;

    .line 112
    .line 113
    iget-object p0, p0, LX6/f;->c:Ljava/lang/Object;

    .line 114
    .line 115
    move-object v1, p0

    .line 116
    check-cast v1, Ljava/lang/String;

    .line 117
    .line 118
    invoke-static/range {v0 .. v5}, LGj/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Loi/l;Lz0/n;I)V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
