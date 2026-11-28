.class public final synthetic Lׅ/ll0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/list/ListScrollerView;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/list/ListScrollerView;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ll0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ll0;->A:Lcom/maxmpz/widget/list/ListScrollerView;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ll0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ll0;->A:Lcom/maxmpz/widget/list/ListScrollerView;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/maxmpz/widget/list/ListScrollerView;->I:I

    .line 9
    .line 10
    new-instance v0, Lׅ/ml0;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v1, v2}, Lׅ/ml0;-><init>(Lcom/maxmpz/widget/list/ListScrollerView;I)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :pswitch_0
    sget v0, Lcom/maxmpz/widget/list/ListScrollerView;->I:I

    .line 18
    .line 19
    new-instance v0, Lׅ/ml0;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v0, v1, v2}, Lׅ/ml0;-><init>(Lcom/maxmpz/widget/list/ListScrollerView;I)V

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
