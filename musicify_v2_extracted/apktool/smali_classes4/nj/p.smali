.class public final Lnj/p;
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
    iput p2, p0, Lnj/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lnj/p;->b:Ljava/lang/Object;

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
    iget v0, p0, Lnj/p;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lyi/Z$a;

    .line 7
    .line 8
    iget-object p0, p0, Lnj/p;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lyi/Z;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lyi/Z$a;-><init>(Lyi/Z;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    iget-object p0, p0, Lnj/p;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lnj/q;

    .line 19
    .line 20
    iget-boolean v0, p0, Lnj/q;->c:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lnj/q;->b:Lsj/j;

    .line 25
    .line 26
    invoke-static {p0}, Lgj/g;->e(LHi/d;)LHi/T;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 36
    .line 37
    :goto_0
    return-object p0

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
