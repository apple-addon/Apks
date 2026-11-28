.class public final synthetic LX/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX/v;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LX/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX/v;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/room/a$a;

    .line 9
    .line 10
    iget-object p0, p0, LX/v;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroidx/room/a$a;->a(Ljava/lang/String;)Lo5/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "PRAGMA query_only = 1"

    .line 19
    .line 20
    invoke-static {v0, p0}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    iget-object v0, p0, LX/v;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, LX/d;

    .line 27
    .line 28
    invoke-virtual {v0}, LX/U;->c()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    new-instance v1, LX/y;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v1, v0, v2}, LX/y;-><init>(LX/d;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    iget-object p0, p0, LX/v;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, LNj/G;

    .line 44
    .line 45
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
