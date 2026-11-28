.class public final Lׅ/cj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/cj;->B:I

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/cj;->X:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lׅ/cj;->A:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/cj;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cj;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/ev2;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ev2;->d:Lׅ/nj;

    .line 11
    .line 12
    iget v1, p0, Lׅ/cj;->A:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lׅ/nj;->B(I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lׅ/cj;->X:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/oc2;

    .line 21
    .line 22
    iget v1, p0, Lׅ/cj;->A:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lׅ/oc2;->B(I)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    iget-object v0, p0, Lׅ/cj;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lׅ/xz1;

    .line 31
    .line 32
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lׅ/pl2;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget v1, p0, Lׅ/cj;->A:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lׅ/pl2;->h(I)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
