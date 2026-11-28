.class public final Lde/G;
.super Ljava/util/TimerTask;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lde/H;


# direct methods
.method public constructor <init>(Lde/H;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/G;->a:Lde/H;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lde/G;->a:Lde/H;

    .line 2
    .line 3
    iget-object v1, v0, Lde/H;->e:Lde/h;

    .line 4
    .line 5
    iget-object v2, v0, Lde/H;->a:Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lde/h;->C(Ljava/util/HashSet;)V

    .line 8
    .line 9
    .line 10
    iget-wide v2, v0, Lde/H;->b:J

    .line 11
    .line 12
    iget-object v0, v1, Lde/h;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 13
    .line 14
    invoke-virtual {v0, p0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
