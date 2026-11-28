.class final Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->invoke(Lce/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/Throwable;",
        "Lce/b;",
        "Lei/e;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Ljava/lang/Throwable;

    check-cast p2, Lce/b;

    check-cast p3, Lei/e;

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;->invoke(Ljava/lang/Throwable;Lce/b;Lei/e;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;Lce/b;Lei/e;)V
    .locals 0

    .line 1
    const-string p0, "<unused var>"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
