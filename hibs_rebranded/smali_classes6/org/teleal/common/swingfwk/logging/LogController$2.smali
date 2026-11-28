.class Lorg/teleal/common/swingfwk/logging/LogController$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/swing/event/ListSelectionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/teleal/common/swingfwk/logging/LogController;-><init>(Lorg/teleal/common/swingfwk/Controller;Lorg/teleal/common/swingfwk/logging/LogController$Expiration;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/common/swingfwk/logging/LogController;


# direct methods
.method public constructor <init>(Lorg/teleal/common/swingfwk/logging/LogController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public valueChanged(Ljavax/swing/event/ListSelectionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljavax/swing/event/ListSelectionEvent;->getValueIsAdjusting()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljavax/swing/event/ListSelectionEvent;->getSource()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 13
    .line 14
    invoke-static {v0}, Lorg/teleal/common/swingfwk/logging/LogController;->access$000(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JTable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljavax/swing/JTable;->getSelectionModel()Ljavax/swing/ListSelectionModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-ne p1, v0, :cond_5

    .line 23
    .line 24
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 25
    .line 26
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$000(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JTable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Ljavax/swing/JTable;->getSelectedRows()[I

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v0, 0x0

    .line 35
    if-eqz p1, :cond_4

    .line 36
    .line 37
    array-length v1, p1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    array-length v1, p1

    .line 42
    const/4 v2, 0x1

    .line 43
    if-ne v1, v2, :cond_3

    .line 44
    .line 45
    iget-object v1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 46
    .line 47
    invoke-static {v1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$100(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, v2}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 55
    .line 56
    invoke-static {v1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$300(Lorg/teleal/common/swingfwk/logging/LogController;)Lorg/teleal/common/swingfwk/logging/LogTableModel;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    aget p1, p1, v0

    .line 61
    .line 62
    invoke-virtual {v1, p1, v0}, Lorg/teleal/common/swingfwk/logging/LogTableModel;->getValueAt(II)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lorg/teleal/common/swingfwk/logging/LogMessage;

    .line 67
    .line 68
    invoke-virtual {p1}, Lorg/teleal/common/swingfwk/logging/LogMessage;->getMessage()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iget-object v1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 77
    .line 78
    invoke-virtual {v1}, Lorg/teleal/common/swingfwk/logging/LogController;->getExpandMessageCharacterLimit()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-le p1, v1, :cond_2

    .line 83
    .line 84
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 85
    .line 86
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$200(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1, v2}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 95
    .line 96
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$200(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, v0}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_3
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 105
    .line 106
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$100(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1, v2}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 114
    .line 115
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$200(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v0}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    :goto_0
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 124
    .line 125
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$100(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1, v0}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, Lorg/teleal/common/swingfwk/logging/LogController$2;->this$0:Lorg/teleal/common/swingfwk/logging/LogController;

    .line 133
    .line 134
    invoke-static {p1}, Lorg/teleal/common/swingfwk/logging/LogController;->access$200(Lorg/teleal/common/swingfwk/logging/LogController;)Ljavax/swing/JButton;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1, v0}, Ljavax/swing/JButton;->setEnabled(Z)V

    .line 139
    .line 140
    .line 141
    :cond_5
    :goto_1
    return-void
.end method
