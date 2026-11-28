.class public final synthetic Lb0/P1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb0/P1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/P1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb0/P1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lb0/P1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lb0/P1;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/P1;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lb0/P1;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, Lb0/P1;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Ld1/a;

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-interface {v2, p0}, Ld1/a;->a(I)V

    .line 16
    .line 17
    .line 18
    check-cast v1, Lla/M1;

    .line 19
    .line 20
    iget-object v1, v1, Lla/M1;->e:LTa/V;

    .line 21
    .line 22
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast v0, Ljava/util/List;

    .line 27
    .line 28
    invoke-virtual {v1, p0, v0}, LTa/V;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast v2, Loi/p;

    .line 35
    .line 36
    check-cast v1, Ljava/lang/String;

    .line 37
    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {v2, v1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 47
    .line 48
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getClassicalHelper()Lk7/d;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget-object v2, Lk7/c;->BUTTON:Lk7/c;

    .line 59
    .line 60
    check-cast v1, Landroid/content/Context;

    .line 61
    .line 62
    check-cast v0, Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p0, v1, v0, v2}, Lk7/d;->e(Landroid/content/Context;Ljava/lang/String;Lk7/c;)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_2
    check-cast v0, Lp1/g1;

    .line 71
    .line 72
    check-cast v1, Lz1/c$d;

    .line 73
    .line 74
    iget-object p0, v1, Lz1/c$d;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, Lz1/o;

    .line 77
    .line 78
    check-cast v2, Lb0/T1;

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    instance-of v1, p0, Lz1/o$b;

    .line 84
    .line 85
    if-eqz v1, :cond_1

    .line 86
    .line 87
    move-object v1, p0

    .line 88
    check-cast v1, Lz1/o$b;

    .line 89
    .line 90
    iget-object v1, v1, Lz1/o$b;->c:Lz1/p;

    .line 91
    .line 92
    if-eqz v1, :cond_0

    .line 93
    .line 94
    invoke-interface {v1, p0}, Lz1/p;->a(Lz1/o;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    :try_start_0
    check-cast p0, Lz1/o$b;

    .line 99
    .line 100
    iget-object p0, p0, Lz1/o$b;->a:Ljava/lang/String;

    .line 101
    .line 102
    invoke-interface {v0, p0}, Lp1/g1;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    instance-of v0, p0, Lz1/o$a;

    .line 107
    .line 108
    if-eqz v0, :cond_2

    .line 109
    .line 110
    move-object v0, p0

    .line 111
    check-cast v0, Lz1/o$a;

    .line 112
    .line 113
    iget-object v0, v0, Lz1/o$a;->c:Lz1/p;

    .line 114
    .line 115
    if-eqz v0, :cond_2

    .line 116
    .line 117
    invoke-interface {v0, p0}, Lz1/p;->a(Lz1/o;)V

    .line 118
    .line 119
    .line 120
    :catch_0
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
