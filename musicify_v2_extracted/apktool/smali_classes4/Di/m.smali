.class public final LDi/m;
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
    iput p2, p0, LDi/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LDi/m;->b:Ljava/lang/Object;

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
    iget v0, p0, LDi/m;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LDi/m;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/Z;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/a0;->v()Ljava/lang/reflect/Member;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    iget-object p0, p0, LDi/m;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Luj/k0;

    .line 18
    .line 19
    invoke-virtual {p0}, Luj/k0;->g()Luj/g0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :pswitch_1
    iget-object p0, p0, LDi/m;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, LDi/t;

    .line 34
    .line 35
    iget-object p0, p0, LDi/t;->a:LHi/N;

    .line 36
    .line 37
    const-string v0, ""

    .line 38
    .line 39
    const-string v1, "WARNING"

    .line 40
    .line 41
    iget-object p0, p0, LHi/N;->d:LBi/m;

    .line 42
    .line 43
    const-string v2, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version"

    .line 44
    .line 45
    invoke-static {p0, v2, v0, v1}, LFi/f;->a(LBi/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LFi/k;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    new-instance v0, LFi/h;

    .line 63
    .line 64
    invoke-direct {v0, p0}, LFi/h;-><init>(Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    move-object p0, v0

    .line 68
    :goto_0
    return-object p0

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
