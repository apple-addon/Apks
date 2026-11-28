.class public final synthetic LVa/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;LH0/h;LH0/h;LH0/h;Lw0/F0;Lz1/X;FLH0/h;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LVa/m;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVa/m;->d:Ljava/lang/Object;

    iput-object p2, p0, LVa/m;->e:Ljava/lang/Object;

    iput-object p3, p0, LVa/m;->f:Ljava/lang/Object;

    iput-object p4, p0, LVa/m;->g:Ljava/lang/Object;

    iput-object p5, p0, LVa/m;->h:Ljava/lang/Object;

    iput-object p6, p0, LVa/m;->j:Ljava/lang/Object;

    iput p7, p0, LVa/m;->b:F

    iput-object p8, p0, LVa/m;->k:Ljava/lang/Object;

    iput p9, p0, LVa/m;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/Pair;Ljava/util/LinkedHashMap;LTa/o;LTa/k0;Lkotlin/Pair;FLV0/n;LV0/n;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LVa/m;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVa/m;->d:Ljava/lang/Object;

    iput-object p2, p0, LVa/m;->f:Ljava/lang/Object;

    iput-object p3, p0, LVa/m;->g:Ljava/lang/Object;

    iput-object p4, p0, LVa/m;->h:Ljava/lang/Object;

    iput-object p5, p0, LVa/m;->e:Ljava/lang/Object;

    iput p6, p0, LVa/m;->b:F

    iput-object p7, p0, LVa/m;->j:Ljava/lang/Object;

    iput-object p8, p0, LVa/m;->k:Ljava/lang/Object;

    iput p9, p0, LVa/m;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LVa/m;->a:I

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
    iget p1, p0, LVa/m;->c:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v10

    .line 22
    iget-object p1, p0, LVa/m;->h:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v5, p1

    .line 25
    check-cast v5, Lw0/F0;

    .line 26
    .line 27
    iget-object p1, p0, LVa/m;->k:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v8, p1

    .line 30
    check-cast v8, LH0/h;

    .line 31
    .line 32
    iget-object p1, p0, LVa/m;->d:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v1, p1

    .line 35
    check-cast v1, LO0/i;

    .line 36
    .line 37
    iget-object p1, p0, LVa/m;->e:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v2, p1

    .line 40
    check-cast v2, LH0/h;

    .line 41
    .line 42
    iget-object p1, p0, LVa/m;->f:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v3, p1

    .line 45
    check-cast v3, LH0/h;

    .line 46
    .line 47
    iget-object p1, p0, LVa/m;->g:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v4, p1

    .line 50
    check-cast v4, LH0/h;

    .line 51
    .line 52
    iget-object p1, p0, LVa/m;->j:Ljava/lang/Object;

    .line 53
    .line 54
    move-object v6, p1

    .line 55
    check-cast v6, Lz1/X;

    .line 56
    .line 57
    iget v7, p0, LVa/m;->b:F

    .line 58
    .line 59
    invoke-static/range {v1 .. v10}, Lw0/U0;->a(LO0/i;LH0/h;LH0/h;LH0/h;Lw0/F0;Lz1/X;FLH0/h;Lz0/n;I)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_0
    move-object v8, p1

    .line 66
    check-cast v8, Lz0/n;

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iget p1, p0, LVa/m;->c:I

    .line 74
    .line 75
    or-int/lit8 p1, p1, 0x1

    .line 76
    .line 77
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    iget-object p1, p0, LVa/m;->d:Ljava/lang/Object;

    .line 82
    .line 83
    move-object v0, p1

    .line 84
    check-cast v0, Lkotlin/Pair;

    .line 85
    .line 86
    iget-object p1, p0, LVa/m;->f:Ljava/lang/Object;

    .line 87
    .line 88
    move-object v1, p1

    .line 89
    check-cast v1, Ljava/util/LinkedHashMap;

    .line 90
    .line 91
    iget-object p1, p0, LVa/m;->g:Ljava/lang/Object;

    .line 92
    .line 93
    move-object v2, p1

    .line 94
    check-cast v2, LTa/o;

    .line 95
    .line 96
    iget-object p1, p0, LVa/m;->h:Ljava/lang/Object;

    .line 97
    .line 98
    move-object v3, p1

    .line 99
    check-cast v3, LTa/k0;

    .line 100
    .line 101
    iget-object p1, p0, LVa/m;->e:Ljava/lang/Object;

    .line 102
    .line 103
    move-object v4, p1

    .line 104
    check-cast v4, Lkotlin/Pair;

    .line 105
    .line 106
    iget-object p1, p0, LVa/m;->j:Ljava/lang/Object;

    .line 107
    .line 108
    move-object v6, p1

    .line 109
    check-cast v6, LV0/n;

    .line 110
    .line 111
    iget-object p1, p0, LVa/m;->k:Ljava/lang/Object;

    .line 112
    .line 113
    move-object v7, p1

    .line 114
    check-cast v7, LV0/n;

    .line 115
    .line 116
    iget v5, p0, LVa/m;->b:F

    .line 117
    .line 118
    invoke-static/range {v0 .. v9}, LVa/u;->a(Lkotlin/Pair;Ljava/util/LinkedHashMap;LTa/o;LTa/k0;Lkotlin/Pair;FLV0/n;LV0/n;Lz0/n;I)V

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
        :pswitch_0
    .end packed-switch
.end method
