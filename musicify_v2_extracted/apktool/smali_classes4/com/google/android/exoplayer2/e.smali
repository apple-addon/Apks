.class public final synthetic Lcom/google/android/exoplayer2/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/BasePlayer$ListenerInvocation;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:Z

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(ZZIZIZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/google/android/exoplayer2/e;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/google/android/exoplayer2/e;->b:Z

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/exoplayer2/e;->c:I

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/google/android/exoplayer2/e;->d:Z

    .line 11
    .line 12
    iput p5, p0, Lcom/google/android/exoplayer2/e;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/google/android/exoplayer2/e;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/google/android/exoplayer2/e;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invokeListener(Lcom/google/android/exoplayer2/Player$EventListener;)V
    .locals 8

    .line 1
    iget-boolean v3, p0, Lcom/google/android/exoplayer2/e;->d:Z

    .line 2
    .line 3
    iget v4, p0, Lcom/google/android/exoplayer2/e;->e:I

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/google/android/exoplayer2/e;->a:Z

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/google/android/exoplayer2/e;->b:Z

    .line 8
    .line 9
    iget v2, p0, Lcom/google/android/exoplayer2/e;->c:I

    .line 10
    .line 11
    iget-boolean v5, p0, Lcom/google/android/exoplayer2/e;->f:Z

    .line 12
    .line 13
    iget-boolean v6, p0, Lcom/google/android/exoplayer2/e;->g:Z

    .line 14
    .line 15
    move-object v7, p1

    .line 16
    invoke-static/range {v0 .. v7}, Lcom/google/android/exoplayer2/ExoPlayerImpl;->e(ZZIZIZZLcom/google/android/exoplayer2/Player$EventListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
