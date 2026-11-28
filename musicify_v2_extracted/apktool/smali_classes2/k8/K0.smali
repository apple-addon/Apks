.class public final synthetic Lk8/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lai/f;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lai/f;


# direct methods
.method public synthetic constructor <init>(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;I)V
    .locals 0

    .line 1
    const/4 p8, 0x1

    iput p8, p0, Lk8/K0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lk8/K0;->b:I

    iput-object p2, p0, Lk8/K0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lk8/K0;->d:Ljava/lang/Object;

    iput-object p4, p0, Lk8/K0;->e:Ljava/lang/Object;

    iput-object p5, p0, Lk8/K0;->f:Lai/f;

    iput-object p6, p0, Lk8/K0;->g:Ljava/lang/Object;

    iput-object p7, p0, Lk8/K0;->h:Lai/f;

    return-void
.end method

.method public synthetic constructor <init>(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lk8/K0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk8/K0;->c:Ljava/lang/Object;

    iput-object p2, p0, Lk8/K0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lk8/K0;->e:Ljava/lang/Object;

    iput-object p4, p0, Lk8/K0;->f:Lai/f;

    iput-object p5, p0, Lk8/K0;->g:Ljava/lang/Object;

    iput-object p6, p0, Lk8/K0;->h:Lai/f;

    iput p7, p0, Lk8/K0;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lk8/K0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v8, p1

    .line 7
    check-cast v8, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/16 p1, 0x6001

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v9

    .line 20
    iget-object p1, p0, Lk8/K0;->d:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v3, p1

    .line 23
    check-cast v3, LH0/h;

    .line 24
    .line 25
    iget-object p1, p0, Lk8/K0;->e:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v4, p1

    .line 28
    check-cast v4, LH0/h;

    .line 29
    .line 30
    iget-object p1, p0, Lk8/K0;->f:Lai/f;

    .line 31
    .line 32
    move-object v5, p1

    .line 33
    check-cast v5, LH0/h;

    .line 34
    .line 35
    iget-object p1, p0, Lk8/K0;->g:Ljava/lang/Object;

    .line 36
    .line 37
    move-object v6, p1

    .line 38
    check-cast v6, LS/t1;

    .line 39
    .line 40
    iget-object p1, p0, Lk8/K0;->h:Lai/f;

    .line 41
    .line 42
    move-object v7, p1

    .line 43
    check-cast v7, LH0/h;

    .line 44
    .line 45
    iget v1, p0, Lk8/K0;->b:I

    .line 46
    .line 47
    iget-object p0, p0, Lk8/K0;->c:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v2, p0

    .line 50
    check-cast v2, LH0/h;

    .line 51
    .line 52
    invoke-static/range {v1 .. v9}, Lq0/z0;->c(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;Lz0/n;I)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_0
    move-object v6, p1

    .line 59
    check-cast v6, Lz0/n;

    .line 60
    .line 61
    check-cast p2, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    iget p1, p0, Lk8/K0;->b:I

    .line 67
    .line 68
    or-int/lit8 p1, p1, 0x1

    .line 69
    .line 70
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    iget-object p1, p0, Lk8/K0;->c:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v0, p1

    .line 77
    check-cast v0, LN8/q;

    .line 78
    .line 79
    iget-object p1, p0, Lk8/K0;->d:Ljava/lang/Object;

    .line 80
    .line 81
    move-object v1, p1

    .line 82
    check-cast v1, Ljava/util/Set;

    .line 83
    .line 84
    iget-object p1, p0, Lk8/K0;->e:Ljava/lang/Object;

    .line 85
    .line 86
    move-object v2, p1

    .line 87
    check-cast v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    iget-object p1, p0, Lk8/K0;->f:Lai/f;

    .line 90
    .line 91
    move-object v3, p1

    .line 92
    check-cast v3, Loi/l;

    .line 93
    .line 94
    iget-object p1, p0, Lk8/K0;->g:Ljava/lang/Object;

    .line 95
    .line 96
    move-object v4, p1

    .line 97
    check-cast v4, Loi/a;

    .line 98
    .line 99
    iget-object p0, p0, Lk8/K0;->h:Lai/f;

    .line 100
    .line 101
    move-object v5, p0

    .line 102
    check-cast v5, Loi/a;

    .line 103
    .line 104
    invoke-static/range {v0 .. v7}, Lk8/M0;->b(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V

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
