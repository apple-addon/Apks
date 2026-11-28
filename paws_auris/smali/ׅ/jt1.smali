.class public final synthetic Lׅ/jt1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/nt1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nt1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/jt1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/jt1;->A:Lׅ/nt1;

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
    iget v0, p0, Lׅ/jt1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/jt1;->A:Lׅ/nt1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const v1, 0x7f0d0034

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    const v3, 0x7f0d0508

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    .line 28
    const/16 v1, 0x17

    .line 29
    .line 30
    iget-object v2, p0, Lׅ/jt1;->A:Lׅ/nt1;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    if-lt v0, v1, :cond_0

    .line 34
    .line 35
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    sget-object v0, Lׅ/b40;->b1:Lׅ/xu1;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lׅ/ih;->у(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Lׅ/js1;->y()V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {v2}, Lׅ/nt1;->G()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Lׅ/js1;->h(Z)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
