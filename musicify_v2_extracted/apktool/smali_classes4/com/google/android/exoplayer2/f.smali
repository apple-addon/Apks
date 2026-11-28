.class public final synthetic Lcom/google/android/exoplayer2/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/BasePlayer$ListenerInvocation;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/google/android/exoplayer2/f;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeListener(Lcom/google/android/exoplayer2/Player$EventListener;)V
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/exoplayer2/f;->a:I

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/ExoPlayerImpl;->f(ILcom/google/android/exoplayer2/Player$EventListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
