.class public final synthetic Lcom/apple/android/music/utils/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/replayinapp/r$c;Lwa/B0;Loi/l;I)V
    .locals 0

    .line 1
    const/4 p4, 0x1

    iput p4, p0, Lcom/apple/android/music/utils/X0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/utils/X0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/utils/X0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/utils/X0;->d:Loi/l;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/x;LF7/r;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/utils/X0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/utils/X0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/utils/X0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/utils/X0;->d:Loi/l;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/utils/X0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/utils/X0;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lwa/B0;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/utils/X0;->d:Loi/l;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/utils/X0;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/replayinapp/r$c;

    .line 27
    .line 28
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/android/music/replayinapp/p;->a(Lcom/apple/android/music/replayinapp/r$c;Lwa/B0;Loi/l;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, Ljava/lang/Long;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    iget-object p1, p0, Lcom/apple/android/music/utils/X0;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, LNj/r0;

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-interface {v0, v6}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/Z0;

    .line 55
    .line 56
    iget-object v3, p0, Lcom/apple/android/music/utils/X0;->d:Loi/l;

    .line 57
    .line 58
    check-cast v3, LF7/r;

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    move-object v4, p2

    .line 62
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/Z0;-><init>(JLF7/r;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, Lcom/apple/android/music/utils/X0;->c:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, Landroidx/lifecycle/x;

    .line 68
    .line 69
    const/4 p2, 0x3

    .line 70
    invoke-static {p0, v6, v6, v0, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    iput-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
