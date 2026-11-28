.class public Lcom/auraudio/music/sortlistview/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/sortlistview/a;->c0(Ljava/util/Collection;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/Collection;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/sortlistview/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/Collection;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a$c;->a:Ljava/util/Collection;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/sortlistview/a$c;->b:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lcom/auraudio/music/sortlistview/a;->a:Z

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/sortlistview/a;->p:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$c;->a:Ljava/util/Collection;

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 33
    .line 34
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/Artist;->name:Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$c;->b:Landroid/content/Context;

    .line 43
    .line 44
    invoke-static {v2, v0, v3}, Lcom/auraudio/music/sortlistview/a;->d(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v2, v0}, Lcom/auraudio/music/sortlistview/a;->n(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 67
    .line 68
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->p(Lcom/auraudio/music/sortlistview/a;)LF6/d;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 76
    .line 77
    iget-object v2, v0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 78
    .line 79
    sget-object v3, Lcom/auraudio/music/sortlistview/a;->w:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 89
    .line 90
    new-instance v2, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-static {v0, v2}, Lcom/auraudio/music/sortlistview/a;->f(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 100
    .line 101
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-ge v0, v2, :cond_2

    .line 110
    .line 111
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 112
    .line 113
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->e(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 118
    .line 119
    invoke-static {v3}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, LF6/e;

    .line 128
    .line 129
    invoke-virtual {v3}, LF6/e;->d()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    add-int/lit8 v0, v0, 0x1

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 144
    .line 145
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->e(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/Recorder;->setTempArtristList(Ljava/util/List;)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$c;->c:Lcom/auraudio/music/sortlistview/a;

    .line 153
    .line 154
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->u(Lcom/auraudio/music/sortlistview/a;)Landroid/os/Handler;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 159
    .line 160
    .line 161
    return-void
.end method
