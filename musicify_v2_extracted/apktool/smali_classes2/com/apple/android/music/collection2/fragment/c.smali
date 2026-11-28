.class public final synthetic Lcom/apple/android/music/collection2/fragment/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection2/fragment/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/c;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/c;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/c;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/collection2/fragment/c;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, LSa/e0;

    .line 12
    .line 13
    check-cast v1, LF7/e;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, LF7/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_0
    new-instance p0, Lcom/apple/android/music/library/fragments/h$a;

    .line 22
    .line 23
    check-cast v2, Lw0/n4;

    .line 24
    .line 25
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/library/fragments/h$a;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    check-cast v1, LNj/G;

    .line 30
    .line 31
    invoke-static {v1, v0, v0, p0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance v0, Lcom/apple/android/music/browse/l;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/browse/l;-><init>(Lw0/n4;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_1
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 47
    .line 48
    check-cast v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-nez p0, :cond_0

    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast v2, LB7/e;

    .line 64
    .line 65
    iget-object v1, v2, LB7/e;->a:Lz0/C0;

    .line 66
    .line 67
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, LB7/d;

    .line 72
    .line 73
    if-eqz v2, :cond_1

    .line 74
    .line 75
    invoke-interface {v2}, LB7/d;->getTitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    goto :goto_0

    .line 80
    :cond_1
    move-object v2, v0

    .line 81
    :goto_0
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, LB7/d;

    .line 86
    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    invoke-interface {v1}, LB7/d;->a()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_2
    invoke-virtual {p0, v2, v0}, Lo7/E;->N0(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    :goto_1
    return-object p0

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
