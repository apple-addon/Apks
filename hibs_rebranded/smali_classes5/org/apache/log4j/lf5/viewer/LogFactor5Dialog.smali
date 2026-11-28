.class public abstract Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;
.super Ljavax/swing/JDialog;
.source "SourceFile"


# static fields
.field protected static final DISPLAY_FONT:Ljava/awt/Font;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ljava/awt/Font;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/16 v2, 0xc

    .line 5
    .line 6
    const-string v3, "Arial"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Ljava/awt/Font;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->DISPLAY_FONT:Ljava/awt/Font;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljavax/swing/JFrame;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Ljavax/swing/JDialog;-><init>(Ljava/awt/Frame;Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public centerWindow(Ljava/awt/Window;)V
    .locals 3

    .line 1
    invoke-static {}, Ljava/awt/Toolkit;->getDefaultToolkit()Ljava/awt/Toolkit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/awt/Toolkit;->getScreenSize()Ljava/awt/Dimension;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, v0, Ljava/awt/Dimension;->width:I

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/awt/Window;->getSize()Ljava/awt/Dimension;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v2, v2, Ljava/awt/Dimension;->width:I

    .line 16
    .line 17
    if-ge v1, v2, :cond_0

    .line 18
    .line 19
    iget v1, v0, Ljava/awt/Dimension;->width:I

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/awt/Window;->getSize()Ljava/awt/Dimension;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget v2, v2, Ljava/awt/Dimension;->height:I

    .line 26
    .line 27
    invoke-virtual {p1, v1, v2}, Ljava/awt/Window;->setSize(II)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget v1, v0, Ljava/awt/Dimension;->height:I

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/awt/Window;->getSize()Ljava/awt/Dimension;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget v2, v2, Ljava/awt/Dimension;->height:I

    .line 37
    .line 38
    if-ge v1, v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/awt/Window;->getSize()Ljava/awt/Dimension;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget v1, v1, Ljava/awt/Dimension;->width:I

    .line 45
    .line 46
    iget v2, v0, Ljava/awt/Dimension;->height:I

    .line 47
    .line 48
    invoke-virtual {p1, v1, v2}, Ljava/awt/Window;->setSize(II)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget v1, v0, Ljava/awt/Dimension;->width:I

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/awt/Window;->getSize()Ljava/awt/Dimension;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget v2, v2, Ljava/awt/Dimension;->width:I

    .line 58
    .line 59
    sub-int/2addr v1, v2

    .line 60
    div-int/lit8 v1, v1, 0x2

    .line 61
    .line 62
    iget v0, v0, Ljava/awt/Dimension;->height:I

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/awt/Window;->getSize()Ljava/awt/Dimension;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iget v2, v2, Ljava/awt/Dimension;->height:I

    .line 69
    .line 70
    sub-int/2addr v0, v2

    .line 71
    div-int/lit8 v0, v0, 0x2

    .line 72
    .line 73
    invoke-virtual {p1, v1, v0}, Ljava/awt/Window;->setLocation(II)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public getDefaultConstraints()Ljava/awt/GridBagConstraints;
    .locals 3

    .line 1
    new-instance v0, Ljava/awt/GridBagConstraints;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/awt/GridBagConstraints;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    .line 7
    .line 8
    iput-wide v1, v0, Ljava/awt/GridBagConstraints;->weightx:D

    .line 9
    .line 10
    iput-wide v1, v0, Ljava/awt/GridBagConstraints;->weighty:D

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput v1, v0, Ljava/awt/GridBagConstraints;->gridheight:I

    .line 14
    .line 15
    new-instance v1, Ljava/awt/Insets;

    .line 16
    .line 17
    const/4 v2, 0x4

    .line 18
    invoke-direct {v1, v2, v2, v2, v2}, Ljava/awt/Insets;-><init>(IIII)V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Ljava/awt/GridBagConstraints;->insets:Ljava/awt/Insets;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    iput v1, v0, Ljava/awt/GridBagConstraints;->fill:I

    .line 25
    .line 26
    const/16 v1, 0x11

    .line 27
    .line 28
    iput v1, v0, Ljava/awt/GridBagConstraints;->anchor:I

    .line 29
    .line 30
    return-object v0
.end method

.method public minimumSizeDialog(Ljava/awt/Component;II)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/awt/Component;->getSize()Ljava/awt/Dimension;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Ljava/awt/Dimension;->width:I

    .line 6
    .line 7
    if-ge v0, p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/awt/Component;->getSize()Ljava/awt/Dimension;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Ljava/awt/Dimension;->height:I

    .line 14
    .line 15
    invoke-virtual {p1, p2, v0}, Ljava/awt/Component;->setSize(II)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Ljava/awt/Component;->getSize()Ljava/awt/Dimension;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget p2, p2, Ljava/awt/Dimension;->height:I

    .line 23
    .line 24
    if-ge p2, p3, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/awt/Component;->getSize()Ljava/awt/Dimension;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iget p2, p2, Ljava/awt/Dimension;->width:I

    .line 31
    .line 32
    invoke-virtual {p1, p2, p3}, Ljava/awt/Component;->setSize(II)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public show()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->pack()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xc8

    .line 5
    .line 6
    const/16 v1, 0x64

    .line 7
    .line 8
    invoke-virtual {p0, p0, v0, v1}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->minimumSizeDialog(Ljava/awt/Component;II)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->centerWindow(Ljava/awt/Window;)V

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Ljavax/swing/JDialog;->show()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public wrapStringOnPanel(Ljava/lang/String;Ljava/awt/Container;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->getDefaultConstraints()Ljava/awt/GridBagConstraints;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, v0, Ljava/awt/GridBagConstraints;->gridwidth:I

    .line 7
    .line 8
    new-instance v2, Ljava/awt/Insets;

    .line 9
    .line 10
    invoke-direct {v2, v1, v1, v1, v1}, Ljava/awt/Insets;-><init>(IIII)V

    .line 11
    .line 12
    .line 13
    iput-object v2, v0, Ljava/awt/GridBagConstraints;->insets:Ljava/awt/Insets;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/awt/Container;->getLayout()Ljava/awt/LayoutManager;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/awt/GridBagLayout;

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-lez v3, :cond_1

    .line 26
    .line 27
    const/16 v3, 0xa

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Ljava/lang/String;->indexOf(I)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-ltz v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    move-object v3, p1

    .line 46
    move-object p1, v4

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-string v3, ""

    .line 49
    .line 50
    :goto_1
    new-instance v4, Ljava/awt/Label;

    .line 51
    .line 52
    invoke-direct {v4, p1}, Ljava/awt/Label;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lorg/apache/log4j/lf5/viewer/LogFactor5Dialog;->DISPLAY_FONT:Ljava/awt/Font;

    .line 56
    .line 57
    invoke-virtual {v4, p1}, Ljava/awt/Label;->setFont(Ljava/awt/Font;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v4, v0}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v4}, Ljava/awt/Container;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 64
    .line 65
    .line 66
    move-object p1, v3

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-void
.end method
