.class public final synthetic LN0/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LN0/l;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, LN0/l;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :pswitch_0
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 14
    .line 15
    new-instance p0, LB9/h;

    .line 16
    .line 17
    invoke-direct {p0}, LB9/h;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LB9/h;->a:Ls9/c;

    .line 21
    .line 22
    const-string v2, "musicAndroid"

    .line 23
    .line 24
    const-string v3, ""

    .line 25
    .line 26
    invoke-interface {v1, v2, v3}, Ls9/c;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, LB9/d;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, LB9/d;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, LC3/b;->d(Loi/p;)Ljava/util/concurrent/CompletableFuture;

    .line 35
    .line 36
    .line 37
    new-instance v1, LB9/f;

    .line 38
    .line 39
    invoke-direct {v1, p0, v0}, LB9/f;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, LC3/b;->d(Loi/p;)Ljava/util/concurrent/CompletableFuture;

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_1
    invoke-static {}, Lcom/apple/android/music/model/notifications/Payload$PayloadType;->a()Lbk/c;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 54
    .line 55
    const-string p0, "Calling Google Play Age Signals failed"

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_3
    sget-object p0, LN0/m;->a:Lz0/E1;

    .line 59
    .line 60
    return-object v0

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
