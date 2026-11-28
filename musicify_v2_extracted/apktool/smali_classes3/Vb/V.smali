.class public final synthetic LVb/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LN8/d;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LVb/V;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVb/V;->c:Ljava/lang/Object;

    iput-object p2, p0, LVb/V;->b:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lz0/t0;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LVb/V;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LVb/V;->b:Ljava/lang/String;

    iput-object p1, p0, LVb/V;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LVb/V;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LVb/V;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LN8/d;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LVb/V;->b:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, LN8/d;->j(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    iget-object v0, p0, LVb/V;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lz0/t0;

    .line 23
    .line 24
    iget-object p0, p0, LVb/V;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
