.class public final synthetic Lׅ/le;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/le;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/le;->A:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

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
    .locals 2

    .line 1
    iget v0, p0, Lׅ/le;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/le;->A:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-boolean v0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->К()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget-boolean v0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->у()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
