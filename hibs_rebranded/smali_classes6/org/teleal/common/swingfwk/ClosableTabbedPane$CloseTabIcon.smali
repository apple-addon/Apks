.class Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/swing/Icon;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/teleal/common/swingfwk/ClosableTabbedPane;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CloseTabIcon"
.end annotation


# instance fields
.field private fileIcon:Ljavax/swing/Icon;

.field private height:I

.field private mouseover:Z

.field private mousepressed:Z

.field final synthetic this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

.field private width:I

.field private x_pos:I

.field private y_pos:I


# direct methods
.method public constructor <init>(Lorg/teleal/common/swingfwk/ClosableTabbedPane;Ljavax/swing/Icon;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mouseover:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mousepressed:Z

    .line 10
    .line 11
    iput-object p2, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->fileIcon:Ljavax/swing/Icon;

    .line 12
    .line 13
    const/16 p1, 0x10

    .line 14
    .line 15
    iput p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->width:I

    .line 16
    .line 17
    iput p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->height:I

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic access$002(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mouseover:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$102(Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mousepressed:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public getBounds()Ljava/awt/Rectangle;
    .locals 5

    .line 1
    new-instance v0, Ljava/awt/Rectangle;

    .line 2
    .line 3
    iget v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->x_pos:I

    .line 4
    .line 5
    iget v2, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->y_pos:I

    .line 6
    .line 7
    iget v3, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->width:I

    .line 8
    .line 9
    iget v4, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->height:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/awt/Rectangle;-><init>(IIII)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public getIconHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->height:I

    .line 2
    .line 3
    return v0
.end method

.method public getIconWidth()I
    .locals 2

    .line 1
    iget v0, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->width:I

    .line 2
    .line 3
    iget-object v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->fileIcon:Ljavax/swing/Icon;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-interface {v1}, Ljavax/swing/Icon;->getIconWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    add-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public paintIcon(Ljava/awt/Component;Ljava/awt/Graphics;II)V
    .locals 9

    .line 1
    :try_start_0
    move-object v0, p1

    .line 2
    check-cast v0, Ljavax/swing/JTabbedPane;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljavax/swing/JTabbedPane;->getUI()Ljavax/swing/plaf/TabbedPaneUI;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1, v0, p3, p4}, Ljavax/swing/plaf/TabbedPaneUI;->tabForCoordinate(Ljavax/swing/JTabbedPane;II)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Ljavax/swing/JTabbedPane;->getComponentAt(I)Ljava/awt/Component;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljavax/swing/JComponent;

    .line 17
    .line 18
    const-string v1, "isClosable"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljavax/swing/JComponent;->getClientProperty(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    check-cast v0, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    if-eqz v0, :cond_6

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catch_0
    nop

    .line 36
    :cond_0
    :goto_0
    iput p3, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->x_pos:I

    .line 37
    .line 38
    iput p4, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->y_pos:I

    .line 39
    .line 40
    add-int/lit8 v0, p4, 0x1

    .line 41
    .line 42
    iget-object v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 43
    .line 44
    invoke-static {v1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->access$200(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    iget-boolean v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mouseover:Z

    .line 51
    .line 52
    if-nez v1, :cond_1

    .line 53
    .line 54
    iget-object p4, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 55
    .line 56
    invoke-static {p4}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->access$200(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;

    .line 57
    .line 58
    .line 59
    move-result-object p4

    .line 60
    invoke-interface {p4, p1, p2, p3, v0}, Ljavax/swing/Icon;->paintIcon(Ljava/awt/Component;Ljava/awt/Graphics;II)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_1
    iget-object v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 66
    .line 67
    invoke-static {v1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->access$300(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    iget-boolean v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mouseover:Z

    .line 74
    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    iget-boolean v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mousepressed:Z

    .line 78
    .line 79
    if-nez v1, :cond_2

    .line 80
    .line 81
    iget-object p4, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 82
    .line 83
    invoke-static {p4}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->access$300(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;

    .line 84
    .line 85
    .line 86
    move-result-object p4

    .line 87
    invoke-interface {p4, p1, p2, p3, v0}, Ljavax/swing/Icon;->paintIcon(Ljava/awt/Component;Ljava/awt/Graphics;II)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_1

    .line 91
    .line 92
    :cond_2
    iget-object v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 93
    .line 94
    invoke-static {v1}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->access$400(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_3

    .line 99
    .line 100
    iget-boolean v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mousepressed:Z

    .line 101
    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    iget-object p4, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->this$0:Lorg/teleal/common/swingfwk/ClosableTabbedPane;

    .line 105
    .line 106
    invoke-static {p4}, Lorg/teleal/common/swingfwk/ClosableTabbedPane;->access$400(Lorg/teleal/common/swingfwk/ClosableTabbedPane;)Ljavax/swing/Icon;

    .line 107
    .line 108
    .line 109
    move-result-object p4

    .line 110
    invoke-interface {p4, p1, p2, p3, v0}, Ljavax/swing/Icon;->paintIcon(Ljava/awt/Component;Ljava/awt/Graphics;II)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    add-int/lit8 v0, p4, 0x2

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/awt/Graphics;->getColor()Ljava/awt/Color;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget-boolean v2, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mousepressed:Z

    .line 121
    .line 122
    if-eqz v2, :cond_4

    .line 123
    .line 124
    iget-boolean v2, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mouseover:Z

    .line 125
    .line 126
    if-eqz v2, :cond_4

    .line 127
    .line 128
    sget-object v2, Ljava/awt/Color;->WHITE:Ljava/awt/Color;

    .line 129
    .line 130
    invoke-virtual {p2, v2}, Ljava/awt/Graphics;->setColor(Ljava/awt/Color;)V

    .line 131
    .line 132
    .line 133
    add-int/lit8 v2, p3, 0x1

    .line 134
    .line 135
    const/16 v3, 0xc

    .line 136
    .line 137
    const/16 v4, 0xd

    .line 138
    .line 139
    invoke-virtual {p2, v2, v0, v3, v4}, Ljava/awt/Graphics;->fillRect(IIII)V

    .line 140
    .line 141
    .line 142
    :cond_4
    sget-object v2, Ljava/awt/Color;->black:Ljava/awt/Color;

    .line 143
    .line 144
    invoke-virtual {p2, v2}, Ljava/awt/Graphics;->setColor(Ljava/awt/Color;)V

    .line 145
    .line 146
    .line 147
    add-int/lit8 v2, p3, 0x1

    .line 148
    .line 149
    add-int/lit8 v3, p3, 0xc

    .line 150
    .line 151
    invoke-virtual {p2, v2, v0, v3, v0}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 152
    .line 153
    .line 154
    add-int/lit8 v4, p4, 0xf

    .line 155
    .line 156
    invoke-virtual {p2, v2, v4, v3, v4}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 157
    .line 158
    .line 159
    add-int/lit8 v2, p4, 0x3

    .line 160
    .line 161
    add-int/lit8 v3, p4, 0xe

    .line 162
    .line 163
    invoke-virtual {p2, p3, v2, p3, v3}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 164
    .line 165
    .line 166
    add-int/lit8 v4, p3, 0xd

    .line 167
    .line 168
    invoke-virtual {p2, v4, v2, v4, v3}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 169
    .line 170
    .line 171
    add-int/lit8 v2, p3, 0x3

    .line 172
    .line 173
    add-int/lit8 v3, p4, 0x5

    .line 174
    .line 175
    add-int/lit8 v4, p3, 0xa

    .line 176
    .line 177
    add-int/lit8 v5, p4, 0xc

    .line 178
    .line 179
    invoke-virtual {p2, v2, v3, v4, v5}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 180
    .line 181
    .line 182
    iget-boolean v6, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->mouseover:Z

    .line 183
    .line 184
    if-eqz v6, :cond_5

    .line 185
    .line 186
    sget-object v6, Ljava/awt/Color;->GRAY:Ljava/awt/Color;

    .line 187
    .line 188
    invoke-virtual {p2, v6}, Ljava/awt/Graphics;->setColor(Ljava/awt/Color;)V

    .line 189
    .line 190
    .line 191
    :cond_5
    add-int/lit8 v6, p4, 0x6

    .line 192
    .line 193
    add-int/lit8 v7, p3, 0x9

    .line 194
    .line 195
    invoke-virtual {p2, v2, v6, v7, v5}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 196
    .line 197
    .line 198
    add-int/lit8 v8, p3, 0x4

    .line 199
    .line 200
    add-int/lit8 p4, p4, 0xb

    .line 201
    .line 202
    invoke-virtual {p2, v8, v3, v4, p4}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p2, v4, v3, v2, v5}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v4, v6, v8, v5}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, v7, v3, v2, p4}, Ljava/awt/Graphics;->drawLine(IIII)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p2, v1}, Ljava/awt/Graphics;->setColor(Ljava/awt/Color;)V

    .line 215
    .line 216
    .line 217
    iget-object p4, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->fileIcon:Ljavax/swing/Icon;

    .line 218
    .line 219
    if-eqz p4, :cond_6

    .line 220
    .line 221
    iget v1, p0, Lorg/teleal/common/swingfwk/ClosableTabbedPane$CloseTabIcon;->width:I

    .line 222
    .line 223
    add-int/2addr p3, v1

    .line 224
    invoke-interface {p4, p1, p2, p3, v0}, Ljavax/swing/Icon;->paintIcon(Ljava/awt/Component;Ljava/awt/Graphics;II)V

    .line 225
    .line 226
    .line 227
    :cond_6
    :goto_1
    return-void
.end method
