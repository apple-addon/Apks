.class public final synthetic LOj/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNj/a0;


# instance fields
.field public final synthetic a:LOj/d;

.field public final synthetic b:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(LOj/d;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOj/c;->a:LOj/d;

    .line 5
    .line 6
    iput-object p2, p0, LOj/c;->b:Ljava/lang/Runnable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LOj/c;->a:LOj/d;

    .line 2
    .line 3
    iget-object v0, v0, LOj/d;->b:Landroid/os/Handler;

    .line 4
    .line 5
    iget-object p0, p0, LOj/c;->b:Ljava/lang/Runnable;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
