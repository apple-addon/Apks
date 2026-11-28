.class public final synthetic Lׅ/ss;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/yp1;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/ss;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ss;->X:Ljava/lang/Object;

    iput-boolean p2, p0, Lׅ/ss;->A:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLׅ/re;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lׅ/ss;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lׅ/ss;->A:Z

    iput-object p2, p0, Lׅ/ss;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/ss;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ss;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/yp1;

    .line 9
    .line 10
    sget-object v1, Lׅ/b40;->h1:Lׅ/xu1;

    .line 11
    .line 12
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    iget-boolean v3, p0, Lׅ/ss;->A:Z

    .line 16
    .line 17
    if-eq v3, v1, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 20
    .line 21
    const v3, 0x7f0d0034

    .line 22
    .line 23
    .line 24
    invoke-static {v1, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const v6, 0x7f0d037e

    .line 32
    .line 33
    .line 34
    const/4 v7, 0x1

    .line 35
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v2}, Lׅ/js1;->h(Z)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {v0, v2}, Lׅ/js1;->q(Z)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void

    .line 46
    :pswitch_0
    iget-object v0, p0, Lׅ/ss;->X:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lׅ/re;

    .line 49
    .line 50
    iget-boolean v1, p0, Lׅ/ss;->A:Z

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    const/4 v1, 0x2

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/4 v1, -0x1

    .line 57
    :goto_1
    sput v1, Lׅ/oc0;->Р:I

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, v0, Lׅ/re;->B:Lcom/auris/audioplayer/common/BaseStartupActivity;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    iput-boolean v1, v0, Lcom/auris/audioplayer/common/BaseStartupActivity;->k:Z

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/auris/audioplayer/common/BaseStartupActivity;->у()V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
