.class public final synthetic Lׅ/xr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/cs1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xr1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xr1;->A:Lׅ/cs1;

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
    iget v0, p0, Lׅ/xr1;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/xr1;->A:Lׅ/cs1;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const v1, 0x7f0d0034

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, v1, Lׅ/cs1;->m:Lׅ/jn0;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/jn0;->В()V

    .line 31
    .line 32
    .line 33
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 34
    .line 35
    const/16 v2, 0x17

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    if-lt v0, v2, :cond_1

    .line 39
    .line 40
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    sget-object v0, Lׅ/p20;->c1:Lׅ/mt1;

    .line 45
    .line 46
    invoke-virtual {v0, v3}, Lׅ/hh;->у(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lׅ/yq1;->y()V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {v1}, Lׅ/cs1;->L()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v3}, Lׅ/yq1;->k(Z)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
