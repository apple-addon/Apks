.class public final synthetic Lׅ/y90;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/h00;

.field public final synthetic B:I

.field public final synthetic X:I


# direct methods
.method public synthetic constructor <init>(Lׅ/h00;II)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/y90;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/y90;->A:Lׅ/h00;

    .line 4
    .line 5
    iput p2, p0, Lׅ/y90;->X:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/y90;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/y90;->A:Lׅ/h00;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/ft0;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/aa0;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget v1, p0, Lׅ/y90;->X:I

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lׅ/ns0;->К(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lׅ/y90;->A:Lׅ/h00;

    .line 27
    .line 28
    iget-object v0, v0, Lׅ/h00;->Х:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lׅ/ft0;

    .line 31
    .line 32
    iget-object v0, v0, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lׅ/aa0;

    .line 35
    .line 36
    iget-object v0, v0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget v1, p0, Lׅ/y90;->X:I

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lׅ/ns0;->у(I)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
