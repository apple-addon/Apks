.class public final synthetic Lb9/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Loi/a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Loi/a;I)V
    .locals 0

    .line 1
    iput p3, p0, Lb9/Y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb9/Y;->c:Loi/a;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lb9/Y;->c:Loi/a;

    .line 2
    .line 3
    iget-object v1, p0, Lb9/Y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb9/Y;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lz0/w0;

    .line 11
    .line 12
    iget-object p0, v1, Lz0/w0;->a:LH0/a;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    check-cast v0, LI/q0;

    .line 22
    .line 23
    invoke-virtual {v0}, LI/q0;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    sget p0, Lb9/Z;->c:I

    .line 30
    .line 31
    check-cast v1, Lb9/Z;

    .line 32
    .line 33
    invoke-virtual {v1}, LYb/f;->dismissAlertDialog()V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
