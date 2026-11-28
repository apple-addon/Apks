.class public abstract Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;
.super Ljavax/swing/JTree;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/support/contentdirectory/ui/ContentBrowseActionCallbackCreator;


# instance fields
.field protected final rootContainer:Lorg/teleal/cling/support/model/container/Container;

.field protected final rootNode:Ljavax/swing/tree/DefaultMutableTreeNode;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/model/meta/Service;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljavax/swing/JTree;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->createRootContainer(Lorg/teleal/cling/model/meta/Service;)Lorg/teleal/cling/support/model/container/Container;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->rootContainer:Lorg/teleal/cling/support/model/container/Container;

    .line 9
    .line 10
    new-instance v1, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree$1;

    .line 11
    .line 12
    invoke-direct {v1, p0, v0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree$1;-><init>(Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->rootNode:Ljavax/swing/tree/DefaultMutableTreeNode;

    .line 16
    .line 17
    new-instance v0, Ljavax/swing/tree/DefaultTreeModel;

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljavax/swing/tree/DefaultTreeModel;-><init>(Ljavax/swing/tree/TreeNode;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->setModel(Ljavax/swing/tree/TreeModel;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->getSelectionModel()Ljavax/swing/tree/TreeSelectionModel;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-interface {v1, v2}, Ljavax/swing/tree/TreeSelectionModel;->setSelectionMode(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1, p2, v0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->createContainerTreeExpandListener(Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/model/meta/Service;Ljavax/swing/tree/DefaultTreeModel;)Ljavax/swing/event/TreeWillExpandListener;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p0, v1}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->addTreeWillExpandListener(Ljavax/swing/event/TreeWillExpandListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->createContainerTreeCellRenderer()Ljavax/swing/tree/DefaultTreeCellRenderer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p0, v1}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->setCellRenderer(Ljavax/swing/tree/TreeCellRenderer;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->getRootNode()Ljavax/swing/tree/DefaultMutableTreeNode;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0, p2, v0, v1}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->createContentBrowseActionCallback(Lorg/teleal/cling/model/meta/Service;Ljavax/swing/tree/DefaultTreeModel;Ljavax/swing/tree/DefaultMutableTreeNode;)Lorg/teleal/cling/controlpoint/ActionCallback;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-interface {p1, p2}, Lorg/teleal/cling/controlpoint/ControlPoint;->execute(Lorg/teleal/cling/controlpoint/ActionCallback;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public createContainerTreeCellRenderer()Ljavax/swing/tree/DefaultTreeCellRenderer;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTreeCellRenderer;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTreeCellRenderer;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createContainerTreeExpandListener(Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/model/meta/Service;Ljavax/swing/tree/DefaultTreeModel;)Ljavax/swing/event/TreeWillExpandListener;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTreeExpandListener;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p0}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTreeExpandListener;-><init>(Lorg/teleal/cling/controlpoint/ControlPoint;Lorg/teleal/cling/model/meta/Service;Ljavax/swing/tree/DefaultTreeModel;Lorg/teleal/cling/support/contentdirectory/ui/ContentBrowseActionCallbackCreator;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createContentBrowseActionCallback(Lorg/teleal/cling/model/meta/Service;Ljavax/swing/tree/DefaultTreeModel;Ljavax/swing/tree/DefaultMutableTreeNode;)Lorg/teleal/cling/controlpoint/ActionCallback;
    .locals 1

    .line 1
    new-instance v0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree$2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree$2;-><init>(Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;Lorg/teleal/cling/model/meta/Service;Ljavax/swing/tree/DefaultTreeModel;Ljavax/swing/tree/DefaultMutableTreeNode;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createRootContainer(Lorg/teleal/cling/model/meta/Service;)Lorg/teleal/cling/support/model/container/Container;
    .locals 3

    .line 1
    new-instance v0, Lorg/teleal/cling/support/model/container/Container;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/teleal/cling/support/model/container/Container;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "0"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lorg/teleal/cling/support/model/DIDLObject;->setId(Ljava/lang/String;)Lorg/teleal/cling/support/model/DIDLObject;

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "Content Directory on "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lorg/teleal/cling/model/meta/Service;->getDevice()Lorg/teleal/cling/model/meta/Device;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lorg/teleal/cling/model/meta/Device;->getDisplayString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Lorg/teleal/cling/support/model/DIDLObject;->setTitle(Ljava/lang/String;)Lorg/teleal/cling/support/model/DIDLObject;

    .line 37
    .line 38
    .line 39
    return-object v0
.end method

.method public abstract failure(Ljava/lang/String;)V
.end method

.method public getRootContainer()Lorg/teleal/cling/support/model/container/Container;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->rootContainer:Lorg/teleal/cling/support/model/container/Container;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootNode()Ljavax/swing/tree/DefaultMutableTreeNode;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree;->rootNode:Ljavax/swing/tree/DefaultMutableTreeNode;

    .line 2
    .line 3
    return-object v0
.end method

.method public updateStatus(Lorg/teleal/cling/support/contentdirectory/callback/Browse$Status;Ljavax/swing/tree/DefaultMutableTreeNode;Ljavax/swing/tree/DefaultTreeModel;)V
    .locals 2

    .line 1
    sget-object v0, Lorg/teleal/cling/support/contentdirectory/ui/ContentTree$3;->$SwitchMap$org$teleal$cling$support$contentdirectory$callback$Browse$Status:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p2}, Ljavax/swing/tree/DefaultMutableTreeNode;->removeAllChildren()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Ljavax/swing/tree/DefaultMutableTreeNode;->getChildCount()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-gtz v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p2}, Ljavax/swing/tree/DefaultMutableTreeNode;->getChildCount()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    new-instance v1, Ljavax/swing/tree/DefaultMutableTreeNode;

    .line 32
    .line 33
    invoke-virtual {p1}, Lorg/teleal/cling/support/contentdirectory/callback/Browse$Status;->getDefaultMessage()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v1, p1}, Ljavax/swing/tree/DefaultMutableTreeNode;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, v1, p2, v0}, Ljavax/swing/tree/DefaultTreeModel;->insertNodeInto(Ljavax/swing/tree/MutableTreeNode;Ljavax/swing/tree/MutableTreeNode;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3, p2}, Ljavax/swing/tree/DefaultTreeModel;->nodeStructureChanged(Ljavax/swing/tree/TreeNode;)V

    .line 44
    .line 45
    .line 46
    :goto_1
    return-void
.end method
