.class public Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Songer"
.end annotation


# instance fields
.field public ablumcount:I

.field public id:I

.field public name:Ljava/lang/String;

.field public smallimg:Ljava/lang/String;

.field public tagId:I

.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->this$0:Lcom/auraudio/music/dingfang/ClassifyInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAblumcount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->ablumcount:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSmallimg()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->smallimg:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTagId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->tagId:I

    .line 2
    .line 3
    return v0
.end method

.method public setAblumcount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->ablumcount:I

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSmallimg(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->smallimg:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTagId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->tagId:I

    .line 2
    .line 3
    return-void
.end method
