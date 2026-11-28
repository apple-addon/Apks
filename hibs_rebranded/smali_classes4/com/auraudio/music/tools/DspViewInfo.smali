.class public Lcom/auraudio/music/tools/DspViewInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field DspSetting_name:Ljava/lang/String;

.field default_value:Ljava/lang/String;

.field max:I

.field min:I

.field step:I

.field type:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;IIILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->type:I

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/DspViewInfo;->DspSetting_name:Ljava/lang/String;

    .line 4
    iput p3, p0, Lcom/auraudio/music/tools/DspViewInfo;->max:I

    .line 5
    iput p4, p0, Lcom/auraudio/music/tools/DspViewInfo;->min:I

    .line 6
    iput p5, p0, Lcom/auraudio/music/tools/DspViewInfo;->step:I

    .line 7
    iput-object p6, p0, Lcom/auraudio/music/tools/DspViewInfo;->default_value:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getDefault_value()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspViewInfo;->default_value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDspSetting_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspViewInfo;->DspSetting_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMax()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/DspViewInfo;->max:I

    .line 2
    .line 3
    return v0
.end method

.method public getMin()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/DspViewInfo;->min:I

    .line 2
    .line 3
    return v0
.end method

.method public getStep()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/DspViewInfo;->step:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/DspViewInfo;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public setDefault_value(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->default_value:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDspSetting_name(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->DspSetting_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMax(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->max:I

    .line 2
    .line 3
    return-void
.end method

.method public setMin(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->min:I

    .line 2
    .line 3
    return-void
.end method

.method public setStep(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->step:I

    .line 2
    .line 3
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/DspViewInfo;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public setValue(II)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/DspViewInfo;->DspSetting_name:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, p2}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
