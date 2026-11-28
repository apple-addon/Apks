.class public Lantlr/debug/misc/JTreeASTPanel;
.super Ljavax/swing/JPanel;
.source "SourceFile"


# instance fields
.field tree:Ljavax/swing/JTree;


# direct methods
.method public constructor <init>(Ljavax/swing/tree/TreeModel;Ljavax/swing/event/TreeSelectionListener;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljavax/swing/JPanel;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/awt/BorderLayout;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/awt/BorderLayout;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lantlr/debug/misc/JTreeASTPanel;->setLayout(Ljava/awt/LayoutManager;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljavax/swing/JTree;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Ljavax/swing/JTree;-><init>(Ljavax/swing/tree/TreeModel;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lantlr/debug/misc/JTreeASTPanel;->tree:Ljavax/swing/JTree;

    .line 18
    .line 19
    const-string p1, "JTree.lineStyle"

    .line 20
    .line 21
    const-string v1, "Angled"

    .line 22
    .line 23
    invoke-virtual {v0, p1, v1}, Ljavax/swing/JTree;->putClientProperty(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lantlr/debug/misc/JTreeASTPanel;->tree:Ljavax/swing/JTree;

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ljavax/swing/JTree;->addTreeSelectionListener(Ljavax/swing/event/TreeSelectionListener;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    new-instance p1, Ljavax/swing/JScrollPane;

    .line 34
    .line 35
    invoke-direct {p1}, Ljavax/swing/JScrollPane;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljavax/swing/JScrollPane;->getViewport()Ljavax/swing/JViewport;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iget-object v0, p0, Lantlr/debug/misc/JTreeASTPanel;->tree:Ljavax/swing/JTree;

    .line 43
    .line 44
    invoke-virtual {p2, v0}, Ljavax/swing/JViewport;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 45
    .line 46
    .line 47
    const-string p2, "Center"

    .line 48
    .line 49
    invoke-virtual {p0, p1, p2}, Lantlr/debug/misc/JTreeASTPanel;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
