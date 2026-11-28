.class public final synthetic Lׅ/g22;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/i22;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/i22;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/g22;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/g22;->A:Lׅ/i22;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/g22;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/g22;->A:Lׅ/i22;

    .line 7
    .line 8
    iget v1, v0, Lׅ/i22;->p:I

    .line 9
    .line 10
    const/4 v2, 0x4

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/j22;->А()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/i22;->Н()V

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, Lׅ/i22;->h:Lcom/auris/widget/StateBus;

    .line 23
    .line 24
    const v2, 0x7f0d00a7

    .line 25
    .line 26
    .line 27
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-virtual {v0, v1, v2, v3}, Lׅ/i22;->О(IZZ)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :pswitch_0
    iget-object v0, p0, Lׅ/g22;->A:Lׅ/i22;

    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/i22;->Р()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
