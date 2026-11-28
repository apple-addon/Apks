.class public final LVi/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LVi/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LVi/b;->c:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, LVi/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p1, p0, LVi/b;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Landroidx/lifecycle/H;

    .line 11
    .line 12
    iget-object p0, p0, LVi/b;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget-object v0, p0, LVi/b;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, LVi/c0;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, v0, LVi/c0;->a:Ljava/util/LinkedHashMap;

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, LVi/h;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    :cond_0
    if-ltz p1, :cond_1

    .line 49
    .line 50
    iget-object p0, p0, LVi/b;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, [LVi/h;

    .line 53
    .line 54
    array-length v0, p0

    .line 55
    if-ge p1, v0, :cond_1

    .line 56
    .line 57
    aget-object v0, p0, p1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    sget-object v0, LVi/h;->e:LVi/h;

    .line 61
    .line 62
    :cond_2
    :goto_0
    return-object v0

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
