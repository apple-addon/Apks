.class Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;
.super Ljavax/swing/plaf/metal/MetalTabbedPaneUI;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/teleal/common/swingfwk/ClosableTabbedPane;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CloseableMetalTabbedPaneUI"
.end annotation


# instance fields
.field private horizontalTextPosition:I

.field final synthetic this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;


# direct methods
.method public constructor <init>(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    invoke-direct {p0}, Ljavax/swing/plaf/metal/MetalTabbedPaneUI;-><init>()V

    const/4 p1, 0x2

    .line 2
    iput p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->horizontalTextPosition:I

    return-void
.end method

.method public constructor <init>(Lorg/teleal/common/swingfwk/ClosableTabbedPane;I)V
    .locals 0

    .line 3
    iput-object p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    invoke-direct {p0}, Ljavax/swing/plaf/metal/MetalTabbedPaneUI;-><init>()V

    .line 4
    iput p2, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->horizontalTextPosition:I

    return-void
.end method


# virtual methods
.method public layoutLabel(ILjava/awt/FontMetrics;ILjava/lang/String;Ljavax/swing/Icon;Ljava/awt/Rectangle;Ljava/awt/Rectangle;Ljava/awt/Rectangle;Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v15, p7

    .line 8
    .line 9
    move-object/from16 v14, p8

    .line 10
    .line 11
    move/from16 v13, p9

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    iput v3, v15, Ljava/awt/Rectangle;->y:I

    .line 15
    .line 16
    iput v3, v15, Ljava/awt/Rectangle;->x:I

    .line 17
    .line 18
    iput v3, v14, Ljava/awt/Rectangle;->y:I

    .line 19
    .line 20
    iput v3, v14, Ljava/awt/Rectangle;->x:I

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->getTextViewForTab(I)Ljavax/swing/text/View;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v12, "html"

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    iget-object v4, v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->tabPane:Ljavax/swing/JTabbedPane;

    .line 31
    .line 32
    invoke-virtual {v4, v12, v3}, Ljavax/swing/JTabbedPane;->putClientProperty(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v3, v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->tabPane:Ljavax/swing/JTabbedPane;

    .line 36
    .line 37
    iget v10, v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->horizontalTextPosition:I

    .line 38
    .line 39
    iget v4, v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->textIconGap:I

    .line 40
    .line 41
    add-int/lit8 v16, v4, 0x2

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    move-object/from16 v4, p2

    .line 47
    .line 48
    move-object/from16 v5, p4

    .line 49
    .line 50
    move-object/from16 v6, p5

    .line 51
    .line 52
    move-object/from16 v11, p6

    .line 53
    .line 54
    move-object/from16 v17, v12

    .line 55
    .line 56
    move-object/from16 v12, p7

    .line 57
    .line 58
    move-object/from16 v13, p8

    .line 59
    .line 60
    move/from16 v14, v16

    .line 61
    .line 62
    invoke-static/range {v3 .. v14}, Ljavax/swing/SwingUtilities;->layoutCompoundLabel(Ljavax/swing/JComponent;Ljava/awt/FontMetrics;Ljava/lang/String;Ljavax/swing/Icon;IIIILjava/awt/Rectangle;Ljava/awt/Rectangle;Ljava/awt/Rectangle;I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    iget-object v3, v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->tabPane:Ljavax/swing/JTabbedPane;

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    move-object/from16 v5, v17

    .line 69
    .line 70
    invoke-virtual {v3, v5, v4}, Ljavax/swing/JTabbedPane;->putClientProperty(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move/from16 v3, p9

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2, v3}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->getTabLabelShiftX(IIZ)I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-virtual {v0, v1, v2, v3}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;->getTabLabelShiftY(IIZ)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    iget v2, v15, Ljava/awt/Rectangle;->x:I

    .line 84
    .line 85
    add-int/2addr v2, v4

    .line 86
    iput v2, v15, Ljava/awt/Rectangle;->x:I

    .line 87
    .line 88
    iget v2, v15, Ljava/awt/Rectangle;->y:I

    .line 89
    .line 90
    add-int/2addr v2, v1

    .line 91
    iput v2, v15, Ljava/awt/Rectangle;->y:I

    .line 92
    .line 93
    move-object/from16 v2, p8

    .line 94
    .line 95
    iget v3, v2, Ljava/awt/Rectangle;->x:I

    .line 96
    .line 97
    add-int/2addr v3, v4

    .line 98
    iput v3, v2, Ljava/awt/Rectangle;->x:I

    .line 99
    .line 100
    iget v3, v2, Ljava/awt/Rectangle;->y:I

    .line 101
    .line 102
    add-int/2addr v3, v1

    .line 103
    iput v3, v2, Ljava/awt/Rectangle;->y:I

    .line 104
    .line 105
    return-void
.end method
