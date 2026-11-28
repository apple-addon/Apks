.class public final Lcom/apple/android/music/player/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lq8/k9;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lq8/k9;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/X0;->a:Lq8/k9;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/X0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/X0;->a:Lq8/k9;

    .line 2
    .line 3
    iget-object v1, v0, Lq8/k9;->c0:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/player/X0;->b:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eq v1, p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/player/V0;->D:I

    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0}, Lq8/k9;->p0(Ljava/lang/Boolean;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
