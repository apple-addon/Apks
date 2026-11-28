.class public final synthetic LX/f;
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
    iput p4, p0, LX/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LX/f;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LX/f;->d:Ljava/lang/Object;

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
    iget-object v0, p0, LX/f;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LX/f;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LX/f;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LX/f;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Lw0/n4;

    .line 13
    .line 14
    iget-object p0, v2, Lw0/n4;->d:Lx0/v;

    .line 15
    .line 16
    iget-object p0, p0, Lx0/v;->d:Loi/l;

    .line 17
    .line 18
    sget-object v2, Lw0/o4;->Expanded:Lw0/o4;

    .line 19
    .line 20
    invoke-interface {p0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    new-instance p0, Lw0/J2;

    .line 33
    .line 34
    check-cast v1, Lw0/n4;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {p0, v1, v2}, Lw0/J2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    check-cast v0, LNj/G;

    .line 42
    .line 43
    invoke-static {v0, v2, v2, p0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_0
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;->e:I

    .line 50
    .line 51
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    new-instance p0, Lcom/apple/android/music/common/fragment/c;

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/c;-><init>()V

    .line 59
    .line 60
    .line 61
    check-cast v0, Ljava/util/Date;

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/c;->b:Ljava/util/Date;

    .line 66
    .line 67
    :cond_1
    new-instance v0, LI3/z;

    .line 68
    .line 69
    check-cast v1, Lb0/D1;

    .line 70
    .line 71
    invoke-direct {v0, v1}, LI3/z;-><init>(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/c;->a:LI3/z;

    .line 75
    .line 76
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const-class v1, Lcom/apple/android/music/common/fragment/c;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_1
    new-instance p0, LX/C;

    .line 93
    .line 94
    check-cast v2, Lz0/t0;

    .line 95
    .line 96
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    check-cast v2, Loi/r;

    .line 101
    .line 102
    check-cast v0, Lz0/t0;

    .line 103
    .line 104
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Loi/l;

    .line 109
    .line 110
    check-cast v1, Loi/a;

    .line 111
    .line 112
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Ljava/lang/Number;

    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-direct {p0, v2, v0, v1}, LX/C;-><init>(Loi/r;Loi/l;I)V

    .line 123
    .line 124
    .line 125
    return-object p0

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
