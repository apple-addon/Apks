.class public Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;
.super Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
.source "SourceFile"


# instance fields
.field private height:I

.field private left:I

.field private top:I

.field private width:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIII)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput p5, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->top:I

    .line 5
    .line 6
    iput p6, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->left:I

    .line 7
    .line 8
    iput p7, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->width:I

    .line 9
    .line 10
    iput p8, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->height:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->height:I

    .line 2
    .line 3
    return v0
.end method

.method public getLeft()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->left:I

    .line 2
    .line 3
    return v0
.end method

.method public getTop()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->top:I

    .line 2
    .line 3
    return v0
.end method

.method public getWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->width:I

    .line 2
    .line 3
    return v0
.end method

.method public setHeight(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->height:I

    .line 2
    .line 3
    return-void
.end method

.method public setLeft(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->left:I

    .line 2
    .line 3
    return-void
.end method

.method public setTop(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->top:I

    .line 2
    .line 3
    return-void
.end method

.method public setWidth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/menu/ContainerBaseItem;->width:I

    .line 2
    .line 3
    return-void
.end method
