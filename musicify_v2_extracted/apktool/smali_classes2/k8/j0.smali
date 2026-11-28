.class public final synthetic Lk8/j0;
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
    iput p2, p0, Lk8/j0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lk8/j0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lk8/j0;->c:Ljava/lang/Object;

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
    iget v0, p0, Lk8/j0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lk8/j0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Loi/l;

    .line 9
    .line 10
    iget-object p0, p0, Lk8/j0;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lj8/C;

    .line 13
    .line 14
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 21
    .line 22
    iget-object v1, p0, Lk8/j0;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lz0/t0;

    .line 25
    .line 26
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lk8/j0;->c:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Loi/a;

    .line 32
    .line 33
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
