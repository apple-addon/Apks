.class public final synthetic Lla/A1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Lai/f;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Lmh/w;Ljava/lang/String;LRb/A;LR4/i;LG5/f;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lla/A1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lla/A1;->d:Ljava/lang/Object;

    iput-object p2, p0, Lla/A1;->e:Ljava/lang/Object;

    iput-object p3, p0, Lla/A1;->f:Ljava/lang/Object;

    iput-object p4, p0, Lla/A1;->b:Ljava/lang/String;

    iput-object p5, p0, Lla/A1;->g:Ljava/lang/Object;

    iput-object p6, p0, Lla/A1;->h:Loi/l;

    iput-object p7, p0, Lla/A1;->j:Lai/f;

    iput p8, p0, Lla/A1;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;I)V
    .locals 0

    .line 2
    const/4 p9, 0x1

    iput p9, p0, Lla/A1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lla/A1;->b:Ljava/lang/String;

    iput-object p2, p0, Lla/A1;->d:Ljava/lang/Object;

    iput-object p3, p0, Lla/A1;->e:Ljava/lang/Object;

    iput p4, p0, Lla/A1;->c:I

    iput-object p5, p0, Lla/A1;->f:Ljava/lang/Object;

    iput-object p6, p0, Lla/A1;->g:Ljava/lang/Object;

    iput-object p7, p0, Lla/A1;->h:Loi/l;

    iput-object p8, p0, Lla/A1;->j:Lai/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lla/A1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v9, p1

    .line 7
    check-cast v9, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    iget-object p1, p0, Lla/A1;->f:Ljava/lang/Object;

    .line 20
    .line 21
    move-object v5, p1

    .line 22
    check-cast v5, Ljava/util/List;

    .line 23
    .line 24
    iget-object p1, p0, Lla/A1;->g:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v6, p1

    .line 27
    check-cast v6, Ljava/util/List;

    .line 28
    .line 29
    iget-object v7, p0, Lla/A1;->h:Loi/l;

    .line 30
    .line 31
    iget-object p1, p0, Lla/A1;->j:Lai/f;

    .line 32
    .line 33
    move-object v8, p1

    .line 34
    check-cast v8, Loi/l;

    .line 35
    .line 36
    iget-object v1, p0, Lla/A1;->b:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, p0, Lla/A1;->d:Ljava/lang/Object;

    .line 39
    .line 40
    move-object v2, p1

    .line 41
    check-cast v2, Ljava/util/List;

    .line 42
    .line 43
    iget-object p1, p0, Lla/A1;->e:Ljava/lang/Object;

    .line 44
    .line 45
    move-object v3, p1

    .line 46
    check-cast v3, Ljava/util/List;

    .line 47
    .line 48
    iget v4, p0, Lla/A1;->c:I

    .line 49
    .line 50
    invoke-static/range {v1 .. v10}, Lwa/v;->d(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/List;Ljava/util/List;Loi/l;Loi/l;Lz0/n;I)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_0
    move-object v7, p1

    .line 57
    check-cast v7, Lz0/n;

    .line 58
    .line 59
    check-cast p2, Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget p1, p0, Lla/A1;->c:I

    .line 65
    .line 66
    or-int/lit8 p1, p1, 0x1

    .line 67
    .line 68
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    iget-object p1, p0, Lla/A1;->d:Ljava/lang/Object;

    .line 73
    .line 74
    move-object v0, p1

    .line 75
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 76
    .line 77
    iget-object p1, p0, Lla/A1;->f:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v2, p1

    .line 80
    check-cast v2, Lmh/w;

    .line 81
    .line 82
    iget-object p1, p0, Lla/A1;->g:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v4, p1

    .line 85
    check-cast v4, LRb/A;

    .line 86
    .line 87
    iget-object p1, p0, Lla/A1;->h:Loi/l;

    .line 88
    .line 89
    move-object v5, p1

    .line 90
    check-cast v5, LR4/i;

    .line 91
    .line 92
    iget-object p1, p0, Lla/A1;->j:Lai/f;

    .line 93
    .line 94
    move-object v6, p1

    .line 95
    check-cast v6, LG5/f;

    .line 96
    .line 97
    iget-object p1, p0, Lla/A1;->e:Ljava/lang/Object;

    .line 98
    .line 99
    move-object v1, p1

    .line 100
    check-cast v1, LO0/i;

    .line 101
    .line 102
    iget-object v3, p0, Lla/A1;->b:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static/range {v0 .. v8}, Lla/B1;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Lmh/w;Ljava/lang/String;LRb/A;LR4/i;LG5/f;Lz0/n;I)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
