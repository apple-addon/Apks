.class public Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;
.super Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;
.source "SourceFile"


# instance fields
.field private max:Ljava/lang/Object;

.field private min:Ljava/lang/Object;

.field private step:Ljava/lang/Object;

.field private unit:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p7, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->max:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p8, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->min:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p9, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->step:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p10, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->unit:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getMax()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->max:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMin()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->min:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStep()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->step:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUnit()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->unit:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setMax(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->max:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setMin(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->min:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setStep(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->step:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setUnit(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->unit:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
