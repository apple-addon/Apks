.class public final Lsj/d;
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
    iput p2, p0, Lsj/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lsj/d;->b:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Lsj/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lsj/d;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/a0$b;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lyi/a0;->x()LEi/U;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, LEi/U;->getGetter()LHi/U;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lyi/a0$a;->w()Lyi/a0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lyi/a0;->x()LEi/U;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object v0, LFi/g$a;->a:LFi/g$a$a;

    .line 33
    .line 34
    invoke-static {p0, v0}, Lgj/g;->c(LEi/U;LFi/g;)LHi/U;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_0
    return-object v0

    .line 39
    :pswitch_0
    iget-object p0, p0, Lsj/d;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lsj/j;

    .line 42
    .line 43
    iget-object v0, p0, Lsj/j;->e:LYi/b;

    .line 44
    .line 45
    iget v1, v0, LYi/b;->c:I

    .line 46
    .line 47
    const/4 v2, 0x4

    .line 48
    and-int/2addr v1, v2

    .line 49
    if-ne v1, v2, :cond_1

    .line 50
    .line 51
    iget-object v1, p0, Lsj/j;->x:Lqj/n;

    .line 52
    .line 53
    iget-object v1, v1, Lqj/n;->b:Laj/c;

    .line 54
    .line 55
    iget v0, v0, LYi/b;->f:I

    .line 56
    .line 57
    invoke-static {v1, v0}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0}, Lsj/j;->U()Lsj/j$a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sget-object v1, LMi/c;->FROM_DESERIALIZATION:LMi/c;

    .line 66
    .line 67
    invoke-virtual {p0, v0, v1}, Lsj/j$a;->g(Ldj/f;LMi/a;)LEi/h;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    instance-of v0, p0, LEi/e;

    .line 72
    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    check-cast p0, LEi/e;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    const/4 p0, 0x0

    .line 79
    :goto_0
    return-object p0

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
