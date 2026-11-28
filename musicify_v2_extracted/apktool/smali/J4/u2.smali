.class public final synthetic LJ4/u2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/u2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/u2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/u2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LJ4/u2;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LJ4/u2;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LJ4/u2;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 12
    .line 13
    check-cast v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    check-cast v1, LNj/G;

    .line 19
    .line 20
    invoke-static {v1}, LNj/H;->g(LNj/G;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isStateSaved()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    invoke-virtual {v2, p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j1(Lcom/apple/android/music/storeapi/model/BagConfig;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iput-boolean v0, v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->b:Z

    .line 38
    .line 39
    :goto_0
    return-void

    .line 40
    :pswitch_0
    check-cast v2, LQ0/a;

    .line 41
    .line 42
    check-cast v1, Landroid/util/LongSparseArray;

    .line 43
    .line 44
    invoke-static {v2, v1}, LQ0/a$b;->a(LQ0/a;Landroid/util/LongSparseArray;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :pswitch_1
    check-cast v2, LJ4/G2;

    .line 49
    .line 50
    iget-object p0, v2, LJ4/G2;->g:LJ4/i4;

    .line 51
    .line 52
    check-cast v1, LJ4/q2$e;

    .line 53
    .line 54
    new-instance v2, LJ3/v;

    .line 55
    .line 56
    invoke-direct {v2, v0}, LJ3/v;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {v2}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/4 v2, 0x7

    .line 64
    const/high16 v3, -0x80000000

    .line 65
    .line 66
    invoke-virtual {p0, v1, v3, v2, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
