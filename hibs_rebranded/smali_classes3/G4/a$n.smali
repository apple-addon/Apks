.class public LG4/a$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/String;

.field public c:Z

.field public final synthetic d:LG4/a;


# direct methods
.method public constructor <init>(LG4/a;Ljava/util/List;Ljava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG4/a$n;->d:LG4/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LG4/a$n;->a:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LG4/a$n;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, LG4/a$n;->c:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, LG4/a$n;->d:LG4/a;

    .line 2
    .line 3
    iget-object v1, p0, LG4/a$n;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, LG4/a;->h(LG4/a;Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, LG4/a;->g(LG4/a;I)I

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LG4/a$n;->d:LG4/a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, LG4/a;->d(LG4/a;I)I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LG4/a$n;->a:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    iget-object v2, p0, LG4/a$n;->d:LG4/a;

    .line 37
    .line 38
    invoke-static {v2}, LG4/a;->i(LG4/a;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    new-instance v2, Ljava/io/File;

    .line 45
    .line 46
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/io/File;->canRead()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_1

    .line 54
    .line 55
    new-instance v1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v3, "can\'t read:"

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-string v2, "FileTool"

    .line 77
    .line 78
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, LG4/a$n;->d:LG4/a;

    .line 82
    .line 83
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget-object v2, p0, LG4/a$n;->d:LG4/a;

    .line 92
    .line 93
    iget-object v2, v2, LG4/a;->o:Landroid/os/Handler;

    .line 94
    .line 95
    invoke-virtual {v2, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    iget-object v2, p0, LG4/a$n;->d:LG4/a;

    .line 100
    .line 101
    iget-object v3, p0, LG4/a$n;->b:Ljava/lang/String;

    .line 102
    .line 103
    iget-boolean v4, p0, LG4/a$n;->c:Z

    .line 104
    .line 105
    invoke-virtual {v2, v1, v3, v4}, LG4/a;->D(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, LG4/a$n;->d:LG4/a;

    .line 109
    .line 110
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 111
    .line 112
    const/4 v2, 0x1

    .line 113
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    iget-object v2, p0, LG4/a$n;->d:LG4/a;

    .line 118
    .line 119
    iget-object v2, v2, LG4/a;->o:Landroid/os/Handler;

    .line 120
    .line 121
    invoke-virtual {v2, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    iget-object v0, p0, LG4/a$n;->d:LG4/a;

    .line 126
    .line 127
    iget-object v0, v0, LG4/a;->o:Landroid/os/Handler;

    .line 128
    .line 129
    const/4 v1, 0x7

    .line 130
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    iget-object v1, p0, LG4/a$n;->d:LG4/a;

    .line 135
    .line 136
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 137
    .line 138
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, LG4/a$n;->d:LG4/a;

    .line 142
    .line 143
    iget-object v0, v0, LG4/a;->o:Landroid/os/Handler;

    .line 144
    .line 145
    const/4 v1, 0x2

    .line 146
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iget-object v1, p0, LG4/a$n;->d:LG4/a;

    .line 151
    .line 152
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 153
    .line 154
    const-wide/16 v2, 0x12c

    .line 155
    .line 156
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, LG4/a$n;->d:LG4/a;

    .line 160
    .line 161
    invoke-static {v0}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    if-eqz v0, :cond_3

    .line 166
    .line 167
    iget-object v0, p0, LG4/a$n;->d:LG4/a;

    .line 168
    .line 169
    invoke-static {v0}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const/4 v1, 0x0

    .line 174
    iget-object v2, p0, LG4/a$n;->b:Ljava/lang/String;

    .line 175
    .line 176
    invoke-interface {v0, v1, v2}, LG4/a$l;->a(Ljava/util/List;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    :cond_3
    return-void
.end method
