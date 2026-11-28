.class public final synthetic LSb/T2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lai/f;


# direct methods
.method public synthetic constructor <init>(LSb/R2;ILm1/k;LO0/i;Loi/a;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LSb/T2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/T2;->d:Ljava/lang/Object;

    iput p2, p0, LSb/T2;->b:I

    iput-object p3, p0, LSb/T2;->e:Ljava/lang/Object;

    iput-object p4, p0, LSb/T2;->f:Ljava/lang/Object;

    iput-object p5, p0, LSb/T2;->g:Lai/f;

    iput p6, p0, LSb/T2;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;II)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LSb/T2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/T2;->d:Ljava/lang/Object;

    iput-object p2, p0, LSb/T2;->e:Ljava/lang/Object;

    iput-object p3, p0, LSb/T2;->f:Ljava/lang/Object;

    iput-object p4, p0, LSb/T2;->g:Lai/f;

    iput p5, p0, LSb/T2;->b:I

    iput p6, p0, LSb/T2;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;IILjava/lang/String;LZ2/c;Lla/K;I)V
    .locals 0

    .line 3
    const/4 p7, 0x2

    iput p7, p0, LSb/T2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/T2;->d:Ljava/lang/Object;

    iput p2, p0, LSb/T2;->b:I

    iput p3, p0, LSb/T2;->c:I

    iput-object p4, p0, LSb/T2;->e:Ljava/lang/Object;

    iput-object p5, p0, LSb/T2;->f:Ljava/lang/Object;

    iput-object p6, p0, LSb/T2;->g:Lai/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LSb/T2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v7, p1

    .line 7
    check-cast v7, Lz0/n;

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
    move-result v8

    .line 19
    iget-object p1, p0, LSb/T2;->d:Ljava/lang/Object;

    .line 20
    .line 21
    move-object v1, p1

    .line 22
    check-cast v1, Ljava/util/List;

    .line 23
    .line 24
    iget-object p1, p0, LSb/T2;->f:Ljava/lang/Object;

    .line 25
    .line 26
    move-object v5, p1

    .line 27
    check-cast v5, LZ2/c;

    .line 28
    .line 29
    iget-object p1, p0, LSb/T2;->g:Lai/f;

    .line 30
    .line 31
    move-object v6, p1

    .line 32
    check-cast v6, Lla/K;

    .line 33
    .line 34
    iget v2, p0, LSb/T2;->b:I

    .line 35
    .line 36
    iget v3, p0, LSb/T2;->c:I

    .line 37
    .line 38
    iget-object p0, p0, LSb/T2;->e:Ljava/lang/Object;

    .line 39
    .line 40
    move-object v4, p0

    .line 41
    check-cast v4, Ljava/lang/String;

    .line 42
    .line 43
    invoke-static/range {v1 .. v8}, Lla/f2;->f(Ljava/util/List;IILjava/lang/String;LZ2/c;Lla/K;Lz0/n;I)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_0
    move-object v6, p1

    .line 50
    check-cast v6, Lz0/n;

    .line 51
    .line 52
    check-cast p2, Ljava/lang/Integer;

    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    iget-object p1, p0, LSb/T2;->d:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v0, p1

    .line 61
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 62
    .line 63
    iget-object p1, p0, LSb/T2;->e:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v1, p1

    .line 66
    check-cast v1, Lz0/t0;

    .line 67
    .line 68
    iget-object p1, p0, LSb/T2;->g:Lai/f;

    .line 69
    .line 70
    move-object v3, p1

    .line 71
    check-cast v3, Loi/l;

    .line 72
    .line 73
    iget v4, p0, LSb/T2;->b:I

    .line 74
    .line 75
    iget v5, p0, LSb/T2;->c:I

    .line 76
    .line 77
    iget-object p0, p0, LSb/T2;->f:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v2, p0

    .line 80
    check-cast v2, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 81
    .line 82
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/PageEventMetricsHandlerKt;->a(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;IILz0/n;I)Lkotlin/Unit;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :pswitch_1
    move-object v5, p1

    .line 88
    check-cast v5, Lz0/n;

    .line 89
    .line 90
    check-cast p2, Ljava/lang/Integer;

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    iget p1, p0, LSb/T2;->c:I

    .line 96
    .line 97
    or-int/lit8 p1, p1, 0x1

    .line 98
    .line 99
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    iget-object p1, p0, LSb/T2;->d:Ljava/lang/Object;

    .line 104
    .line 105
    move-object v0, p1

    .line 106
    check-cast v0, LSb/R2;

    .line 107
    .line 108
    iget-object p1, p0, LSb/T2;->e:Ljava/lang/Object;

    .line 109
    .line 110
    move-object v2, p1

    .line 111
    check-cast v2, Lm1/k;

    .line 112
    .line 113
    iget-object p1, p0, LSb/T2;->f:Ljava/lang/Object;

    .line 114
    .line 115
    move-object v3, p1

    .line 116
    check-cast v3, LO0/i;

    .line 117
    .line 118
    iget-object p1, p0, LSb/T2;->g:Lai/f;

    .line 119
    .line 120
    move-object v4, p1

    .line 121
    check-cast v4, Loi/a;

    .line 122
    .line 123
    iget v1, p0, LSb/T2;->b:I

    .line 124
    .line 125
    invoke-static/range {v0 .. v6}, LSb/V2;->a(LSb/R2;ILm1/k;LO0/i;Loi/a;Lz0/n;I)V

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
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
