.class public final LRi/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LRi/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LRi/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/j;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/p;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/p;->r()LEi/b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lyi/p0;->d(LFi/a;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    iget-object p0, p0, LRi/j;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Lz0/t0;

    .line 22
    .line 23
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LV0/y;

    .line 28
    .line 29
    iget-wide v0, p0, LV0/y;->a:J

    .line 30
    .line 31
    new-instance p0, LV0/y;

    .line 32
    .line 33
    invoke-direct {p0, v0, v1}, LV0/y;-><init>(J)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_1
    iget-object p0, p0, LRi/j;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, LU5/x;

    .line 40
    .line 41
    const-string v0, "mli_start"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LU5/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_2
    iget-object p0, p0, LRi/j;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, LRi/n;

    .line 52
    .line 53
    invoke-static {p0}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const/4 v1, 0x0

    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    iget-object p0, p0, LRi/n;->g:LQi/i;

    .line 61
    .line 62
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 63
    .line 64
    iget-object p0, p0, LQi/c;->w:LRe/M;

    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    :cond_0
    return-object v1

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
