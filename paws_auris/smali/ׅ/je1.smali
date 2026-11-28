.class public final synthetic Lׅ/je1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/mg1;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/le1;


# direct methods
.method public synthetic constructor <init>(Lׅ/mg1;Lׅ/le1;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/je1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/je1;->A:Lׅ/mg1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/je1;->X:Lׅ/le1;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/je1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/ne1;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/je1;->A:Lׅ/mg1;

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/je1;->X:Lׅ/le1;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lׅ/ne1;-><init>(Lׅ/mg1;Lׅ/le1;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    new-instance v0, Lׅ/qe1;

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/je1;->A:Lׅ/mg1;

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/je1;->X:Lׅ/le1;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lׅ/qe1;-><init>(Lׅ/mg1;Lׅ/le1;)V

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
