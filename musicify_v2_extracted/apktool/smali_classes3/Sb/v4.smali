.class public final synthetic LSb/v4;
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
    iput p4, p0, LSb/v4;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/v4;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LSb/v4;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LSb/v4;->d:Ljava/lang/Object;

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
    .locals 7

    .line 1
    iget v0, p0, LSb/v4;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/apple/android/music/ui/modal/y0;

    .line 7
    .line 8
    iget-object v0, p0, LSb/v4;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v3, v0}, Lcom/apple/android/music/ui/modal/y0;-><init>(Ljava/util/ArrayList;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/apple/android/music/ui/modal/O0;

    .line 16
    .line 17
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 18
    .line 19
    iget-object v0, p0, LSb/v4;->c:Ljava/lang/Object;

    .line 20
    .line 21
    move-object v5, v0

    .line 22
    check-cast v5, Lcom/apple/android/music/ui/modal/b1;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/16 v6, 0x14

    .line 26
    .line 27
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;I)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LSb/v4;->d:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Loi/l;

    .line 33
    .line 34
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_0
    new-instance v0, LSb/w4;

    .line 41
    .line 42
    iget-object v1, p0, LSb/v4;->d:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, LO/p;

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-direct {v0, v1, v2}, LSb/w4;-><init>(LO/p;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x3

    .line 51
    iget-object v3, p0, LSb/v4;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v3, LNj/G;

    .line 54
    .line 55
    invoke-static {v3, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LSb/v4;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, LSb/m4;

    .line 61
    .line 62
    iget-object p0, p0, LSb/m4;->b:Loi/a;

    .line 63
    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
