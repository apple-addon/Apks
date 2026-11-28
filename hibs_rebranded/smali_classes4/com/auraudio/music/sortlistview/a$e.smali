.class public Lcom/auraudio/music/sortlistview/a$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/sortlistview/a;->e0(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/auraudio/music/sortlistview/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a$e;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$e;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/sortlistview/a;->i(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/sortlistview/a;->n(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->j(Lcom/auraudio/music/sortlistview/a;)LF6/a;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 37
    .line 38
    new-instance v1, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v1}, Lcom/auraudio/music/sortlistview/a;->l(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 48
    .line 49
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-ge v0, v1, :cond_1

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 60
    .line 61
    invoke-static {v1}, Lcom/auraudio/music/sortlistview/a;->k(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 66
    .line 67
    invoke-static {v2}, Lcom/auraudio/music/sortlistview/a;->m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    check-cast v2, LF6/e;

    .line 76
    .line 77
    invoke-virtual {v2}, LF6/e;->c()Ljava/io/File;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    add-int/lit8 v0, v0, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a$e;->b:Lcom/auraudio/music/sortlistview/a;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/sortlistview/a;->u(Lcom/auraudio/music/sortlistview/a;)Landroid/os/Handler;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const/4 v1, 0x5

    .line 94
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 95
    .line 96
    .line 97
    return-void
.end method
