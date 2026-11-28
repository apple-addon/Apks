.class public final synthetic Lׅ/eu1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;


# instance fields
.field public final synthetic В:Lׅ/jn0;


# direct methods
.method public synthetic constructor <init>(Lׅ/jn0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/eu1;->В:Lׅ/jn0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onWindowFocusChanged(Z)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/eu1;->В:Lׅ/jn0;

    .line 4
    .line 5
    iget-boolean v0, p1, Lׅ/jn0;->K:Z

    .line 6
    .line 7
    iget-object v1, p1, Lׅ/jn0;->Р:Lׅ/du1;

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v2, 0x12c

    .line 17
    .line 18
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
