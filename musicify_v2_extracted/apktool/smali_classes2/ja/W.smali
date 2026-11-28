.class public final synthetic Lja/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/l;


# direct methods
.method public synthetic constructor <init>(Loi/l;I)V
    .locals 0

    .line 1
    iput p2, p0, Lja/W;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lja/W;->b:Loi/l;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lja/W;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lja/W;->b:Loi/l;

    .line 7
    .line 8
    check-cast p0, LBc/a;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LBc/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LV0/u;

    .line 15
    .line 16
    return-object p0

    .line 17
    :pswitch_0
    iget-object p0, p0, Lja/W;->b:Loi/l;

    .line 18
    .line 19
    check-cast p0, Lbi/d;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lbi/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/lang/Boolean;

    .line 26
    .line 27
    return-object p0

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
