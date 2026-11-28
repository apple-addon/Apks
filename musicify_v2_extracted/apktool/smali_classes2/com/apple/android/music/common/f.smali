.class public final Lcom/apple/android/music/common/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/B;


# instance fields
.field public final a:Landroidx/lifecycle/u$b;

.field public final b:LAh/a;

.field public c:Z

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;Landroidx/lifecycle/u$b;LAh/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/common/f;->c:Z

    .line 6
    .line 7
    iput-object p2, p0, Lcom/apple/android/music/common/f;->a:Landroidx/lifecycle/u$b;

    .line 8
    .line 9
    iput-object p3, p0, Lcom/apple/android/music/common/f;->b:LAh/a;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/common/f;->d:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method

.method private onStartEvent()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/f;->c:Z

    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onLifecycleEvent()V
    .locals 3
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_ANY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/f;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/f;->d:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/apple/android/music/common/f;->a:Landroidx/lifecycle/u$b;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-gtz v1, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/common/f;->b:LAh/a;

    .line 24
    .line 25
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, LAh/a;->g()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LAh/a;->d()V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public removeSelf()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/f;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
