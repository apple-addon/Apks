.class public final synthetic Lׅ/iu2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/qy0;


# instance fields
.field public final synthetic A:Lׅ/sh2;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/sh2;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/iu2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/iu2;->A:Lׅ/sh2;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final O(Lׅ/ew0;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/iu2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/iu2;->A:Lׅ/sh2;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/rj;

    .line 11
    .line 12
    const-string v1, "joinApplication"

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lׅ/rj;->x(Lׅ/rj;Ljava/lang/String;Lׅ/ew0;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lׅ/iu2;->A:Lׅ/sh2;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/sh2;->Х:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lׅ/rj;

    .line 23
    .line 24
    const-string v1, "launchApplication"

    .line 25
    .line 26
    invoke-static {v0, v1, p1}, Lׅ/rj;->x(Lׅ/rj;Ljava/lang/String;Lׅ/ew0;)V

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
