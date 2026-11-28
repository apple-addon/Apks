.class public final synthetic LZ2/c;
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
    iput p2, p0, LZ2/c;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LZ2/c;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, LZ2/c;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, LZ2/c;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LZ2/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-object v4, p2

    .line 13
    check-cast v4, Ljava/util/List;

    .line 14
    .line 15
    const-string p1, "list"

    .line 16
    .line 17
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LZ2/c;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Lla/d;

    .line 23
    .line 24
    iget-object v1, p1, Lla/d;->h:Lla/b0;

    .line 25
    .line 26
    iget p1, p0, LZ2/c;->b:I

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    const-string v2, "TOP_SONGS"

    .line 33
    .line 34
    iget-object p0, p0, LZ2/c;->d:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v3, p0

    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual/range {v1 .. v6}, Lla/b0;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    iget p2, p0, LZ2/c;->b:I

    .line 53
    .line 54
    or-int/lit8 p2, p2, 0x1

    .line 55
    .line 56
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    iget-object v0, p0, LZ2/c;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lz1/c;

    .line 63
    .line 64
    iget-object p0, p0, LZ2/c;->d:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, Ljava/util/List;

    .line 67
    .line 68
    invoke-static {v0, p0, p1, p2}, Lb0/h;->a(Lz1/c;Ljava/util/List;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 75
    .line 76
    check-cast p2, Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    iget p2, p0, LZ2/c;->b:I

    .line 82
    .line 83
    or-int/lit8 p2, p2, 0x1

    .line 84
    .line 85
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    iget-object v0, p0, LZ2/c;->c:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Landroid/widget/RemoteViews;

    .line 92
    .line 93
    iget-object p0, p0, LZ2/c;->d:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p0, LX2/s;

    .line 96
    .line 97
    invoke-static {v0, p0, p1, p2}, LZ2/f;->b(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
