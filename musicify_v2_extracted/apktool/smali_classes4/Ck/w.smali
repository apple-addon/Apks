.class public final synthetic LCk/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;I)V
    .locals 0

    .line 1
    iput p2, p0, LCk/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/w;->b:Lz0/t0;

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
    iget v0, p0, LCk/w;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LCk/w;->b:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LTa/a;

    .line 13
    .line 14
    iget-object p0, p0, LTa/a;->a:Ljava/lang/Enum;

    .line 15
    .line 16
    check-cast p0, LTa/e;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget-object v0, LSb/T4;->NONE:LSb/T4;

    .line 20
    .line 21
    iget-object p0, p0, LCk/w;->b:Lz0/t0;

    .line 22
    .line 23
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_1
    iget-object p0, p0, LCk/w;->b:Lz0/t0;

    .line 30
    .line 31
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, LU0/c;

    .line 36
    .line 37
    iget-wide v0, p0, LU0/c;->a:J

    .line 38
    .line 39
    new-instance p0, LU0/c;

    .line 40
    .line 41
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
