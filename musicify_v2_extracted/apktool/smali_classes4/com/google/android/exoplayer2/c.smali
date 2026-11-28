.class public final synthetic Lcom/google/android/exoplayer2/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/BasePlayer$ListenerInvocation;


# instance fields
.field public final synthetic a:Z


# direct methods
.method public synthetic constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/google/android/exoplayer2/c;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeListener(Lcom/google/android/exoplayer2/Player$EventListener;)V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/c;->a:Z

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/ExoPlayerImpl;->a(ZLcom/google/android/exoplayer2/Player$EventListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
