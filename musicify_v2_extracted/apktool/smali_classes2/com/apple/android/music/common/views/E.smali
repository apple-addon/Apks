.class public final Lcom/apple/android/music/common/views/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/views/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/views/E;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/views/E;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/E;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LX0/e;

    .line 8
    .line 9
    const-string p1, "$this$record"

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/common/views/E;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lmh/V;

    .line 17
    .line 18
    iget-object v3, p1, Lmh/V;->a:Lmh/k;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object p1, p1, Lmh/V;->a:Lmh/k;

    .line 24
    .line 25
    iget-object p1, p1, Lmh/k;->i0:Lmh/q$a;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-static {p1}, Lmh/f;->a(Lmh/q;)LV0/v;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    :goto_0
    move-object v8, p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/views/E;->b:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v2, p0

    .line 40
    check-cast v2, Lmh/z;

    .line 41
    .line 42
    invoke-interface {v1}, LX0/e;->c()J

    .line 43
    .line 44
    .line 45
    move-result-wide v6

    .line 46
    const-wide/16 v4, 0x0

    .line 47
    .line 48
    invoke-static/range {v1 .. v8}, Lmh/d;->c(LX0/e;Lmh/z;Lo1/h;JJLV0/v;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/common/views/E;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    iget-object p0, p0, Lcom/apple/android/music/common/views/E;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$4$observer$1;

    .line 63
    .line 64
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
