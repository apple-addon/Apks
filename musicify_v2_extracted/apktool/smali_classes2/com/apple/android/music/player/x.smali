.class public final synthetic Lcom/apple/android/music/player/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lq8/o9;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lq8/o9;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/x;->a:Lq8/o9;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/x;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/x;->a:Lq8/o9;

    .line 2
    .line 3
    iget-object v1, v0, Lq8/o9;->a0:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/player/x;->b:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {v0, p0}, Lq8/o9;->p0(Ljava/lang/Boolean;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
