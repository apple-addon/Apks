.class public final synthetic Lׅ/at1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/yp1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/at1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/at1;->A:Lׅ/yp1;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/at1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/at1;->A:Lׅ/yp1;

    .line 7
    .line 8
    iget-boolean v1, v0, Lׅ/js1;->С:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Lׅ/ws1;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, v0, v2}, Lׅ/ws1;-><init>(Lׅ/js1;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :pswitch_0
    new-instance v0, Lׅ/ws1;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    iget-object v2, p0, Lׅ/at1;->A:Lׅ/yp1;

    .line 27
    .line 28
    invoke-direct {v0, v2, v1}, Lׅ/ws1;-><init>(Lׅ/js1;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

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
