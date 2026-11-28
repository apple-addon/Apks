.class public final synthetic Lׅ/rr1;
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
    iput p2, p0, Lׅ/rr1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/rr1;->A:Lׅ/yp1;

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
    iget v0, p0, Lׅ/rr1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/rr1;->A:Lׅ/yp1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/js1;->a()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget-boolean v0, Lׅ/w9;->А:Z

    .line 13
    .line 14
    sget-object v1, Lׅ/b40;->l:Lׅ/xu1;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lׅ/ih;->у(Z)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/rr1;->A:Lׅ/yp1;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lׅ/yp1;->L(Ljava/lang/Boolean;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Lׅ/js1;->y()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
