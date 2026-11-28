.class public final synthetic Lׅ/pe;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/pe;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/pe;->A:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 5

    .line 1
    iget p2, p0, Lׅ/pe;->B:I

    .line 2
    .line 3
    const-wide/16 v0, 0xfa

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    iget-object v4, p0, Lׅ/pe;->A:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 8
    .line 9
    packed-switch p2, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-boolean p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 13
    .line 14
    sget-object p1, Lׅ/p20;->d0:Lׅ/mt1;

    .line 15
    .line 16
    invoke-virtual {p1, v3}, Lׅ/hh;->у(Z)V

    .line 17
    .line 18
    .line 19
    sget-object p1, Lׅ/p20;->Н:Lׅ/p20;

    .line 20
    .line 21
    invoke-virtual {p1, v3}, Lׅ/m30;->c(Z)V

    .line 22
    .line 23
    .line 24
    iput-boolean v2, v4, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->n:Z

    .line 25
    .line 26
    iget-object p1, v4, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 27
    .line 28
    new-instance p2, Lׅ/le;

    .line 29
    .line 30
    invoke-direct {p2, v4, v3}, Lׅ/le;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    sget-boolean p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 38
    .line 39
    iput-boolean v2, v4, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->n:Z

    .line 40
    .line 41
    iget-object p1, v4, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 42
    .line 43
    new-instance p2, Lׅ/le;

    .line 44
    .line 45
    invoke-direct {p2, v4, v3}, Lׅ/le;-><init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_1
    sget-boolean p2, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v2}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->Р(Z)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :pswitch_2
    sget-boolean p2, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
