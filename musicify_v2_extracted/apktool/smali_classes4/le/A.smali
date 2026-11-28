.class public final Lle/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lje/b;

.field public final synthetic b:Lle/B;


# direct methods
.method public constructor <init>(Lle/B;Lje/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lle/A;->a:Lje/b;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lle/A;->b:Lle/B;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lle/A;->b:Lle/B;

    .line 2
    .line 3
    iget-object v1, v0, Lle/B;->f:Lle/e;

    .line 4
    .line 5
    iget-object v1, v1, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    iget-object v2, v0, Lle/B;->b:Lle/a;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lle/y;

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p0, p0, Lle/A;->a:Lje/b;

    .line 19
    .line 20
    invoke-virtual {p0}, Lje/b;->a0()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    iput-boolean p0, v0, Lle/B;->e:Z

    .line 29
    .line 30
    iget-object p0, v0, Lle/B;->a:Lke/a$f;

    .line 31
    .line 32
    invoke-interface {p0}, Lke/a$f;->g()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-interface {p0}, Lke/a$f;->i()Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {p0, v3, v0}, Lke/a$f;->h(Lne/i;Ljava/util/Set;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catch_0
    const-string v0, "Failed to get service from broker."

    .line 47
    .line 48
    invoke-interface {p0, v0}, Lke/a$f;->a(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Lje/b;

    .line 52
    .line 53
    const/16 v0, 0xa

    .line 54
    .line 55
    invoke-direct {p0, v0, v3, v3}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p0, v3}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    iget-boolean v1, v0, Lle/B;->e:Z

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object v1, v0, Lle/B;->c:Lne/i;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    iget-object v0, v0, Lle/B;->d:Ljava/util/Set;

    .line 71
    .line 72
    invoke-interface {p0, v1, v0}, Lke/a$f;->h(Lne/i;Ljava/util/Set;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    return-void

    .line 76
    :cond_3
    invoke-virtual {v1, p0, v3}, Lle/y;->m(Lje/b;Ljava/lang/RuntimeException;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
