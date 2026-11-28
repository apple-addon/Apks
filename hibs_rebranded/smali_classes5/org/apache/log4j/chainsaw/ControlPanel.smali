.class Lorg/apache/log4j/chainsaw/ControlPanel;
.super Ljavax/swing/JPanel;
.source "SourceFile"


# static fields
.field private static final LOG:Lorg/apache/log4j/Logger;

.field static synthetic class$org$apache$log4j$chainsaw$ControlPanel:Ljava/lang/Class;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/log4j/chainsaw/ControlPanel;->class$org$apache$log4j$chainsaw$ControlPanel:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "org.apache.log4j.chainsaw.ControlPanel"

    .line 6
    .line 7
    invoke-static {v0}, Lorg/apache/log4j/chainsaw/ControlPanel;->class$(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lorg/apache/log4j/chainsaw/ControlPanel;->class$org$apache$log4j$chainsaw$ControlPanel:Ljava/lang/Class;

    .line 12
    .line 13
    :cond_0
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lorg/apache/log4j/chainsaw/ControlPanel;->LOG:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Lorg/apache/log4j/chainsaw/MyTableModel;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljavax/swing/JPanel;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Controls: "

    .line 5
    .line 6
    invoke-static {v0}, Ljavax/swing/BorderFactory;->createTitledBorder(Ljava/lang/String;)Ljavax/swing/border/TitledBorder;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lorg/apache/log4j/chainsaw/ControlPanel;->setBorder(Ljavax/swing/border/Border;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/awt/GridBagLayout;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/awt/GridBagLayout;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v1, Ljava/awt/GridBagConstraints;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/awt/GridBagConstraints;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lorg/apache/log4j/chainsaw/ControlPanel;->setLayout(Ljava/awt/LayoutManager;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x5

    .line 27
    iput v2, v1, Ljava/awt/GridBagConstraints;->ipadx:I

    .line 28
    .line 29
    iput v2, v1, Ljava/awt/GridBagConstraints;->ipady:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    iput v3, v1, Ljava/awt/GridBagConstraints;->gridx:I

    .line 33
    .line 34
    const/16 v4, 0xd

    .line 35
    .line 36
    iput v4, v1, Ljava/awt/GridBagConstraints;->anchor:I

    .line 37
    .line 38
    iput v3, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 39
    .line 40
    new-instance v5, Ljavax/swing/JLabel;

    .line 41
    .line 42
    const-string v6, "Filter Level:"

    .line 43
    .line 44
    invoke-direct {v5, v6}, Ljavax/swing/JLabel;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v5, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v5}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 51
    .line 52
    .line 53
    iget v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 54
    .line 55
    const/4 v6, 0x1

    .line 56
    add-int/2addr v5, v6

    .line 57
    iput v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 58
    .line 59
    new-instance v5, Ljavax/swing/JLabel;

    .line 60
    .line 61
    const-string v7, "Filter Thread:"

    .line 62
    .line 63
    invoke-direct {v5, v7}, Ljavax/swing/JLabel;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v5, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v5}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 70
    .line 71
    .line 72
    iget v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 73
    .line 74
    add-int/2addr v5, v6

    .line 75
    iput v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 76
    .line 77
    new-instance v5, Ljavax/swing/JLabel;

    .line 78
    .line 79
    const-string v7, "Filter Logger:"

    .line 80
    .line 81
    invoke-direct {v5, v7}, Ljavax/swing/JLabel;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v5, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v5}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 88
    .line 89
    .line 90
    iget v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 91
    .line 92
    add-int/2addr v5, v6

    .line 93
    iput v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 94
    .line 95
    new-instance v5, Ljavax/swing/JLabel;

    .line 96
    .line 97
    const-string v7, "Filter NDC:"

    .line 98
    .line 99
    invoke-direct {v5, v7}, Ljavax/swing/JLabel;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v5, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v5}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 106
    .line 107
    .line 108
    iget v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 109
    .line 110
    add-int/2addr v5, v6

    .line 111
    iput v5, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 112
    .line 113
    new-instance v5, Ljavax/swing/JLabel;

    .line 114
    .line 115
    const-string v7, "Filter Message:"

    .line 116
    .line 117
    invoke-direct {v5, v7}, Ljavax/swing/JLabel;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v5, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v5}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 124
    .line 125
    .line 126
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 127
    .line 128
    iput-wide v7, v1, Ljava/awt/GridBagConstraints;->weightx:D

    .line 129
    .line 130
    iput v6, v1, Ljava/awt/GridBagConstraints;->gridx:I

    .line 131
    .line 132
    const/16 v5, 0x11

    .line 133
    .line 134
    iput v5, v1, Ljava/awt/GridBagConstraints;->anchor:I

    .line 135
    .line 136
    iput v3, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 137
    .line 138
    const/4 v5, 0x6

    .line 139
    new-array v5, v5, [Lorg/apache/log4j/Level;

    .line 140
    .line 141
    sget-object v7, Lorg/apache/log4j/Level;->FATAL:Lorg/apache/log4j/Level;

    .line 142
    .line 143
    aput-object v7, v5, v3

    .line 144
    .line 145
    sget-object v7, Lorg/apache/log4j/Level;->ERROR:Lorg/apache/log4j/Level;

    .line 146
    .line 147
    aput-object v7, v5, v6

    .line 148
    .line 149
    sget-object v7, Lorg/apache/log4j/Level;->WARN:Lorg/apache/log4j/Level;

    .line 150
    .line 151
    const/4 v8, 0x2

    .line 152
    aput-object v7, v5, v8

    .line 153
    .line 154
    sget-object v7, Lorg/apache/log4j/Level;->INFO:Lorg/apache/log4j/Level;

    .line 155
    .line 156
    const/4 v9, 0x3

    .line 157
    aput-object v7, v5, v9

    .line 158
    .line 159
    sget-object v7, Lorg/apache/log4j/Level;->DEBUG:Lorg/apache/log4j/Level;

    .line 160
    .line 161
    const/4 v9, 0x4

    .line 162
    aput-object v7, v5, v9

    .line 163
    .line 164
    sget-object v7, Lorg/apache/log4j/Level;->TRACE:Lorg/apache/log4j/Level;

    .line 165
    .line 166
    aput-object v7, v5, v2

    .line 167
    .line 168
    new-instance v7, Ljavax/swing/JComboBox;

    .line 169
    .line 170
    invoke-direct {v7, v5}, Ljavax/swing/JComboBox;-><init>([Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    aget-object v2, v5, v2

    .line 174
    .line 175
    invoke-virtual {v7, v2}, Ljavax/swing/JComboBox;->setSelectedItem(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v2}, Lorg/apache/log4j/chainsaw/MyTableModel;->setPriorityFilter(Lorg/apache/log4j/Priority;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v7, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v7}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v3}, Ljavax/swing/JComboBox;->setEditable(Z)V

    .line 188
    .line 189
    .line 190
    new-instance v2, Lorg/apache/log4j/chainsaw/ControlPanel$1;

    .line 191
    .line 192
    invoke-direct {v2, p0, p1, v7}, Lorg/apache/log4j/chainsaw/ControlPanel$1;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JComboBox;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v7, v2}, Ljavax/swing/JComboBox;->addActionListener(Ljava/awt/event/ActionListener;)V

    .line 196
    .line 197
    .line 198
    iput v8, v1, Ljava/awt/GridBagConstraints;->fill:I

    .line 199
    .line 200
    iget v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 201
    .line 202
    add-int/2addr v2, v6

    .line 203
    iput v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 204
    .line 205
    new-instance v2, Ljavax/swing/JTextField;

    .line 206
    .line 207
    const-string v5, ""

    .line 208
    .line 209
    invoke-direct {v2, v5}, Ljavax/swing/JTextField;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2}, Ljavax/swing/JTextField;->getDocument()Ljavax/swing/text/Document;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    new-instance v9, Lorg/apache/log4j/chainsaw/ControlPanel$2;

    .line 217
    .line 218
    invoke-direct {v9, p0, p1, v2}, Lorg/apache/log4j/chainsaw/ControlPanel$2;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JTextField;)V

    .line 219
    .line 220
    .line 221
    invoke-interface {v7, v9}, Ljavax/swing/text/Document;->addDocumentListener(Ljavax/swing/event/DocumentListener;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 228
    .line 229
    .line 230
    iget v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 231
    .line 232
    add-int/2addr v2, v6

    .line 233
    iput v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 234
    .line 235
    new-instance v2, Ljavax/swing/JTextField;

    .line 236
    .line 237
    invoke-direct {v2, v5}, Ljavax/swing/JTextField;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2}, Ljavax/swing/JTextField;->getDocument()Ljavax/swing/text/Document;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    new-instance v9, Lorg/apache/log4j/chainsaw/ControlPanel$3;

    .line 245
    .line 246
    invoke-direct {v9, p0, p1, v2}, Lorg/apache/log4j/chainsaw/ControlPanel$3;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JTextField;)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v7, v9}, Ljavax/swing/text/Document;->addDocumentListener(Ljavax/swing/event/DocumentListener;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 256
    .line 257
    .line 258
    iget v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 259
    .line 260
    add-int/2addr v2, v6

    .line 261
    iput v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 262
    .line 263
    new-instance v2, Ljavax/swing/JTextField;

    .line 264
    .line 265
    invoke-direct {v2, v5}, Ljavax/swing/JTextField;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2}, Ljavax/swing/JTextField;->getDocument()Ljavax/swing/text/Document;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    new-instance v9, Lorg/apache/log4j/chainsaw/ControlPanel$4;

    .line 273
    .line 274
    invoke-direct {v9, p0, p1, v2}, Lorg/apache/log4j/chainsaw/ControlPanel$4;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JTextField;)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v7, v9}, Ljavax/swing/text/Document;->addDocumentListener(Ljavax/swing/event/DocumentListener;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 284
    .line 285
    .line 286
    iget v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 287
    .line 288
    add-int/2addr v2, v6

    .line 289
    iput v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 290
    .line 291
    new-instance v2, Ljavax/swing/JTextField;

    .line 292
    .line 293
    invoke-direct {v2, v5}, Ljavax/swing/JTextField;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v2}, Ljavax/swing/JTextField;->getDocument()Ljavax/swing/text/Document;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    new-instance v7, Lorg/apache/log4j/chainsaw/ControlPanel$5;

    .line 301
    .line 302
    invoke-direct {v7, p0, p1, v2}, Lorg/apache/log4j/chainsaw/ControlPanel$5;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JTextField;)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v5, v7}, Ljavax/swing/text/Document;->addDocumentListener(Ljavax/swing/event/DocumentListener;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 312
    .line 313
    .line 314
    const-wide/16 v9, 0x0

    .line 315
    .line 316
    iput-wide v9, v1, Ljava/awt/GridBagConstraints;->weightx:D

    .line 317
    .line 318
    iput v8, v1, Ljava/awt/GridBagConstraints;->fill:I

    .line 319
    .line 320
    iput v4, v1, Ljava/awt/GridBagConstraints;->anchor:I

    .line 321
    .line 322
    iput v8, v1, Ljava/awt/GridBagConstraints;->gridx:I

    .line 323
    .line 324
    iput v3, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 325
    .line 326
    new-instance v2, Ljavax/swing/JButton;

    .line 327
    .line 328
    const-string v3, "Exit"

    .line 329
    .line 330
    invoke-direct {v2, v3}, Ljavax/swing/JButton;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    const/16 v3, 0x78

    .line 334
    .line 335
    invoke-virtual {v2, v3}, Ljavax/swing/JButton;->setMnemonic(C)V

    .line 336
    .line 337
    .line 338
    sget-object v3, Lorg/apache/log4j/chainsaw/ExitAction;->INSTANCE:Lorg/apache/log4j/chainsaw/ExitAction;

    .line 339
    .line 340
    invoke-virtual {v2, v3}, Ljavax/swing/JButton;->addActionListener(Ljava/awt/event/ActionListener;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 347
    .line 348
    .line 349
    iget v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 350
    .line 351
    add-int/2addr v2, v6

    .line 352
    iput v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 353
    .line 354
    new-instance v2, Ljavax/swing/JButton;

    .line 355
    .line 356
    const-string v3, "Clear"

    .line 357
    .line 358
    invoke-direct {v2, v3}, Ljavax/swing/JButton;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    const/16 v3, 0x63

    .line 362
    .line 363
    invoke-virtual {v2, v3}, Ljavax/swing/JButton;->setMnemonic(C)V

    .line 364
    .line 365
    .line 366
    new-instance v3, Lorg/apache/log4j/chainsaw/ControlPanel$6;

    .line 367
    .line 368
    invoke-direct {v3, p0, p1}, Lorg/apache/log4j/chainsaw/ControlPanel$6;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v2, v3}, Ljavax/swing/JButton;->addActionListener(Ljava/awt/event/ActionListener;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 378
    .line 379
    .line 380
    iget v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 381
    .line 382
    add-int/2addr v2, v6

    .line 383
    iput v2, v1, Ljava/awt/GridBagConstraints;->gridy:I

    .line 384
    .line 385
    new-instance v2, Ljavax/swing/JButton;

    .line 386
    .line 387
    const-string v3, "Pause"

    .line 388
    .line 389
    invoke-direct {v2, v3}, Ljavax/swing/JButton;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    const/16 v3, 0x70

    .line 393
    .line 394
    invoke-virtual {v2, v3}, Ljavax/swing/JButton;->setMnemonic(C)V

    .line 395
    .line 396
    .line 397
    new-instance v3, Lorg/apache/log4j/chainsaw/ControlPanel$7;

    .line 398
    .line 399
    invoke-direct {v3, p0, p1, v2}, Lorg/apache/log4j/chainsaw/ControlPanel$7;-><init>(Lorg/apache/log4j/chainsaw/ControlPanel;Lorg/apache/log4j/chainsaw/MyTableModel;Ljavax/swing/JButton;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v2, v3}, Ljavax/swing/JButton;->addActionListener(Ljava/awt/event/ActionListener;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0, v2, v1}, Ljava/awt/GridBagLayout;->setConstraints(Ljava/awt/Component;Ljava/awt/GridBagConstraints;)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/ControlPanel;->add(Ljava/awt/Component;)Ljava/awt/Component;

    .line 409
    .line 410
    .line 411
    return-void
.end method

.method public static synthetic class$(Ljava/lang/String;)Ljava/lang/Class;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance v0, Ljava/lang/NoClassDefFoundError;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/NoClassDefFoundError;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method
