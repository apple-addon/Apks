.class public Lorg/apache/log4j/lf5/viewer/LogFactor5LoadingDialog;
.super Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljavax/swing/JFrame;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "LogFactor5"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;-><init>(Ljavax/swing/JFrame;Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Ljavax/swing/JPanel;

    .line 8
    .line 9
    invoke-direct {p1}, Ljavax/swing/JPanel;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/awt/FlowLayout;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/awt/FlowLayout;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljavax/swing/JPanel;->setLayout(Ljava/awt/LayoutManager;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljavax/swing/JPanel;

    .line 21
    .line 22
    invoke-direct {v0}, Ljavax/swing/JPanel;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/awt/GridBagLayout;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/awt/GridBagLayout;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljavax/swing/JPanel;->setLayout(Ljava/awt/LayoutManager;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p2, v0}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->wrapStringOnPanel(Ljava/lang/String;Ljava/awt/Container;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5LoadingDialog;->getContentPane()Ljava/awt/Container;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const-string v1, "Center"

    .line 41
    .line 42
    invoke-virtual {p2, v0, v1}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5LoadingDialog;->getContentPane()Ljava/awt/Container;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    const-string v0, "South"

    .line 50
    .line 51
    invoke-virtual {p2, p1, v0}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->show()V

    .line 55
    .line 56
    .line 57
    return-void
.end method
