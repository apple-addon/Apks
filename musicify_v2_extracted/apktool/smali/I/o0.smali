.class public final synthetic LI/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/p;


# direct methods
.method public synthetic constructor <init>(ILoi/p;)V
    .locals 0

    .line 1
    iput p1, p0, LI/o0;->a:I

    .line 2
    .line 3
    iput-object p2, p0, LI/o0;->b:Loi/p;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LI/o0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Li1/x;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p1, v0}, LOc/c;->m(Li1/x;Z)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    new-instance v2, LU0/c;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1}, LU0/c;-><init>(J)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LI/o0;->b:Loi/p;

    .line 19
    .line 20
    invoke-interface {p0, p1, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Li1/x;->a()V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, LI/k;

    .line 30
    .line 31
    iget-object v0, p1, LI/k;->e:Lz0/C0;

    .line 32
    .line 33
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v1, LI/i1;->a:LI/T0;

    .line 38
    .line 39
    iget-object p1, p1, LI/k;->f:LI/s;

    .line 40
    .line 41
    iget-object v1, v1, LI/T0;->b:Loi/l;

    .line 42
    .line 43
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p0, p0, LI/o0;->b:Loi/p;

    .line 48
    .line 49
    invoke-interface {p0, v0, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
