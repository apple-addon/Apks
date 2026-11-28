.class public final synthetic Lׅ/xt1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/zt1;

.field public final synthetic B:I

.field public final synthetic X:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(Lׅ/zt1;III)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/xt1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xt1;->A:Lׅ/zt1;

    .line 4
    .line 5
    iput p2, p0, Lׅ/xt1;->X:I

    .line 6
    .line 7
    iput p3, p0, Lׅ/xt1;->x:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/xt1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xt1;->A:Lׅ/zt1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/lu1;

    .line 11
    .line 12
    iget v1, p0, Lׅ/xt1;->X:I

    .line 13
    .line 14
    iget v2, p0, Lׅ/xt1;->x:I

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Lׅ/lu1;->В(II)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object v0, p0, Lׅ/xt1;->A:Lׅ/zt1;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/lu1;

    .line 25
    .line 26
    iget v1, p0, Lׅ/xt1;->X:I

    .line 27
    .line 28
    iget v2, p0, Lׅ/xt1;->x:I

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Lׅ/lu1;->В(II)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
