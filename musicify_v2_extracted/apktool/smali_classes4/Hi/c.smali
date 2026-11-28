.class public final LHi/c;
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
    iput p2, p0, LHi/c;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/c;->b:Ljava/lang/Object;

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
    iget v0, p0, LHi/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LHi/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/y;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, LEi/e;->m()Luj/H;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Luj/z;->l()Lnj/l;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lyi/E$c;->INHERITED:Lyi/E$c;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lyi/E;->r(Lnj/l;Lyi/E$c;)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_0
    new-instance v0, LHi/E;

    .line 30
    .line 31
    iget-object p0, p0, LHi/c;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, LHi/d;

    .line 34
    .line 35
    invoke-direct {v0, p0}, LHi/E;-><init>(LEi/e;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
