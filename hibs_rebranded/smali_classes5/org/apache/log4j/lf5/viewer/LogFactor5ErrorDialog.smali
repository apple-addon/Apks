.class public Lorg/apache/log4j/lf5/viewer/LogFactor5ErrorDialog;
.super Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljavax/swing/JFrame;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "Error"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;-><init>(Ljavax/swing/JFrame;Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Ljavax/swing/JButton;

    .line 8
    .line 9
    const-string v0, "Ok"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljavax/swing/JButton;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lorg/apache/log4j/lf5/viewer/LogFactor5ErrorDialog$1;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5ErrorDialog$1;-><init>(Lorg/apache/log4j/lf5/viewer/LogFactor5ErrorDialog;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljavax/swing/JButton;->addActionListener(Ljava/awt/event/ActionListener;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Ljavax/swing/JPanel;

    .line 23
    .line 24
    invoke-direct {v0}, Ljavax/swing/JPanel;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v1, Ljava/awt/FlowLayout;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/awt/FlowLayout;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljavax/swing/JPanel;->setLayout(Ljava/awt/LayoutManager;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljavax/swing/JPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 36
    .line 37
    .line 38
    new-instance p1, Ljavax/swing/JPanel;

    .line 39
    .line 40
    invoke-direct {p1}, Ljavax/swing/JPanel;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v1, Ljava/awt/GridBagLayout;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/awt/GridBagLayout;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, Ljavax/swing/JPanel;->setLayout(Ljava/awt/LayoutManager;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p2, p1}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->wrapStringOnPanel(Ljava/lang/String;Ljava/awt/Container;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5ErrorDialog;->getContentPane()Ljava/awt/Container;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    const-string v1, "Center"

    .line 59
    .line 60
    invoke-virtual {p2, p1, v1}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5ErrorDialog;->getContentPane()Ljava/awt/Container;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string p2, "South"

    .line 68
    .line 69
    invoke-virtual {p1, v0, p2}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->show()V

    .line 73
    .line 74
    .line 75
    return-void
.end method
