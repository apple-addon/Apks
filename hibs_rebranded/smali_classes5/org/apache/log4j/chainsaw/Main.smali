.class public Lorg/apache/log4j/chainsaw/Main;
.super Ljavax/swing/JFrame;
.source "SourceFile"


# static fields
.field private static final DEFAULT_PORT:I = 0x115d

.field private static final LOG:Lorg/apache/log4j/Logger;

.field public static final PORT_PROP_NAME:Ljava/lang/String; = "chainsaw.port"

.field static synthetic class$org$apache$log4j$chainsaw$Main:Ljava/lang/Class;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lorg/apache/log4j/chainsaw/Main;->class$org$apache$log4j$chainsaw$Main:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "org.apache.log4j.chainsaw.Main"

    .line 6
    .line 7
    invoke-static {v0}, Lorg/apache/log4j/chainsaw/Main;->class$(Ljava/lang/String;)Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lorg/apache/log4j/chainsaw/Main;->class$org$apache$log4j$chainsaw$Main:Ljava/lang/Class;

    .line 12
    .line 13
    :cond_0
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lorg/apache/log4j/chainsaw/Main;->LOG:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>()V
    .locals 7

    .line 1
    const-string v0, "CHAINSAW"

    .line 2
    .line 3
    const-string v1, "CHAINSAW - Log4J Log Viewer"

    .line 4
    .line 5
    invoke-direct {p0, v1}, Ljavax/swing/JFrame;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lorg/apache/log4j/chainsaw/MyTableModel;

    .line 9
    .line 10
    invoke-direct {v1}, Lorg/apache/log4j/chainsaw/MyTableModel;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Ljavax/swing/JMenuBar;

    .line 14
    .line 15
    invoke-direct {v2}, Ljavax/swing/JMenuBar;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lorg/apache/log4j/chainsaw/Main;->setJMenuBar(Ljavax/swing/JMenuBar;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Ljavax/swing/JMenu;

    .line 22
    .line 23
    const-string v4, "File"

    .line 24
    .line 25
    invoke-direct {v3, v4}, Ljavax/swing/JMenu;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljavax/swing/JMenuBar;->add(Ljavax/swing/JMenu;)Ljavax/swing/JMenu;

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    :try_start_0
    new-instance v4, Lorg/apache/log4j/chainsaw/LoadXMLAction;

    .line 33
    .line 34
    invoke-direct {v4, p0, v1}, Lorg/apache/log4j/chainsaw/LoadXMLAction;-><init>(Ljavax/swing/JFrame;Lorg/apache/log4j/chainsaw/MyTableModel;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Ljavax/swing/JMenuItem;

    .line 38
    .line 39
    const-string v6, "Load file..."

    .line 40
    .line 41
    invoke-direct {v5, v6}, Ljavax/swing/JMenuItem;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v5}, Ljavax/swing/JMenu;->add(Ljavax/swing/JMenuItem;)Ljavax/swing/JMenuItem;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v4}, Ljavax/swing/JMenuItem;->addActionListener(Ljava/awt/event/ActionListener;)V
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :catch_0
    move-exception v4

    .line 52
    goto :goto_0

    .line 53
    :catch_1
    move-exception v4

    .line 54
    goto :goto_1

    .line 55
    :goto_0
    sget-object v5, Lorg/apache/log4j/chainsaw/Main;->LOG:Lorg/apache/log4j/Logger;

    .line 56
    .line 57
    const-string v6, "Unable to create the action to load XML files"

    .line 58
    .line 59
    invoke-virtual {v5, v6, v4}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    const-string v4, "Unable to create a XML parser - unable to load XML events."

    .line 63
    .line 64
    invoke-static {p0, v4, v0, v2}, Ljavax/swing/JOptionPane;->showMessageDialog(Ljava/awt/Component;Ljava/lang/Object;Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :goto_1
    sget-object v5, Lorg/apache/log4j/chainsaw/Main;->LOG:Lorg/apache/log4j/Logger;

    .line 69
    .line 70
    const-string v6, "Missing classes for XML parser"

    .line 71
    .line 72
    invoke-virtual {v5, v6, v4}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    const-string v4, "XML parser not in classpath - unable to load XML events."

    .line 76
    .line 77
    invoke-static {p0, v4, v0, v2}, Ljavax/swing/JOptionPane;->showMessageDialog(Ljava/awt/Component;Ljava/lang/Object;Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    :goto_2
    new-instance v0, Ljavax/swing/JMenuItem;

    .line 81
    .line 82
    const-string v4, "Exit"

    .line 83
    .line 84
    invoke-direct {v0, v4}, Ljavax/swing/JMenuItem;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v0}, Ljavax/swing/JMenu;->add(Ljavax/swing/JMenuItem;)Ljavax/swing/JMenuItem;

    .line 88
    .line 89
    .line 90
    sget-object v3, Lorg/apache/log4j/chainsaw/ExitAction;->INSTANCE:Lorg/apache/log4j/chainsaw/ExitAction;

    .line 91
    .line 92
    invoke-virtual {v0, v3}, Ljavax/swing/JMenuItem;->addActionListener(Ljava/awt/event/ActionListener;)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Lorg/apache/log4j/chainsaw/ControlPanel;

    .line 96
    .line 97
    invoke-direct {v0, v1}, Lorg/apache/log4j/chainsaw/ControlPanel;-><init>(Lorg/apache/log4j/chainsaw/MyTableModel;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lorg/apache/log4j/chainsaw/Main;->getContentPane()Ljava/awt/Container;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const-string v4, "North"

    .line 105
    .line 106
    invoke-virtual {v3, v0, v4}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v0, Ljavax/swing/JTable;

    .line 110
    .line 111
    invoke-direct {v0, v1}, Ljavax/swing/JTable;-><init>(Ljavax/swing/table/TableModel;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2}, Ljavax/swing/JTable;->setSelectionMode(I)V

    .line 115
    .line 116
    .line 117
    new-instance v3, Ljavax/swing/JScrollPane;

    .line 118
    .line 119
    invoke-direct {v3, v0}, Ljavax/swing/JScrollPane;-><init>(Ljava/awt/Component;)V

    .line 120
    .line 121
    .line 122
    const-string v4, "Events: "

    .line 123
    .line 124
    invoke-static {v4}, Ljavax/swing/BorderFactory;->createTitledBorder(Ljava/lang/String;)Ljavax/swing/border/TitledBorder;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {v3, v4}, Ljavax/swing/JScrollPane;->setBorder(Ljavax/swing/border/Border;)V

    .line 129
    .line 130
    .line 131
    new-instance v4, Ljava/awt/Dimension;

    .line 132
    .line 133
    const/16 v5, 0x384

    .line 134
    .line 135
    const/16 v6, 0x12c

    .line 136
    .line 137
    invoke-direct {v4, v5, v6}, Ljava/awt/Dimension;-><init>(II)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3, v4}, Ljavax/swing/JScrollPane;->setPreferredSize(Ljava/awt/Dimension;)V

    .line 141
    .line 142
    .line 143
    new-instance v4, Lorg/apache/log4j/chainsaw/DetailPanel;

    .line 144
    .line 145
    invoke-direct {v4, v0, v1}, Lorg/apache/log4j/chainsaw/DetailPanel;-><init>(Ljavax/swing/JTable;Lorg/apache/log4j/chainsaw/MyTableModel;)V

    .line 146
    .line 147
    .line 148
    new-instance v0, Ljava/awt/Dimension;

    .line 149
    .line 150
    invoke-direct {v0, v5, v6}, Ljava/awt/Dimension;-><init>(II)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4, v0}, Ljavax/swing/JPanel;->setPreferredSize(Ljava/awt/Dimension;)V

    .line 154
    .line 155
    .line 156
    new-instance v0, Ljavax/swing/JSplitPane;

    .line 157
    .line 158
    invoke-direct {v0, v2, v3, v4}, Ljavax/swing/JSplitPane;-><init>(ILjava/awt/Component;Ljava/awt/Component;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Lorg/apache/log4j/chainsaw/Main;->getContentPane()Ljava/awt/Container;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const-string v3, "Center"

    .line 166
    .line 167
    invoke-virtual {v2, v0, v3}, Ljava/awt/Container;->add(Ljava/awt/Component;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    new-instance v0, Lorg/apache/log4j/chainsaw/Main$1;

    .line 171
    .line 172
    invoke-direct {v0, p0}, Lorg/apache/log4j/chainsaw/Main$1;-><init>(Lorg/apache/log4j/chainsaw/Main;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v0}, Lorg/apache/log4j/chainsaw/Main;->addWindowListener(Ljava/awt/event/WindowListener;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lorg/apache/log4j/chainsaw/Main;->pack()V

    .line 179
    .line 180
    .line 181
    const/4 v0, 0x1

    .line 182
    invoke-virtual {p0, v0}, Lorg/apache/log4j/chainsaw/Main;->setVisible(Z)V

    .line 183
    .line 184
    .line 185
    invoke-direct {p0, v1}, Lorg/apache/log4j/chainsaw/Main;->setupReceiver(Lorg/apache/log4j/chainsaw/MyTableModel;)V

    .line 186
    .line 187
    .line 188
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

.method private static initLog4J()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/Properties;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Properties;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "log4j.rootLogger"

    .line 7
    .line 8
    const-string v2, "DEBUG, A1"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const-string v1, "log4j.appender.A1"

    .line 14
    .line 15
    const-string v2, "org.apache.log4j.ConsoleAppender"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    const-string v1, "log4j.appender.A1.layout"

    .line 21
    .line 22
    const-string v2, "org.apache.log4j.TTCCLayout"

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Lorg/apache/log4j/PropertyConfigurator;->configure(Ljava/util/Properties;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {}, Lorg/apache/log4j/chainsaw/Main;->initLog4J()V

    .line 2
    .line 3
    .line 4
    new-instance p0, Lorg/apache/log4j/chainsaw/Main;

    .line 5
    .line 6
    invoke-direct {p0}, Lorg/apache/log4j/chainsaw/Main;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private setupReceiver(Lorg/apache/log4j/chainsaw/MyTableModel;)V
    .locals 7

    .line 1
    const-string v0, "chainsaw.port"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "CHAINSAW"

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    sget-object v4, Lorg/apache/log4j/chainsaw/Main;->LOG:Lorg/apache/log4j/Logger;

    .line 19
    .line 20
    new-instance v5, Ljava/lang/StringBuffer;

    .line 21
    .line 22
    invoke-direct {v5}, Ljava/lang/StringBuffer;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v6, "Unable to parse chainsaw.port property with value "

    .line 26
    .line 27
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    const-string v6, "."

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->fatal(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v4, Ljava/lang/StringBuffer;

    .line 46
    .line 47
    invoke-direct {v4}, Ljava/lang/StringBuffer;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v5, "Unable to parse port number from \'"

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    const-string v0, "\', quitting."

    .line 59
    .line 60
    invoke-virtual {v4, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p0, v0, v3, v2}, Ljavax/swing/JOptionPane;->showMessageDialog(Ljava/awt/Component;Ljava/lang/Object;Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    .line 71
    .line 72
    .line 73
    :cond_0
    const/16 v0, 0x115d

    .line 74
    .line 75
    :goto_0
    :try_start_1
    new-instance v4, Lorg/apache/log4j/chainsaw/LoggingReceiver;

    .line 76
    .line 77
    invoke-direct {v4, p1, v0}, Lorg/apache/log4j/chainsaw/LoggingReceiver;-><init>(Lorg/apache/log4j/chainsaw/MyTableModel;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catch_1
    move-exception p1

    .line 85
    sget-object v4, Lorg/apache/log4j/chainsaw/Main;->LOG:Lorg/apache/log4j/Logger;

    .line 86
    .line 87
    const-string v5, "Unable to connect to socket server, quiting"

    .line 88
    .line 89
    invoke-virtual {v4, v5, p1}, Lorg/apache/log4j/Category;->fatal(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    new-instance p1, Ljava/lang/StringBuffer;

    .line 93
    .line 94
    invoke-direct {p1}, Ljava/lang/StringBuffer;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v4, "Unable to create socket on port "

    .line 98
    .line 99
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 103
    .line 104
    .line 105
    const-string v0, ", quitting."

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p0, p1, v3, v2}, Ljavax/swing/JOptionPane;->showMessageDialog(Ljava/awt/Component;Ljava/lang/Object;Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    .line 118
    .line 119
    .line 120
    :goto_1
    return-void
.end method
