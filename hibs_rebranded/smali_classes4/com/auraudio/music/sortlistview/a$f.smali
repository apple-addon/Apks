.class public Lcom/auraudio/music/sortlistview/a$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/sortlistview/a;->J(Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lcom/auraudio/music/sortlistview/a$h;

.field public final synthetic d:Lcom/auraudio/music/sortlistview/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a$f;->a:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/sortlistview/a$f;->b:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/sortlistview/a$f;->c:Lcom/auraudio/music/sortlistview/a$h;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$f;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {v1, v2}, Lcom/auraudio/music/sortlistview/a;->i(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v1, v2}, Lcom/auraudio/music/sortlistview/a;->n(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 24
    .line 25
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->j(Lcom/auraudio/music/sortlistview/a;)LF6/a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 35
    .line 36
    invoke-static {v3}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-ge v2, v3, :cond_0

    .line 45
    .line 46
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 47
    .line 48
    invoke-static {v3}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, LF6/e;

    .line 57
    .line 58
    invoke-virtual {v3}, LF6/e;->c()Ljava/io/File;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 74
    .line 75
    iget-object v4, p0, Lcom/auraudio/music/sortlistview/a$f;->b:Ljava/util/List;

    .line 76
    .line 77
    invoke-static {v3, v4}, Lcom/auraudio/music/sortlistview/a;->i(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-static {v3, v4}, Lcom/auraudio/music/sortlistview/a;->n(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 85
    .line 86
    invoke-static {v3}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    iget-object v4, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 91
    .line 92
    invoke-static {v4}, Lcom/auraudio/music/sortlistview/a;->j(Lcom/auraudio/music/sortlistview/a;)LF6/a;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-static {v3, v4}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 100
    .line 101
    invoke-static {v3}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    if-ge v1, v3, :cond_1

    .line 110
    .line 111
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->d:Lcom/auraudio/music/sortlistview/a;

    .line 112
    .line 113
    invoke-static {v3}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, LF6/e;

    .line 122
    .line 123
    invoke-virtual {v3}, LF6/e;->c()Ljava/io/File;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    add-int/lit8 v1, v1, 0x1

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 139
    .line 140
    .line 141
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 142
    .line 143
    .line 144
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/a$f;->c:Lcom/auraudio/music/sortlistview/a$h;

    .line 145
    .line 146
    invoke-interface {v3, v1, v0, v2}, Lcom/auraudio/music/sortlistview/a$h;->sortFileList(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 147
    .line 148
    .line 149
    return-void
.end method
