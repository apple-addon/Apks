.class public final synthetic Lb9/y;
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
    iput p2, p0, Lb9/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/y;->c:Ljava/lang/Object;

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
    .locals 9

    .line 1
    iget-object v0, p0, Lb9/y;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb9/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb9/y;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Loi/l;

    .line 11
    .line 12
    check-cast v0, Lz0/t0;

    .line 13
    .line 14
    invoke-static {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->f(Loi/l;Lz0/t0;)Lkotlin/Unit;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast v1, LT0/o;

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    invoke-interface {v1, p0}, LT0/o;->x(Z)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    sget-object v0, LJ9/a$a;->START:LJ9/a$a;

    .line 40
    .line 41
    invoke-interface {p0, v0}, LJ9/a;->t(LJ9/a$a;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_1
    sget p0, Lb9/x;->j:I

    .line 48
    .line 49
    move-object v3, v1

    .line 50
    check-cast v3, Lb9/x;

    .line 51
    .line 52
    iget-object p0, v3, Lb9/x;->g:Lz0/C0;

    .line 53
    .line 54
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    move-object v5, p0

    .line 59
    check-cast v5, Ljava/lang/String;

    .line 60
    .line 61
    if-nez v5, :cond_1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userEmail()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v3}, Lb9/x;->A1()I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    invoke-virtual {v3, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    filled-new-array {p0, v4}, [Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const v1, 0x7f140912

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v1, p0}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    const-string p0, "getString(...)"

    .line 96
    .line 97
    invoke-static {v7, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const-string v1, "getViewLifecycleOwner(...)"

    .line 105
    .line 106
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    new-instance v2, Lb9/A;

    .line 114
    .line 115
    const/4 v8, 0x0

    .line 116
    move-object v6, v0

    .line 117
    check-cast v6, Lw0/W4;

    .line 118
    .line 119
    invoke-direct/range {v2 .. v8}, Lb9/A;-><init>(Lb9/x;Ljava/lang/String;Ljava/lang/String;Lw0/W4;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 120
    .line 121
    .line 122
    const/4 v0, 0x3

    .line 123
    const/4 v1, 0x0

    .line 124
    invoke-static {p0, v1, v1, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 125
    .line 126
    .line 127
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
