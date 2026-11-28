.class public final synthetic Lׅ/tz;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/uz;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/uz;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/tz;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/tz;->A:Lׅ/uz;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/uz;Ljava/lang/Throwable;)V
    .locals 0

    .line 2
    const/4 p2, 0x1

    iput p2, p0, Lׅ/tz;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/tz;->A:Lׅ/uz;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/tz;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/tz;->A:Lׅ/uz;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/uz;->В:Lׅ/yu0;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lׅ/tz;->A:Lׅ/uz;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/uz;->В:Lׅ/yu0;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/yu0;->l()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
