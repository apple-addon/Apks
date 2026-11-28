.class public final Lcom/apple/android/music/common/MainContentActivity$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/B;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainContentActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/MainContentActivity$a;->a:Lcom/apple/android/music/common/MainContentActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final activateMediaPlayerPool()V
    .locals 0
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_CREATE:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    sget-object p0, LY7/e;->a:LY7/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    sput-boolean p0, LY7/e;->c:Z

    .line 8
    .line 9
    return-void
.end method

.method public final removeSelf()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/common/MainContentActivity;->v1:[Ljava/lang/Integer;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/MainContentActivity$a;->a:Lcom/apple/android/music/common/MainContentActivity;

    .line 4
    .line 5
    iget-object v0, v0, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroidx/lifecycle/D;->d(Landroidx/lifecycle/B;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, LY7/e;->a:LY7/e;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    sput-boolean p0, LY7/e;->c:Z

    .line 17
    .line 18
    :goto_0
    sget-object p0, LY7/e;->b:Lw2/c;

    .line 19
    .line 20
    invoke-virtual {p0}, Lw2/c;->a()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->release()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method
