.class public Lorg/teleal/common/swingfwk/ClosableTabbedPane;
.super Ljavax/swing/JTabbedPane;
.source "SourceFile"

# interfaces
.implements Ljava/awt/event/MouseListener;
.implements Ljava/awt/event/MouseMotionListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;,
        Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableTabbedPaneUI;,
        Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;
    }
.end annotation


# instance fields
.field private headerViewport:Ljavax/swing/JViewport;

.field private hooverCloseIcon:Ljavax/swing/Icon;

.field private listenerList:Ljavax/swing/event/EventListenerList;

.field private normalCloseIcon:Ljavax/swing/Icon;

.field private pressedCloseIcon:Ljavax/swing/Icon;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/swing/JTabbedPane;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 3
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->headerViewport:Ljavax/swing/JViewport;

    .line 4
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->normalCloseIcon:Ljavax/swing/Icon;

    .line 5
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->hooverCloseIcon:Ljavax/swing/Icon;

    .line 6
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->pressedCloseIcon:Ljavax/swing/Icon;

    const/4 v0, 0x2

    .line 7
    invoke-direct {p0, v0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->init(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljavax/swing/JTabbedPane;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 10
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->headerViewport:Ljavax/swing/JViewport;

    .line 11
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->normalCloseIcon:Ljavax/swing/Icon;

    .line 12
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->hooverCloseIcon:Ljavax/swing/Icon;

    .line 13
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->pressedCloseIcon:Ljavax/swing/Icon;

    .line 14
    invoke-direct {p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->init(I)V

    return-void
.end method

.method public static synthetic access$200(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->normalCloseIcon:Ljavax/swing/Icon;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->hooverCloseIcon:Ljavax/swing/Icon;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->pressedCloseIcon:Ljavax/swing/Icon;

    .line 2
    .line 3
    return-object p0
.end method

.method private init(I)V
    .locals 1

    .line 1
    new-instance v0, Ljavax/swing/event/EventListenerList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljavax/swing/event/EventListenerList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 7
    .line 8
    invoke-virtual {p0, p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->addMouseListener(Ljava/awt/event/MouseListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->addMouseMotionListener(Ljava/awt/event/MouseMotionListener;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getUI()Ljavax/swing/plaf/TabbedPaneUI;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v0, v0, Ljavax/swing/plaf/metal/MetalTabbedPaneUI;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableMetalTabbedPaneUI;-><init>(Lorg/teleal/common/swingfwk/ClosableTabbedPane;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->setUI(Ljavax/swing/plaf/TabbedPaneUI;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableTabbedPaneUI;

    .line 32
    .line 33
    invoke-direct {v0, p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseableTabbedPaneUI;-><init>(Lorg/teleal/common/swingfwk/ClosableTabbedPane;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->setUI(Ljavax/swing/plaf/TabbedPaneUI;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method private processMouseEvents(Ljava/awt/event/MouseEvent;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getUI()Ljavax/swing/plaf/TabbedPaneUI;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getX()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getY()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-virtual {v1, v0, v2, v3}, Ljavax/swing/plaf/TabbedPaneUI;->tabForCoordinate(Ljavax/swing/JTabbedPane;II)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-gez v1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {v0, v1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getIconAt(I)Ljavax/swing/Icon;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;

    .line 27
    .line 28
    if-eqz v1, :cond_a

    .line 29
    .line 30
    invoke-virtual {v1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->getBounds()Ljava/awt/Rectangle;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->headerViewport:Ljavax/swing/JViewport;

    .line 35
    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    new-instance v3, Ljava/awt/Point;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/awt/Point;-><init>()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v3}, Ljavax/swing/JViewport;->getViewPosition()Ljava/awt/Point;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    :goto_0
    new-instance v4, Ljava/awt/Rectangle;

    .line 49
    .line 50
    iget v5, v2, Ljava/awt/Rectangle;->x:I

    .line 51
    .line 52
    iget v6, v3, Ljava/awt/Point;->x:I

    .line 53
    .line 54
    sub-int/2addr v5, v6

    .line 55
    iget v6, v2, Ljava/awt/Rectangle;->y:I

    .line 56
    .line 57
    iget v7, v3, Ljava/awt/Point;->y:I

    .line 58
    .line 59
    sub-int/2addr v6, v7

    .line 60
    iget v7, v2, Ljava/awt/Rectangle;->width:I

    .line 61
    .line 62
    iget v8, v2, Ljava/awt/Rectangle;->height:I

    .line 63
    .line 64
    invoke-direct {v4, v5, v6, v7, v8}, Ljava/awt/Rectangle;-><init>(IIII)V

    .line 65
    .line 66
    .line 67
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getID()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    const/16 v6, 0x1f5

    .line 72
    .line 73
    const/16 v7, 0x10

    .line 74
    .line 75
    const/4 v8, 0x0

    .line 76
    const/4 v9, 0x1

    .line 77
    if-ne v5, v6, :cond_3

    .line 78
    .line 79
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getModifiers()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-ne v2, v7, :cond_2

    .line 84
    .line 85
    const/4 v8, 0x1

    .line 86
    :cond_2
    invoke-static {v1, v8}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$102(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v4}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->repaint(Ljava/awt/Rectangle;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_2

    .line 93
    .line 94
    :cond_3
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getID()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    const/16 v6, 0x1f7

    .line 99
    .line 100
    const/16 v10, 0x1f4

    .line 101
    .line 102
    if-eq v5, v6, :cond_4

    .line 103
    .line 104
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getID()I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    const/16 v6, 0x1fa

    .line 109
    .line 110
    if-eq v5, v6, :cond_4

    .line 111
    .line 112
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getID()I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    if-ne v5, v10, :cond_a

    .line 117
    .line 118
    :cond_4
    iget v5, v3, Ljava/awt/Point;->x:I

    .line 119
    .line 120
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getX()I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    add-int/2addr v5, v6

    .line 125
    iput v5, v3, Ljava/awt/Point;->x:I

    .line 126
    .line 127
    iget v5, v3, Ljava/awt/Point;->y:I

    .line 128
    .line 129
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getY()I

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    add-int/2addr v5, v6

    .line 134
    iput v5, v3, Ljava/awt/Point;->y:I

    .line 135
    .line 136
    invoke-virtual {v2, v3}, Ljava/awt/Rectangle;->contains(Ljava/awt/Point;)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_9

    .line 141
    .line 142
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getID()I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    if-ne v2, v10, :cond_7

    .line 147
    .line 148
    invoke-virtual/range {p0 .. p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getSelectedIndex()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-virtual {v0, v2}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->fireCloseTab(I)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_6

    .line 157
    .line 158
    if-lez v2, :cond_5

    .line 159
    .line 160
    invoke-virtual/range {p0 .. p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getUI()Ljavax/swing/plaf/TabbedPaneUI;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    add-int/lit8 v3, v2, -0x1

    .line 165
    .line 166
    invoke-virtual {v1, v0, v3}, Ljavax/swing/plaf/TabbedPaneUI;->getTabBounds(Ljavax/swing/JTabbedPane;I)Ljava/awt/Rectangle;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    new-instance v3, Ljava/awt/event/MouseEvent;

    .line 171
    .line 172
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getSource()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    move-object v11, v5

    .line 177
    check-cast v11, Ljava/awt/Component;

    .line 178
    .line 179
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getID()I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    add-int/lit8 v12, v5, 0x1

    .line 184
    .line 185
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 186
    .line 187
    .line 188
    move-result-wide v13

    .line 189
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getModifiers()I

    .line 190
    .line 191
    .line 192
    move-result v15

    .line 193
    iget v5, v1, Ljava/awt/Rectangle;->x:I

    .line 194
    .line 195
    iget v1, v1, Ljava/awt/Rectangle;->y:I

    .line 196
    .line 197
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getClickCount()I

    .line 198
    .line 199
    .line 200
    move-result v18

    .line 201
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->isPopupTrigger()Z

    .line 202
    .line 203
    .line 204
    move-result v19

    .line 205
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getButton()I

    .line 206
    .line 207
    .line 208
    move-result v20

    .line 209
    move-object v10, v3

    .line 210
    move/from16 v16, v5

    .line 211
    .line 212
    move/from16 v17, v1

    .line 213
    .line 214
    invoke-direct/range {v10 .. v20}, Ljava/awt/event/MouseEvent;-><init>(Ljava/awt/Component;IJIIIIZI)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v3}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->dispatchEvent(Ljava/awt/AWTEvent;)V

    .line 218
    .line 219
    .line 220
    :cond_5
    invoke-virtual {v0, v2}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->remove(I)V

    .line 221
    .line 222
    .line 223
    goto :goto_1

    .line 224
    :cond_6
    invoke-static {v1, v8}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$002(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 225
    .line 226
    .line 227
    invoke-static {v1, v8}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$102(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v4}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->repaint(Ljava/awt/Rectangle;)V

    .line 231
    .line 232
    .line 233
    goto :goto_1

    .line 234
    :cond_7
    invoke-static {v1, v9}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$002(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 235
    .line 236
    .line 237
    invoke-virtual/range {p1 .. p1}, Ljava/awt/event/MouseEvent;->getModifiers()I

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-ne v2, v7, :cond_8

    .line 242
    .line 243
    const/4 v8, 0x1

    .line 244
    :cond_8
    invoke-static {v1, v8}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$102(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 245
    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_9
    invoke-static {v1, v8}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$002(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 249
    .line 250
    .line 251
    :goto_1
    invoke-virtual {v0, v4}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->repaint(Ljava/awt/Rectangle;)V

    .line 252
    .line 253
    .line 254
    :cond_a
    :goto_2
    return-void
.end method


# virtual methods
.method public addCloseableTabbedPaneListener(Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 2
    .line 3
    const-class v1, Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Ljavax/swing/event/EventListenerList;->add(Ljava/lang/Class;Ljava/util/EventListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public addTab(Ljava/lang/String;Ljava/awt/Component;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->addTab(Ljava/lang/String;Ljava/awt/Component;Ljavax/swing/Icon;)V

    return-void
.end method

.method public addTab(Ljava/lang/String;Ljava/awt/Component;Ljavax/swing/Icon;)V
    .locals 3

    .line 2
    :try_start_0
    move-object v0, p2

    check-cast v0, Ljavax/swing/JComponent;

    const-string v1, "isClosable"

    invoke-virtual {v0, v1}, Ljavax/swing/JComponent;->getClientProperty(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    goto :goto_1

    .line 4
    :catch_0
    :cond_1
    :goto_0
    new-instance v0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;

    invoke-direct {v0, p0, p3}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;-><init>(Lorg/teleal/common/swingfwk/ClosableTabbedPane;Ljavax/swing/Icon;)V

    move-object p3, v0

    :goto_1
    invoke-super {p0, p1, p3, p2}, Ljavax/swing/JTabbedPane;->addTab(Ljava/lang/String;Ljavax/swing/Icon;Ljava/awt/Component;)V

    .line 5
    iget-object p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->headerViewport:Ljavax/swing/JViewport;

    if-nez p1, :cond_3

    .line 6
    invoke-virtual {p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getComponents()[Ljava/awt/Component;

    move-result-object p1

    array-length p2, p1

    const/4 p3, 0x0

    :goto_2
    if-ge p3, p2, :cond_3

    aget-object v0, p1, p3

    .line 7
    invoke-virtual {v0}, Ljava/awt/Component;->getName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "TabbedPane.scrollableViewport"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 8
    check-cast v0, Ljavax/swing/JViewport;

    iput-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->headerViewport:Ljavax/swing/JViewport;

    :cond_2
    add-int/lit8 p3, p3, 0x1

    goto :goto_2

    :cond_3
    return-void
.end method

.method public fireCloseTab(I)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljavax/swing/event/EventListenerList;->getListenerList()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v1, :cond_1

    .line 11
    .line 12
    aget-object v4, v0, v3

    .line 13
    .line 14
    instance-of v5, v4, Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;

    .line 15
    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    check-cast v4, Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;

    .line 19
    .line 20
    invoke-interface {v4, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;->closeTab(I)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x1

    .line 31
    :goto_1
    return v2
.end method

.method public getCloseableTabbedPaneListener()[Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 2
    .line 3
    const-class v1, Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljavax/swing/event/EventListenerList;->getListeners(Ljava/lang/Class;)[Ljava/util/EventListener;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, [Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;

    .line 10
    .line 11
    return-object v0
.end method

.method public mouseClicked(Ljava/awt/event/MouseEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->processMouseEvents(Ljava/awt/event/MouseEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public mouseDragged(Ljava/awt/event/MouseEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->processMouseEvents(Ljava/awt/event/MouseEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public mouseEntered(Ljava/awt/event/MouseEvent;)V
    .locals 0

    return-void
.end method

.method public mouseExited(Ljava/awt/event/MouseEvent;)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getTabCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-ge v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->getIconAt(I)Ljavax/swing/Icon;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {v1, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->access$002(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {p0}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->repaint()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public mouseMoved(Ljava/awt/event/MouseEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->processMouseEvents(Ljava/awt/event/MouseEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public mousePressed(Ljava/awt/event/MouseEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->processMouseEvents(Ljava/awt/event/MouseEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public mouseReleased(Ljava/awt/event/MouseEvent;)V
    .locals 0

    return-void
.end method

.method public removeCloseableTabbedPaneListener(Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->listenerList:Ljavax/swing/event/EventListenerList;

    .line 2
    .line 3
    const-class v1, Lorg/teleal/common/swingfwk/ClosableTabbedPaneListener;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Ljavax/swing/event/EventListenerList;->remove(Ljava/lang/Class;Ljava/util/EventListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCloseIcons(Ljavax/swing/Icon;Ljavax/swing/Icon;Ljavax/swing/Icon;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->normalCloseIcon:Ljavax/swing/Icon;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->hooverCloseIcon:Ljavax/swing/Icon;

    .line 4
    .line 5
    iput-object p3, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->pressedCloseIcon:Ljavax/swing/Icon;

    .line 6
    .line 7
    return-void
.end method
