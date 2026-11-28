.class public final LH/h0;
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
    iput p2, p0, LH/h0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LH/h0;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget-object v0, p0, LH/h0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LH/h0;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lyi/y;

    .line 9
    .line 10
    invoke-virtual {v0}, Lyi/y;->B()LEi/e;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, LEi/e;->m()Luj/H;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Luj/z;->l()Lnj/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object v1, Lyi/E$c;->DECLARED:Lyi/E$c;

    .line 23
    .line 24
    invoke-virtual {v0, p0, v1}, Lyi/E;->r(Lnj/l;Lyi/E$c;)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast v0, Luj/d0;

    .line 30
    .line 31
    invoke-interface {v0}, Luj/d0;->getType()Luj/z;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "getType(...)"

    .line 36
    .line 37
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_1
    check-cast v0, LHi/d;

    .line 42
    .line 43
    invoke-virtual {v0}, LHi/d;->W()Lnj/l;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    new-instance v2, LHi/a;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-direct {v2, p0, v3}, LHi/a;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Luj/m0;->a:Lwj/i;

    .line 54
    .line 55
    invoke-static {v0}, Lwj/l;->f(LEi/k;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_0

    .line 60
    .line 61
    sget-object p0, Lwj/k;->UNABLE_TO_SUBSTITUTE_TYPE:Lwj/k;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    filled-new-array {v0}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {p0, v0}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    invoke-interface {v0}, LEi/h;->i()Luj/Y;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-static {p0, v1, v2}, Luj/m0;->l(Luj/Y;Lnj/l;Loi/l;)Luj/H;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :goto_0
    return-object p0

    .line 85
    :pswitch_2
    check-cast v0, LI/C0;

    .line 86
    .line 87
    iget-object p0, v0, LI/C0;->d:Lz0/C0;

    .line 88
    .line 89
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
