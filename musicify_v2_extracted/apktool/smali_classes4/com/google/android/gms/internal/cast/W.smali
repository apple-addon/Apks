.class public final synthetic Lcom/google/android/gms/internal/cast/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT1/c$c;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/X;

.field public final synthetic b:LN4/m$g;

.field public final synthetic c:LN4/m$g;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/X;LN4/m$g;LN4/m$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/W;->a:Lcom/google/android/gms/internal/cast/X;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/W;->b:LN4/m$g;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/W;->c:LN4/m$g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final synthetic g(LT1/c$a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/W;->a:Lcom/google/android/gms/internal/cast/X;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/google/android/gms/internal/cast/V;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/W;->b:LN4/m$g;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/W;->c:LN4/m$g;

    .line 11
    .line 12
    invoke-direct {v1, v0, v2, p0, p1}, Lcom/google/android/gms/internal/cast/V;-><init>(Lcom/google/android/gms/internal/cast/X;LN4/m$g;LN4/m$g;LT1/c$a;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, v0, Lcom/google/android/gms/internal/cast/X;->b:Lcom/google/android/gms/internal/cast/s0;

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
