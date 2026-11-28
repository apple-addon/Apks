.class public final Lcom/apple/android/music/player/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/player/P0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/player/P0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/P0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/P0;->a:Lcom/apple/android/music/player/P0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    sget-object p0, Lcom/apple/android/music/player/L0;->b:LAh/a;

    .line 4
    .line 5
    invoke-virtual {p0}, LAh/a;->d()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
