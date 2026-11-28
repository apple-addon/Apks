.class public final LEi/Y;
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
    iput p2, p0, LEi/Y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LEi/Y;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, LEi/Y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LEi/Y;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/y$a;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/y$a;->b()LEi/e;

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
    iget-object p0, p0, LEi/Y;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LHi/H;

    .line 22
    .line 23
    iget-object v0, p0, LHi/H;->c:LHi/N;

    .line 24
    .line 25
    invoke-virtual {v0}, LHi/N;->L0()V

    .line 26
    .line 27
    .line 28
    iget-object v0, v0, LHi/N;->l:Lai/t;

    .line 29
    .line 30
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, LHi/r;

    .line 35
    .line 36
    iget-object p0, p0, LHi/H;->d:Ldj/c;

    .line 37
    .line 38
    invoke-static {v0, p0}, LEi/N;->g(LEi/J;Ldj/c;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :pswitch_1
    iget-object p0, p0, LEi/Y;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, LEi/Z;

    .line 46
    .line 47
    iget-object v0, p0, LEi/Z;->b:Loi/l;

    .line 48
    .line 49
    iget-object p0, p0, LEi/Z;->c:Lvj/g;

    .line 50
    .line 51
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lnj/l;

    .line 56
    .line 57
    return-object p0

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
