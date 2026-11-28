.class public final synthetic Lׅ/ag;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Landroid/view/View;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ag;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ag;->A:Landroid/view/View;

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
    iget v0, p0, Lׅ/ag;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/g4;

    .line 7
    .line 8
    new-instance v1, Lׅ/О;

    .line 9
    .line 10
    const/16 v2, 0x9

    .line 11
    .line 12
    iget-object v3, p0, Lׅ/ag;->A:Landroid/view/View;

    .line 13
    .line 14
    invoke-direct {v1, v2, v3}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, v3, v2, v1}, Lׅ/g4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 19
    .line 20
    .line 21
    const-wide/16 v1, 0xfa

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Lׅ/e5;->X(J)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    iget-object v0, p0, Lׅ/ag;->A:Landroid/view/View;

    .line 28
    .line 29
    check-cast v0, Landroid/widget/EditText;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/widget/EditText;->selectAll()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
