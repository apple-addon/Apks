.class public final Lnj/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Loi/a;


# direct methods
.method public synthetic constructor <init>(ILoi/a;)V
    .locals 0

    .line 1
    iput p1, p0, Lnj/i;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lnj/i;->b:Loi/a;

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
    iget v0, p0, Lnj/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lyi/X$a;

    .line 7
    .line 8
    iget-object p0, p0, Lnj/i;->b:Loi/a;

    .line 9
    .line 10
    check-cast p0, Lyi/X;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lyi/X$a;-><init>(Lyi/X;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    iget-object p0, p0, Lnj/i;->b:Loi/a;

    .line 17
    .line 18
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lnj/l;

    .line 23
    .line 24
    instance-of v0, p0, Lnj/a;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    check-cast p0, Lnj/a;

    .line 29
    .line 30
    invoke-virtual {p0}, Lnj/a;->h()Lnj/l;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :cond_0
    return-object p0

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
