.class public final Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/model/VocalAttenuationState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;",
        "",
        "<init>",
        "()V",
        "ENABLED",
        "",
        "DISABLED_BY_USER",
        "DISABLED_UNSUPPORTED_DEVICE",
        "DISABLED_UNSUPPORTED_ITEM",
        "DISABLED_UNSUPPORTED_PLAYBACK_FORMAT",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic $$INSTANCE:Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;

.field public static final DISABLED_BY_USER:I = 0x1

.field public static final DISABLED_UNSUPPORTED_DEVICE:I = 0x2

.field public static final DISABLED_UNSUPPORTED_ITEM:I = 0x3

.field public static final DISABLED_UNSUPPORTED_PLAYBACK_FORMAT:I = 0x4

.field public static final ENABLED:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;->$$INSTANCE:Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
