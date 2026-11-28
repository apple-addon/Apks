.class public Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private childs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;",
            ">;"
        }
    .end annotation
.end field

.field private id:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private parent_id:Ljava/lang/String;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->id:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->parent_id:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->name:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->type:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getChilds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->childs:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParentId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->parent_id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setChilds(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->childs:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setParentId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->parent_id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
