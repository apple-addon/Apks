.class public final synthetic LQ9/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LQ9/o;->a:I

    iput-object p3, p0, LQ9/o;->b:Ljava/lang/Object;

    iput-object p4, p0, LQ9/o;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Integer;[I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LQ9/o;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ9/o;->b:Ljava/lang/Object;

    iput-object p2, p0, LQ9/o;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LQ9/o;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LQ9/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget p0, p0, LQ9/o;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lz0/n;

    .line 12
    .line 13
    check-cast p2, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->d:I

    .line 19
    .line 20
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v1, Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/radio3/e;

    .line 27
    .line 28
    invoke-virtual {v1, v0, p1, p0}, Lcom/apple/android/music/radio3/RadioScheduleFragment;->t1(Lcom/apple/android/music/radio3/e;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, [Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    const-string p2, "maskSet"

    .line 43
    .line 44
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    array-length p2, p1

    .line 48
    const/4 v3, 0x0

    .line 49
    :goto_0
    if-ge v3, p2, :cond_3

    .line 50
    .line 51
    aget-object v4, p1, v3

    .line 52
    .line 53
    iget v5, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->c:I

    .line 54
    .line 55
    move-object v6, v1

    .line 56
    check-cast v6, Ljava/lang/Integer;

    .line 57
    .line 58
    if-nez v6, :cond_0

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-eq v5, v6, :cond_2

    .line 66
    .line 67
    :goto_1
    if-eqz p0, :cond_1

    .line 68
    .line 69
    const/high16 v5, 0x3f800000    # 1.0f

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    const/4 v5, 0x0

    .line 73
    :goto_2
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    const/4 v6, 0x0

    .line 78
    move-object v7, v0

    .line 79
    check-cast v7, [I

    .line 80
    .line 81
    invoke-virtual {v4, v7, v6, v5}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b([I[FLjava/lang/Float;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    add-int/2addr v3, v2

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    check-cast v1, Ljava/util/List;

    .line 101
    .line 102
    check-cast v0, LO0/i;

    .line 103
    .line 104
    invoke-static {p0, v0, v1, p1}, LQ9/q;->b(ILO0/i;Ljava/util/List;Lz0/n;)V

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
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
