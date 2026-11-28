.class public final Lca/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static b:Lca/a;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lca/a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lca/a;->a:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 11
    .line 12
    return-void
.end method
