.class public LM6/l2$d;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/l2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:LM6/l2;


# direct methods
.method public constructor <init>(LM6/l2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/l2$d;->a:LM6/l2;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 6
    .line 7
    const-string v0, "single"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, v0}, LM6/l2;->N1(LM6/l2;Z)Z

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 17
    .line 18
    const-string v0, "position"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {p2, v0}, LM6/l2;->P1(LM6/l2;I)I

    .line 25
    .line 26
    .line 27
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 28
    .line 29
    const-string v0, "isSource"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {p2, v0}, LM6/l2;->S1(LM6/l2;Z)Z

    .line 36
    .line 37
    .line 38
    const-string p2, "setPosition"

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getIntegerArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v1, "isRemoveSigle=="

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, LM6/l2$d;->a:LM6/l2;

    .line 57
    .line 58
    invoke-static {v1}, LM6/l2;->M1(LM6/l2;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v1, "deletePosition=="

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, LM6/l2$d;->a:LM6/l2;

    .line 83
    .line 84
    invoke-static {v1}, LM6/l2;->O1(LM6/l2;)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v1, "isDeleteSource=="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, LM6/l2$d;->a:LM6/l2;

    .line 109
    .line 110
    invoke-static {v1}, LM6/l2;->Q1(LM6/l2;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 125
    .line 126
    invoke-static {p2, p1}, LM6/l2;->T1(LM6/l2;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 127
    .line 128
    .line 129
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 130
    .line 131
    invoke-static {p2}, LM6/l2;->Q1(LM6/l2;)Z

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-eqz p2, :cond_0

    .line 136
    .line 137
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 138
    .line 139
    invoke-static {p2, p1}, LM6/l2;->U1(LM6/l2;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 140
    .line 141
    .line 142
    new-instance p1, Landroid/os/Message;

    .line 143
    .line 144
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 145
    .line 146
    .line 147
    const/4 p2, 0x4

    .line 148
    iput p2, p1, Landroid/os/Message;->what:I

    .line 149
    .line 150
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 151
    .line 152
    iget-object p2, p2, LM6/l2;->L:Landroid/os/Handler;

    .line 153
    .line 154
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_0
    iget-object p1, p0, LM6/l2$d;->a:LM6/l2;

    .line 159
    .line 160
    invoke-static {p1}, LM6/l2;->M1(LM6/l2;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_1

    .line 165
    .line 166
    new-instance p1, Landroid/os/Message;

    .line 167
    .line 168
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 169
    .line 170
    .line 171
    const/4 p2, 0x2

    .line 172
    iput p2, p1, Landroid/os/Message;->what:I

    .line 173
    .line 174
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 175
    .line 176
    iget-object p2, p2, LM6/l2;->L:Landroid/os/Handler;

    .line 177
    .line 178
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_1
    new-instance p1, Landroid/os/Message;

    .line 183
    .line 184
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 185
    .line 186
    .line 187
    const/4 p2, 0x3

    .line 188
    iput p2, p1, Landroid/os/Message;->what:I

    .line 189
    .line 190
    iget-object p2, p0, LM6/l2$d;->a:LM6/l2;

    .line 191
    .line 192
    iget-object p2, p2, LM6/l2;->L:Landroid/os/Handler;

    .line 193
    .line 194
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 195
    .line 196
    .line 197
    :goto_0
    return-void
.end method
