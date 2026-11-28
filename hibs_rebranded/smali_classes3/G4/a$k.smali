.class public LG4/a$k;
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
    name = "k"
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

.field public final synthetic b:LG4/a;


# direct methods
.method public constructor <init>(LG4/a;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG4/a$k;->b:LG4/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LG4/a$k;->a:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, LG4/a$k;->b:LG4/a;

    .line 2
    .line 3
    iget-object v1, p0, LG4/a$k;->a:Ljava/util/List;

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
    iget-object v0, p0, LG4/a$k;->b:LG4/a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {v0, v1}, LG4/a;->d(LG4/a;I)I

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LG4/a$k;->a:Ljava/util/List;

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
    if-eqz v1, :cond_3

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
    iget-object v2, p0, LG4/a$k;->b:LG4/a;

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
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/io/File;->canWrite()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    iget-object v1, p0, LG4/a$k;->b:LG4/a;

    .line 62
    .line 63
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 64
    .line 65
    const/16 v2, 0x9

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, LG4/a$k;->b:LG4/a;

    .line 72
    .line 73
    iget-object v2, v2, LG4/a;->o:Landroid/os/Handler;

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget-object v1, p0, LG4/a$k;->b:LG4/a;

    .line 80
    .line 81
    const/4 v3, 0x1

    .line 82
    invoke-static {v1, v2, v3}, LG4/a;->k(LG4/a;Ljava/io/File;Z)Z

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, LG4/a$k;->b:LG4/a;

    .line 86
    .line 87
    invoke-static {v1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_0

    .line 92
    .line 93
    iget-object v1, p0, LG4/a$k;->b:LG4/a;

    .line 94
    .line 95
    invoke-static {v1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-interface {v1}, LG4/a$l;->deletdThreadStart()V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    const-string v1, "FileTool"

    .line 104
    .line 105
    const-string v2, "Delete Error,File not exists"

    .line 106
    .line 107
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    iget-object v0, p0, LG4/a$k;->b:LG4/a;

    .line 112
    .line 113
    iget-object v0, v0, LG4/a;->o:Landroid/os/Handler;

    .line 114
    .line 115
    const/4 v1, 0x7

    .line 116
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v1, p0, LG4/a$k;->b:LG4/a;

    .line 121
    .line 122
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 123
    .line 124
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, LG4/a$k;->b:LG4/a;

    .line 128
    .line 129
    invoke-static {v0}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_4

    .line 134
    .line 135
    iget-object v0, p0, LG4/a$k;->b:LG4/a;

    .line 136
    .line 137
    invoke-static {v0}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iget-object v1, p0, LG4/a$k;->a:Ljava/util/List;

    .line 142
    .line 143
    invoke-interface {v0, v1}, LG4/a$l;->b(Ljava/util/List;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    iget-object v0, p0, LG4/a$k;->b:LG4/a;

    .line 147
    .line 148
    iget-object v0, v0, LG4/a;->o:Landroid/os/Handler;

    .line 149
    .line 150
    const/4 v1, 0x2

    .line 151
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iget-object v1, p0, LG4/a$k;->b:LG4/a;

    .line 156
    .line 157
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 158
    .line 159
    const-wide/16 v2, 0x12c

    .line 160
    .line 161
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 162
    .line 163
    .line 164
    return-void
.end method
