.class public Lantlr/debug/misc/ASTFrame;
.super Ljavax/swing/JFrame;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lantlr/debug/misc/ASTFrame$MyTreeSelectionListener;
    }
.end annotation


# static fields
.field static final HEIGHT:I = 0x12c

.field static final WIDTH:I = 0xc8


# direct methods
.method public constructor <init>(Ljava/lang/String;Lantlr/collections/AST;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Ljavax/swing/JFrame;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lantlr/debug/misc/ASTFrame$MyTreeSelectionListener;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lantlr/debug/misc/ASTFrame$MyTreeSelectionListener;-><init>(Lantlr/debug/misc/ASTFrame;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lantlr/debug/misc/JTreeASTPanel;

    .line 10
    .line 11
    new-instance v0, Lantlr/debug/misc/JTreeASTModel;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lantlr/debug/misc/JTreeASTModel;-><init>(Lantlr/collections/AST;)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-direct {p1, v0, p2}, Lantlr/debug/misc/JTreeASTPanel;-><init>(Ljavax/swing/tree/TreeModel;Ljavax/swing/event/TreeSelectionListener;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lantlr/debug/misc/ASTFrame;->getContentPane()Ljava/awt/Container;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string v0, "Center"

    .line 25
    .line 26
    invoke-virtual {p2, p1, v0}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Lantlr/debug/misc/ASTFrame$1;

    .line 30
    .line 31
    invoke-direct {p1, p0}, Lantlr/debug/misc/ASTFrame$1;-><init>(Lantlr/debug/misc/ASTFrame;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lantlr/debug/misc/ASTFrame;->addWindowListener(Ljava/awt/event/WindowListener;)V

    .line 35
    .line 36
    .line 37
    const/16 p1, 0xc8

    .line 38
    .line 39
    const/16 p2, 0x12c

    .line 40
    .line 41
    invoke-virtual {p0, p1, p2}, Lantlr/debug/misc/ASTFrame;->setSize(II)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance p0, Lantlr/ASTFactory;

    .line 2
    .line 3
    invoke-direct {p0}, Lantlr/ASTFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "ROOT"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1, v0}, Lantlr/ASTFactory;->create(ILjava/lang/String;)Lantlr/collections/AST;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lantlr/CommonAST;

    .line 14
    .line 15
    const-string v2, "C1"

    .line 16
    .line 17
    invoke-virtual {p0, v1, v2}, Lantlr/ASTFactory;->create(ILjava/lang/String;)Lantlr/collections/AST;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lantlr/CommonAST;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lantlr/BaseAST;->addChild(Lantlr/collections/AST;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "C2"

    .line 27
    .line 28
    invoke-virtual {p0, v1, v2}, Lantlr/ASTFactory;->create(ILjava/lang/String;)Lantlr/collections/AST;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lantlr/CommonAST;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Lantlr/BaseAST;->addChild(Lantlr/collections/AST;)V

    .line 35
    .line 36
    .line 37
    const-string v2, "C3"

    .line 38
    .line 39
    invoke-virtual {p0, v1, v2}, Lantlr/ASTFactory;->create(ILjava/lang/String;)Lantlr/collections/AST;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lantlr/CommonAST;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Lantlr/BaseAST;->addChild(Lantlr/collections/AST;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, Lantlr/debug/misc/ASTFrame;

    .line 49
    .line 50
    const-string v1, "AST JTree Example"

    .line 51
    .line 52
    invoke-direct {p0, v1, v0}, Lantlr/debug/misc/ASTFrame;-><init>(Ljava/lang/String;Lantlr/collections/AST;)V

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    invoke-virtual {p0, v0}, Lantlr/debug/misc/ASTFrame;->setVisible(Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
