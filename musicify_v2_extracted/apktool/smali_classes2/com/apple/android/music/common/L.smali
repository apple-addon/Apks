.class public final synthetic Lcom/apple/android/music/common/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/N;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/util/ArrayList;

.field public final synthetic e:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/N;Ljava/util/List;ZLjava/util/ArrayList;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/L;->a:Lcom/apple/android/music/common/N;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/L;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/common/L;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/L;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/common/L;->e:Ljava/util/concurrent/CountDownLatch;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v4, p0, Lcom/apple/android/music/common/L;->e:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    move-object v5, p1

    .line 4
    check-cast v5, Ljava/util/Map;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/L;->b:Ljava/util/List;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/apple/android/music/common/L;->d:Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/L;->a:Lcom/apple/android/music/common/N;

    .line 11
    .line 12
    iget-boolean v2, p0, Lcom/apple/android/music/common/L;->c:Z

    .line 13
    .line 14
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/common/N;->n(Lcom/apple/android/music/common/N;Ljava/util/List;ZLjava/util/ArrayList;Ljava/util/concurrent/CountDownLatch;Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
