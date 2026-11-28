.class public abstract Lcom/maxmpz/widget/app/BasePowerWidgetApplication;
.super Landroid/app/Application;
.source "_"

# interfaces
.implements Lׅ/wu0;
.implements Lׅ/bx1;
.implements Lcom/maxmpz/widget/StateBus;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/u02;


# static fields
.field public static final synthetic P:I


# instance fields
.field public final A:Lׅ/ex1;

.field public final B:Lׅ/xu0;

.field public H:I

.field public K:Z

.field public final X:Lcom/maxmpz/widget/MsgBus;

.field public final x:Lcom/maxmpz/widget/MsgBus;

.field public final y:Lcom/maxmpz/widget/MsgBus;

.field public Р:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/xu0;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Lׅ/xu0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->B:Lׅ/xu0;

    .line 11
    .line 12
    new-instance v2, Lׅ/ex1;

    .line 13
    .line 14
    invoke-direct {v2, v1}, Lׅ/ex1;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 18
    .line 19
    const v1, 0x7f0d015b

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    const v1, 0x7f0d015d

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->x:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    const v1, 0x7f0d015c

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->y:Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final A()Lׅ/bx1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ex1;->y:Lׅ/bx1;

    .line 4
    .line 5
    check-cast v0, Lׅ/dx1;

    .line 6
    .line 7
    return-object v0
.end method

.method public final B(I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ex1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public abstract H(Landroid/content/Context;Landroid/content/res/Configuration;Z)I
.end method

.method public K()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->K:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->K:Z

    .line 8
    .line 9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v2, 0x16

    .line 12
    .line 13
    if-ge v1, v2, :cond_1

    .line 14
    .line 15
    :try_start_0
    const-string v1, "android.os.AsyncTask"

    .line 16
    .line 17
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    :catch_0
    :cond_1
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :try_start_1
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget v1, v1, Landroid/content/res/Configuration;->screenLayout:I

    .line 35
    .line 36
    and-int/lit8 v1, v1, 0xf

    .line 37
    .line 38
    const/4 v3, 0x4

    .line 39
    const/4 v4, 0x0

    .line 40
    const/16 v5, 0x3e8

    .line 41
    .line 42
    if-eq v1, v3, :cond_3

    .line 43
    .line 44
    const/4 v3, 0x3

    .line 45
    if-ne v1, v3, :cond_2

    .line 46
    .line 47
    iget v1, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 48
    .line 49
    iget v3, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 50
    .line 51
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-le v1, v5, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto :goto_6

    .line 60
    :cond_2
    const/4 v1, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    :goto_0
    const/4 v1, 0x1

    .line 63
    :goto_1
    sput-boolean v1, Lׅ/p31;->o:Z

    .line 64
    .line 65
    iget v1, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 66
    .line 67
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 68
    .line 69
    div-int v3, v1, v2

    .line 70
    .line 71
    const/4 v6, 0x2

    .line 72
    if-lt v3, v6, :cond_4

    .line 73
    .line 74
    const/4 v3, 0x1

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    const/4 v3, 0x0

    .line 77
    :goto_2
    sput-boolean v3, Lׅ/p31;->C:Z

    .line 78
    .line 79
    if-gt v1, v5, :cond_6

    .line 80
    .line 81
    if-le v2, v5, :cond_5

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_5
    const/4 v3, 0x0

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    :goto_3
    const/4 v3, 0x1

    .line 87
    :goto_4
    sput-boolean v3, Lׅ/p31;->С:Z

    .line 88
    .line 89
    if-le v1, v5, :cond_7

    .line 90
    .line 91
    if-le v2, v5, :cond_7

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_7
    const/4 v0, 0x0

    .line 95
    :goto_5
    sput-boolean v0, Lׅ/p31;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    .line 97
    goto :goto_7

    .line 98
    :goto_6
    const-string v1, "Platform"

    .line 99
    .line 100
    const-string v2, ""

    .line 101
    .line 102
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 103
    .line 104
    .line 105
    :goto_7
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->y:Lcom/maxmpz/widget/MsgBus;

    .line 106
    .line 107
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 111
    .line 112
    invoke-virtual {v0, p0}, Lׅ/ex1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, v0, Lׅ/ex1;->y:Lׅ/bx1;

    .line 116
    .line 117
    check-cast v0, Lׅ/dx1;

    .line 118
    .line 119
    invoke-virtual {v0, p0}, Lׅ/dx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public abstract X()I
.end method

.method public attachBaseContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->K()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public getBooleanState(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getFloatState(I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public getIntState(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d015f

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Р:I

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d015e

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H:I

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getMsgBus(I)Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->B:Lׅ/xu0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getObjectState(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    const v0, 0x7f0d015b

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStringState(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    const v2, 0x7f0d0182

    .line 2
    .line 3
    .line 4
    const/4 v3, 0x1

    .line 5
    if-ne p2, v2, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H:I

    .line 8
    .line 9
    add-int/2addr v0, v3

    .line 10
    iput v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H:I

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const v2, 0x7f0d0189

    .line 14
    .line 15
    .line 16
    if-ne p2, v2, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H:I

    .line 19
    .line 20
    if-lez v0, :cond_4

    .line 21
    .line 22
    sub-int/2addr v0, v3

    .line 23
    iput v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H:I

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    const v2, 0x7f0d0185

    .line 27
    .line 28
    .line 29
    if-ne p2, v2, :cond_2

    .line 30
    .line 31
    iget v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Р:I

    .line 32
    .line 33
    add-int/2addr v3, v0

    .line 34
    iput v3, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Р:I

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    const/4 v5, 0x0

    .line 38
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    const v2, 0x7f0d0227

    .line 41
    .line 42
    .line 43
    move-object v1, p0

    .line 44
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    const v2, 0x7f0d0188

    .line 49
    .line 50
    .line 51
    if-ne p2, v2, :cond_4

    .line 52
    .line 53
    iget v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Р:I

    .line 54
    .line 55
    if-lez v0, :cond_3

    .line 56
    .line 57
    sub-int/2addr v0, v3

    .line 58
    iput v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Р:I

    .line 59
    .line 60
    if-nez v0, :cond_3

    .line 61
    .line 62
    invoke-static {p0, v3}, Lׅ/oz1;->х(Landroid/content/Context;Z)V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget v3, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Р:I

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v5, 0x0

    .line 69
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 70
    .line 71
    const v2, 0x7f0d0227

    .line 72
    .line 73
    .line 74
    move-object v1, p0

    .line 75
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void
.end method

.method public onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->x:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public abstract x()[I
.end method

.method public abstract y()Landroid/content/res/Resources;
.end method

.method public final А(Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ex1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final В(Lcom/maxmpz/widget/StateBus;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ex1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract К(Landroid/content/res/Configuration;)Z
.end method

.method public abstract Н(Landroid/content/Context;Landroid/content/Intent;)V
.end method

.method public abstract Х()Ljava/lang/String;
.end method

.method public abstract у()Landroid/content/res/Resources;
.end method

.method public abstract х(Landroid/content/res/Configuration;)Z
.end method
