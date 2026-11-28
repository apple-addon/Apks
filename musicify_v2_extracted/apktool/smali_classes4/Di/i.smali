.class public final LDi/i;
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
    iput p2, p0, LDi/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LDi/i;->b:Ljava/lang/Object;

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
    iget v0, p0, LDi/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lyi/Y$a;

    .line 7
    .line 8
    iget-object p0, p0, LDi/i;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lyi/Y;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lyi/Y$a;-><init>(Lyi/Y;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    new-instance v0, LDi/k$b;

    .line 17
    .line 18
    iget-object p0, p0, LDi/i;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LHi/N;

    .line 21
    .line 22
    invoke-direct {v0, p0}, LDi/k$b;-><init>(LHi/N;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
