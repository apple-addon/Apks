.class public Lcom/auraudio/music/sortlistview/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/sortlistview/a;->b0(Ljava/util/List;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/sortlistview/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a$a;->a:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/sortlistview/a$a;->b:Landroid/content/Context;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$a;->a:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$a;->b:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/sortlistview/a;->o(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lcom/auraudio/music/sortlistview/a;->n(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 30
    .line 31
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->p(Lcom/auraudio/music/sortlistview/a;)LF6/d;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v0, v1}, Lcom/auraudio/music/sortlistview/a;->r(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 48
    .line 49
    iget-object v1, v0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 50
    .line 51
    sget-object v2, Lcom/auraudio/music/sortlistview/a;->z:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 61
    .line 62
    new-instance v1, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v1}, Lcom/auraudio/music/sortlistview/a;->t(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->q(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-ge v0, v1, :cond_1

    .line 82
    .line 83
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 84
    .line 85
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->s(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 90
    .line 91
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->q(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, LF6/e;

    .line 100
    .line 101
    invoke-virtual {v2}, LF6/e;->b()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    add-int/lit8 v0, v0, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$a;->c:Lcom/auraudio/music/sortlistview/a;

    .line 112
    .line 113
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->u(Lcom/auraudio/music/sortlistview/a;)Landroid/os/Handler;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const/4 v1, 0x4

    .line 118
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 119
    .line 120
    .line 121
    return-void
.end method
