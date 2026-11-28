.class public final Lcom/google/android/gms/internal/cast/p0;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/r0;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/r0;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/p0;->a:Lcom/google/android/gms/internal/cast/r0;

    .line 5
    .line 6
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/p0;->a:Lcom/google/android/gms/internal/cast/r0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/r0;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
