.class public final LA3/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA3/c$a;,
        LA3/c$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LA3/c$a;

.field public final c:LC3/t;

.field public d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;LA3/c$b;LC3/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LA3/c;->a:Landroid/content/Context;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p5, p2, p1}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, LA3/c;->c:LC3/t;

    .line 16
    .line 17
    new-instance p2, LA3/c$a;

    .line 18
    .line 19
    invoke-virtual {p5, p3, p1}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p2, p0, p1, p4}, LA3/c$a;-><init>(LA3/c;LC3/t;LA3/c$b;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, LA3/c;->b:LA3/c$a;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnprotectedReceiver"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LA3/c;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, LA3/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, LA3/a;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LA3/c;->c:LC3/t;

    .line 13
    .line 14
    invoke-interface {v1, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, LA3/c;->d:Z

    .line 19
    .line 20
    return-void
.end method
