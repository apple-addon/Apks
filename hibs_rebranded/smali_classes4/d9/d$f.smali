.class public Ld9/d$f;
.super Lc9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld9/d;->G1(ILokio/BufferedSource;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lokio/Buffer;

.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ld9/d;


# direct methods
.method public varargs constructor <init>(Ld9/d;Ljava/lang/String;[Ljava/lang/Object;ILokio/Buffer;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$f;->f:Ld9/d;

    .line 2
    .line 3
    iput p4, p0, Ld9/d$f;->b:I

    .line 4
    .line 5
    iput-object p5, p0, Ld9/d$f;->c:Lokio/Buffer;

    .line 6
    .line 7
    iput p6, p0, Ld9/d$f;->d:I

    .line 8
    .line 9
    iput-boolean p7, p0, Ld9/d$f;->e:Z

    .line 10
    .line 11
    invoke-direct {p0, p2, p3}, Lc9/f;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Ld9/d$f;->f:Ld9/d;

    .line 2
    .line 3
    invoke-static {v0}, Ld9/d;->p0(Ld9/d;)Ld9/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Ld9/d$f;->b:I

    .line 8
    .line 9
    iget-object v2, p0, Ld9/d$f;->c:Lokio/Buffer;

    .line 10
    .line 11
    iget v3, p0, Ld9/d$f;->d:I

    .line 12
    .line 13
    iget-boolean v4, p0, Ld9/d$f;->e:Z

    .line 14
    .line 15
    invoke-interface {v0, v1, v2, v3, v4}, Ld9/m;->onData(ILokio/BufferedSource;IZ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Ld9/d$f;->f:Ld9/d;

    .line 22
    .line 23
    iget-object v1, v1, Ld9/d;->u:Ld9/c;

    .line 24
    .line 25
    iget v2, p0, Ld9/d$f;->b:I

    .line 26
    .line 27
    sget-object v3, Ld9/a;->o:Ld9/a;

    .line 28
    .line 29
    invoke-interface {v1, v2, v3}, Ld9/c;->v(ILd9/a;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    if-nez v0, :cond_1

    .line 33
    .line 34
    iget-boolean v0, p0, Ld9/d$f;->e:Z

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Ld9/d$f;->f:Ld9/d;

    .line 39
    .line 40
    monitor-enter v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    :try_start_1
    iget-object v1, p0, Ld9/d$f;->f:Ld9/d;

    .line 42
    .line 43
    invoke-static {v1}, Ld9/d;->t0(Ld9/d;)Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget v2, p0, Ld9/d$f;->b:I

    .line 48
    .line 49
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    monitor-exit v0

    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception v1

    .line 59
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    :try_start_2
    throw v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 61
    :catch_0
    :cond_2
    :goto_0
    return-void
.end method
