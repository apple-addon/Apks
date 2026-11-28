.class public final Lde/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lge/r;


# instance fields
.field public final synthetic a:Lde/D;


# direct methods
.method public constructor <init>(Lde/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lde/B;->a:Lde/D;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;JILG/b;JJ)V
    .locals 12

    .line 1
    iget-object p0, p0, Lde/B;->a:Lde/D;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_0
    new-instance v1, Lde/E;

    .line 5
    .line 6
    new-instance v2, Lcom/google/android/gms/common/api/Status;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    move/from16 v7, p4

    .line 9
    .line 10
    :try_start_1
    invoke-direct {v2, v7, v0, v0, v0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v1, v2}, Lde/E;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move/from16 v7, p4

    .line 21
    .line 22
    :catch_1
    sget-object v0, Lde/h;->x:Lge/b;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    new-array v1, v1, [Ljava/lang/Object;

    .line 26
    .line 27
    const-string v2, "Result already set when calling onRequestCompleted"

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object p0, p0, Lde/D;->p:Lde/h;

    .line 33
    .line 34
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v3, v0

    .line 51
    check-cast v3, Lde/h$a;

    .line 52
    .line 53
    move-object v4, p1

    .line 54
    move-wide v5, p2

    .line 55
    move-wide/from16 v8, p6

    .line 56
    .line 57
    move-wide/from16 v10, p8

    .line 58
    .line 59
    invoke-virtual/range {v3 .. v11}, Lde/h$a;->zza(Ljava/lang/String;JIJJ)V

    .line 60
    .line 61
    .line 62
    move/from16 v7, p4

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/String;JJJ)V
    .locals 10

    .line 1
    iget-object p0, p0, Lde/B;->a:Lde/D;

    .line 2
    .line 3
    :try_start_0
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0x837

    .line 7
    .line 8
    invoke-direct {v0, v2, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lde/C;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0}, Lde/C;-><init>(Lde/D;Lcom/google/android/gms/common/api/Status;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    sget-object v0, Lde/h;->x:Lge/b;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    new-array v1, v1, [Ljava/lang/Object;

    .line 24
    .line 25
    const-string v2, "Result already set when calling onRequestReplaced"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object p0, p0, Lde/D;->p:Lde/h;

    .line 31
    .line 32
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object v1, v0

    .line 49
    check-cast v1, Lde/h$a;

    .line 50
    .line 51
    const/16 v5, 0x837

    .line 52
    .line 53
    move-object v2, p1

    .line 54
    move-wide v3, p2

    .line 55
    move-wide v6, p4

    .line 56
    move-wide/from16 v8, p6

    .line 57
    .line 58
    invoke-virtual/range {v1 .. v9}, Lde/h$a;->zza(Ljava/lang/String;JIJJ)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_0
    return-void
.end method
