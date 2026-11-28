.class public interface abstract annotation Lcom/apple/android/music/playback/model/VocalAttenuationState;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0008\u0002\u0008\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000\u00a8\u0006\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/VocalAttenuationState;",
        "",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;

.field public static final DISABLED_BY_USER:I = 0x1

.field public static final DISABLED_UNSUPPORTED_DEVICE:I = 0x2

.field public static final DISABLED_UNSUPPORTED_ITEM:I = 0x3

.field public static final DISABLED_UNSUPPORTED_PLAYBACK_FORMAT:I = 0x4

.field public static final ENABLED:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;->$$INSTANCE:Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/playback/model/VocalAttenuationState;->Companion:Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;

    .line 4
    .line 5
    return-void
.end method
