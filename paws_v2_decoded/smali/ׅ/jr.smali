.class public final synthetic Lׅ/jr;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/MsgBusSubscriber;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/jr;->B:I

    iput-object p1, p0, Lׅ/jr;->X:Ljava/lang/Object;

    iput-boolean p2, p0, Lׅ/jr;->A:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZLׅ/re;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lׅ/jr;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lׅ/jr;->A:Z

    iput-object p2, p0, Lׅ/jr;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/jr;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-boolean v2, p0, Lׅ/jr;->A:Z

    .line 5
    .line 6
    iget-object v3, p0, Lׅ/jr;->X:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v3, Lׅ/ev1;

    .line 12
    .line 13
    iget-object v0, v3, Lׅ/pv1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-nez v4, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-object v3, v3, Lׅ/ev1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    const v4, 0x7f0809b1

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const v4, 0x7f0803e3

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    xor-int/2addr v1, v2

    .line 44
    const v2, 0x7f080706

    .line 45
    .line 46
    .line 47
    invoke-static {v3, v2, v0, v1}, Lׅ/gv1;->В(Lׅ/m81;ILjava/lang/String;Z)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v1, "handleExported activity is gone ok="

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "SkinSettingsExporterHelper"

    .line 66
    .line 67
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    :goto_2
    return-void

    .line 71
    :pswitch_0
    check-cast v3, Lׅ/lo1;

    .line 72
    .line 73
    sget-object v0, Lׅ/p20;->i1:Lׅ/mt1;

    .line 74
    .line 75
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 76
    .line 77
    if-eq v2, v0, :cond_3

    .line 78
    .line 79
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 80
    .line 81
    const v2, 0x7f0d0034

    .line 82
    .line 83
    .line 84
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    const/4 v8, 0x0

    .line 89
    const/4 v9, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    const v6, 0x7f0d037e

    .line 92
    .line 93
    .line 94
    const/4 v7, 0x1

    .line 95
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3, v1}, Lׅ/yq1;->k(Z)V

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_3
    invoke-virtual {v3, v1}, Lׅ/yq1;->t(Z)V

    .line 103
    .line 104
    .line 105
    :goto_3
    return-void

    .line 106
    :pswitch_1
    check-cast v3, Lׅ/re;

    .line 107
    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    const/4 v0, 0x2

    .line 111
    goto :goto_4

    .line 112
    :cond_4
    const/4 v0, -0x1

    .line 113
    :goto_4
    sput v0, Lׅ/cb0;->Р:I

    .line 114
    .line 115
    if-eqz v3, :cond_5

    .line 116
    .line 117
    iget-object v0, v3, Lׅ/re;->B:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 118
    .line 119
    const/4 v1, 0x0

    .line 120
    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->k:Z

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->К()V

    .line 123
    .line 124
    .line 125
    :cond_5
    return-void

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
