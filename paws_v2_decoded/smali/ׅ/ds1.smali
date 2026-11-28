.class public final synthetic Lׅ/ds1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/kj1;


# instance fields
.field public final synthetic A:Lׅ/lo1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ds1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ds1;->A:Lׅ/lo1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final х(IF)V
    .locals 12

    .line 1
    iget p2, p0, Lׅ/ds1;->B:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ds1;->A:Lׅ/lo1;

    .line 7
    .line 8
    iget-object v0, v1, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    sget-object p2, Lׅ/p20;->s:Lׅ/pt1;

    .line 11
    .line 12
    iget v4, p2, Lׅ/zf0;->А:I

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    const v2, 0x7f0d00d5

    .line 16
    .line 17
    .line 18
    move v3, p1

    .line 19
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    move v3, p1

    .line 24
    iget-object v7, p0, Lׅ/ds1;->A:Lׅ/lo1;

    .line 25
    .line 26
    iget-object v6, v7, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    sget-object p1, Lׅ/p20;->r:Lׅ/pt1;

    .line 29
    .line 30
    iget v9, p1, Lׅ/zf0;->А:I

    .line 31
    .line 32
    const/4 v11, 0x0

    .line 33
    const v8, 0x7f0d00d5

    .line 34
    .line 35
    .line 36
    move v10, v3

    .line 37
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
