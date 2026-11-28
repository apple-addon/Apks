.class public Lcom/auraudio/music/plugin/atrender/NewSaRender$b;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/plugin/atrender/NewSaRender;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/util/concurrent/ConcurrentLinkedQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentLinkedQueue<",
            "Lcom/auraudio/music/plugin/atrender/NewSaRender$d;",
            ">;"
        }
    .end annotation
.end field

.field public b:Z

.field public c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

.field public d:Ljava/nio/ByteBuffer;

.field public e:I

.field public f:I

.field public g:Lcom/auraudio/music/tools/CircularByteBuffer;

.field public h:Z

.field public final synthetic i:Lcom/auraudio/music/plugin/atrender/NewSaRender;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    const-string p1, "AudioThread"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->b:Z

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->h:Z

    .line 20
    .line 21
    sget-object p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 4
    .line 5
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->f:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 21
    .line 22
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 23
    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-boolean v1, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 37
    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "audioClearBuffer done."

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public b()Z
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 4
    .line 5
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->e:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "audioCreate, id="

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v3, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->a:I

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 47
    .line 48
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 49
    .line 50
    if-ne v1, v2, :cond_0

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 53
    .line 54
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 58
    .line 59
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    iget-boolean v1, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 63
    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "audioCreate done."

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget v0, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->d:I

    .line 80
    .line 81
    if-nez v0, :cond_2

    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const/4 v0, 0x0

    .line 86
    :goto_1
    return v0
.end method

.method public c()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 4
    .line 5
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->d:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->b:Z

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 24
    .line 25
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 26
    .line 27
    if-ne v1, v2, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 30
    .line 31
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 35
    .line 36
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-boolean v1, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 40
    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method public d()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 4
    .line 5
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 21
    .line 22
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 23
    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-boolean v1, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 37
    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "audioPause done."

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public e([BII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->j([BII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 4
    .line 5
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 21
    .line 22
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 23
    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-boolean v1, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 37
    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "audioStart done."

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public g()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 4
    .line 5
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "audioStop, id="

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v3, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->a:I

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 47
    .line 48
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 49
    .line 50
    if-ne v1, v2, :cond_0

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 53
    .line 54
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 58
    .line 59
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    iget-boolean v1, v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 63
    .line 64
    if-nez v1, :cond_1

    .line 65
    .line 66
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "audioStop done."

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->q(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->h:Z

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->h:Z

    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public i()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public final j([BII)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->p(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->a()Landroid/media/AudioTrack;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getState()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->getAvailable()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-lez v1, :cond_3

    .line 28
    .line 29
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/auraudio/music/tools/CircularByteBuffer;->getOutputStream()Ljava/io/OutputStream;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget v3, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->f:I

    .line 36
    .line 37
    sub-int/2addr v3, v1

    .line 38
    invoke-virtual {v2, p1, p2, v3}, Ljava/io/OutputStream;->write([BII)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v2

    .line 43
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    iget v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->f:I

    .line 47
    .line 48
    sub-int v3, v2, v1

    .line 49
    .line 50
    add-int/2addr p2, v3

    .line 51
    sub-int/2addr v2, v1

    .line 52
    sub-int/2addr p3, v2

    .line 53
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/auraudio/music/tools/CircularByteBuffer;->getAvailable()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    iget v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->f:I

    .line 60
    .line 61
    div-int/2addr v1, v2

    .line 62
    mul-int v1, v1, v2

    .line 63
    .line 64
    new-array v2, v1, [B

    .line 65
    .line 66
    :try_start_1
    iget-object v3, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/auraudio/music/tools/CircularByteBuffer;->getInputStream()Ljava/io/InputStream;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3, v2}, Ljava/io/InputStream;->read([B)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eq v3, v1, :cond_2

    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    new-instance v5, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v6, "readSize="

    .line 88
    .line 89
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v3, ", NOT equal to buffer.length="

    .line 96
    .line 97
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v4, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :catch_1
    move-exception p1

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    :goto_1
    const/4 v3, 0x0

    .line 114
    invoke-virtual {v0, v2, v3, v1}, Landroid/media/AudioTrack;->write([BII)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eq v2, v1, :cond_3

    .line 119
    .line 120
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    new-instance v4, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    const-string v5, "written="

    .line 130
    .line 131
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v2, " not equal to buffer.lenght="

    .line 138
    .line 139
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 150
    .line 151
    .line 152
    goto :goto_3

    .line 153
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_3
    :goto_3
    const/4 v1, 0x3

    .line 158
    :goto_4
    if-eqz p3, :cond_4

    .line 159
    .line 160
    if-lez v1, :cond_4

    .line 161
    .line 162
    invoke-virtual {v0, p1, p2, p3}, Landroid/media/AudioTrack;->write([BII)I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    add-int/2addr p2, v2

    .line 167
    sub-int/2addr p3, v2

    .line 168
    add-int/lit8 v1, v1, -0x1

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_4
    if-nez v1, :cond_5

    .line 172
    .line 173
    if-lez p3, :cond_5

    .line 174
    .line 175
    :try_start_2
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 176
    .line 177
    invoke-virtual {v0}, Lcom/auraudio/music/tools/CircularByteBuffer;->getOutputStream()Ljava/io/OutputStream;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 182
    .line 183
    .line 184
    goto :goto_5

    .line 185
    :catch_2
    move-exception p1

    .line 186
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :cond_5
    :goto_5
    return-void
.end method

.method public k(Lcom/auraudio/music/plugin/atrender/NewSaRender$d;)V
    .locals 14

    .line 1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "processMessage op : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v2, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ", id="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->a:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->p(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->a()Landroid/media/AudioTrack;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 48
    .line 49
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$e;->e:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 50
    .line 51
    if-eq v1, v2, :cond_0

    .line 52
    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v2, "op : "

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object p1, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 70
    .line 71
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p1, ", track is null!!!"

    .line 75
    .line 76
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_0
    const/4 v2, 0x0

    .line 88
    iput v2, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->d:I

    .line 89
    .line 90
    sget-object v3, Lcom/auraudio/music/plugin/atrender/NewSaRender$a;->a:[I

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    aget v1, v3, v1

    .line 97
    .line 98
    const/4 v3, 0x1

    .line 99
    packed-switch v1, :pswitch_data_0

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v2, "processMessage unkonw op : "

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    iget-object v2, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    goto/16 :goto_0

    .line 129
    .line 130
    :pswitch_0
    const v0, 0xac44

    .line 131
    .line 132
    .line 133
    const/16 v1, 0xc

    .line 134
    .line 135
    const/4 v11, 0x2

    .line 136
    invoke-static {v0, v1, v11}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    const/16 v5, 0x8

    .line 141
    .line 142
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    new-instance v13, Landroid/media/AudioTrack;

    .line 147
    .line 148
    const/4 v8, 0x2

    .line 149
    const/4 v10, 0x1

    .line 150
    const/4 v5, 0x3

    .line 151
    const/16 v7, 0xc

    .line 152
    .line 153
    move-object v4, v13

    .line 154
    move v6, v0

    .line 155
    move v9, v12

    .line 156
    invoke-direct/range {v4 .. v10}, Landroid/media/AudioTrack;-><init>(IIIIII)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v13}, Landroid/media/AudioTrack;->getState()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    if-eq v4, v3, :cond_1

    .line 164
    .line 165
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    new-instance v1, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 172
    .line 173
    .line 174
    const-string v2, "create AudioTrack Failed. state : "

    .line 175
    .line 176
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v13}, Landroid/media/AudioTrack;->getState()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    iput v3, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->d:I

    .line 194
    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :cond_1
    div-int/2addr v12, v11

    .line 198
    iput v12, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->e:I

    .line 199
    .line 200
    invoke-static {v12}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    iput-object v4, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->d:Ljava/nio/ByteBuffer;

    .line 205
    .line 206
    invoke-virtual {v13}, Landroid/media/AudioTrack;->play()V

    .line 207
    .line 208
    .line 209
    iget-object v4, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 210
    .line 211
    sget-object v5, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 212
    .line 213
    invoke-static {v4, v5}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 214
    .line 215
    .line 216
    const/4 v4, 0x4

    .line 217
    iput v4, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->f:I

    .line 218
    .line 219
    new-instance v4, Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 220
    .line 221
    invoke-direct {v4, v1, v2}, Lcom/auraudio/music/tools/CircularByteBuffer;-><init>(IZ)V

    .line 222
    .line 223
    .line 224
    iput-object v4, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g:Lcom/auraudio/music/tools/CircularByteBuffer;

    .line 225
    .line 226
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 227
    .line 228
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->p(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-virtual {v1, v13}, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->c(Landroid/media/AudioTrack;)V

    .line 233
    .line 234
    .line 235
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 236
    .line 237
    invoke-static {v1, v0, v11, v11}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->k(Lcom/auraudio/music/plugin/atrender/NewSaRender;III)I

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_2

    .line 242
    .line 243
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    const-string v1, "native_audioCreate failed."

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 253
    .line 254
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->p(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->b()V

    .line 259
    .line 260
    .line 261
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 262
    .line 263
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 264
    .line 265
    invoke-static {v0, v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :pswitch_1
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 270
    .line 271
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->u(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 272
    .line 273
    .line 274
    goto :goto_0

    .line 275
    :pswitch_2
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 276
    .line 277
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->p(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->b()V

    .line 282
    .line 283
    .line 284
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 285
    .line 286
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->t(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 287
    .line 288
    .line 289
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 290
    .line 291
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 292
    .line 293
    invoke-static {v0, v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 294
    .line 295
    .line 296
    goto :goto_0

    .line 297
    :pswitch_3
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 298
    .line 299
    invoke-static {v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->s(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0}, Landroid/media/AudioTrack;->flush()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0}, Landroid/media/AudioTrack;->stop()V

    .line 306
    .line 307
    .line 308
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 309
    .line 310
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 311
    .line 312
    invoke-static {v0, v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 313
    .line 314
    .line 315
    goto :goto_0

    .line 316
    :pswitch_4
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 317
    .line 318
    .line 319
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 320
    .line 321
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 322
    .line 323
    invoke-static {v0, v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 324
    .line 325
    .line 326
    goto :goto_0

    .line 327
    :pswitch_5
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 328
    .line 329
    .line 330
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 331
    .line 332
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 333
    .line 334
    invoke-static {v0, v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 335
    .line 336
    .line 337
    :cond_2
    :goto_0
    iput-boolean v3, p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->c:Z

    .line 338
    .line 339
    return-void

    .line 340
    nop

    .line 341
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public l(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "poll thread start."

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/16 v0, -0x10

    .line 11
    .line 12
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 13
    .line 14
    .line 15
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->b:Z

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "poll thread exsit."

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->k(Lcom/auraudio/music/plugin/atrender/NewSaRender$d;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->h()V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->h:Z

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->d:Ljava/nio/ByteBuffer;

    .line 60
    .line 61
    iget v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->e:I

    .line 62
    .line 63
    invoke-static {v0, v1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->j(Ljava/nio/ByteBuffer;I)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-lez v0, :cond_3

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->d:Ljava/nio/ByteBuffer;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->d:Ljava/nio/ByteBuffer;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {p0, v1, v2, v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->e([BII)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->peek()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 99
    .line 100
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const-string v1, "AudioThread going to sleep..."

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 114
    .line 115
    iput-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 118
    .line 119
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->o(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 123
    .line 124
    invoke-static {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const-string v1, "AudioThread await."

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$g;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 137
    .line 138
    iput-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$g;

    .line 139
    .line 140
    goto :goto_0
.end method
