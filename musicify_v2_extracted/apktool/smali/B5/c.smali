.class public final LB5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;
.implements LJd/b;
.implements Ltg/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LEe/d;LXd/e;)V
    .locals 0

    const/4 p1, 0x1

    iput p1, p0, LB5/c;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LB5/c;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LB5/c;->a:I

    const-string v0, "workDatabase"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB5/c;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LB5/c;->a:I

    iput-object p1, p0, LB5/c;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object p0, p0, LB5/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lmg/a;

    .line 4
    .line 5
    const-string v0, "clx"

    .line 6
    .line 7
    const-string v1, "_ae"

    .line 8
    .line 9
    invoke-interface {p0, v0, v1, p1}, Lmg/a;->a(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LB5/c;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LB5/c;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LLe/o;

    .line 10
    .line 11
    check-cast p2, LVe/l;

    .line 12
    .line 13
    check-cast v1, LPe/a;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lne/b;->n()[Lje/d;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object v2, LPe/C;->a:Lje/d;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    array-length v4, p0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v4, v3

    .line 30
    :goto_0
    move v5, v3

    .line 31
    :goto_1
    if-ge v5, v4, :cond_2

    .line 32
    .line 33
    aget-object v6, p0, v5

    .line 34
    .line 35
    invoke-static {v6, v2}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    if-ltz v5, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    add-int/2addr v5, v0

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move v0, v3

    .line 47
    :goto_2
    iget-object p0, p1, LLe/o;->h0:LLe/n;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    iget-object p0, p0, LLe/n;->a:LLe/v;

    .line 52
    .line 53
    iget-object p1, p0, LLe/v;->a:LLe/w;

    .line 54
    .line 55
    invoke-virtual {p1}, Lne/b;->r()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, LLe/v;->a()LLe/h;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iget-object p1, v1, Lke/f;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p0, p1}, LLe/h;->w0(Ljava/lang/String;)Landroid/location/Location;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    iget-object p0, p0, LLe/n;->a:LLe/v;

    .line 70
    .line 71
    iget-object p1, p0, LLe/v;->a:LLe/w;

    .line 72
    .line 73
    invoke-virtual {p1}, Lne/b;->r()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, LLe/v;->a()LLe/h;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-interface {p0}, LLe/h;->l()Landroid/location/Location;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :goto_3
    invoke-virtual {p2, p0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_0
    check-cast p1, LEe/t;

    .line 89
    .line 90
    check-cast p2, LVe/l;

    .line 91
    .line 92
    new-instance p0, LEe/c;

    .line 93
    .line 94
    invoke-direct {p0, p2}, LEe/c;-><init>(LVe/l;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, LEe/v;

    .line 102
    .line 103
    check-cast v1, LXd/e;

    .line 104
    .line 105
    invoke-virtual {p1}, LEe/a;->s()Landroid/os/Parcel;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    sget v0, LEe/q;->a:I

    .line 110
    .line 111
    invoke-virtual {p2, p0}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p2, v1}, LEe/q;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 115
    .line 116
    .line 117
    const/4 p0, 0x2

    .line 118
    invoke-virtual {p1, p2, p0}, LEe/a;->A(Landroid/os/Parcel;I)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    nop

    .line 123
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public get()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LB5/c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJd/c;

    .line 4
    .line 5
    iget-object p0, p0, LJd/c;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 17
    .line 18
    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method
