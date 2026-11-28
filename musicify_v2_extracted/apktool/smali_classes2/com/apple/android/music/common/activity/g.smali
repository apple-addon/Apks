.class public final synthetic Lcom/apple/android/music/common/activity/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic b:LOf/f;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;LOf/f;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/g;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/activity/g;->b:LOf/f;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/common/activity/g;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(LVe/k;)V
    .locals 7

    .line 1
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/common/activity/g;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LVe/k;->o()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, LVe/k;->k()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    move-object v4, p1

    .line 19
    check-cast v4, LOf/b;

    .line 20
    .line 21
    iget-object p1, v2, Lcom/apple/android/music/common/activity/BaseActivity;->v0:Landroid/os/Handler;

    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/common/activity/BaseActivity$d;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/apple/android/music/common/activity/g;->b:LOf/f;

    .line 26
    .line 27
    iget-wide v5, p0, Lcom/apple/android/music/common/activity/g;->c:J

    .line 28
    .line 29
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/activity/BaseActivity$d;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;LOf/f;LOf/b;J)V

    .line 30
    .line 31
    .line 32
    const-wide/16 v2, 0x384

    .line 33
    .line 34
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    return-void
.end method
