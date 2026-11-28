.class public Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;
.super Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
.source "SourceFile"


# instance fields
.field private data:Ljava/lang/Object;

.field private data_type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->data_type:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p6, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->data:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getData()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->data:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDataType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->data_type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->data:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setDataType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->data_type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
