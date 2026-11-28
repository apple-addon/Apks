.class public final Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006J\u0010\u0010\u0008\u001a\u00020\u0007H\u0082 \u00a2\u0006\u0004\u0008\u0008\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\t\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\rH\u0087 \u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0087 \u00a2\u0006\u0004\u0008\u000e\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0087 \u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0087 \u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001a\u0010\u0016\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0010\u001a\u00020\u0015H\u0087 \u00a2\u0006\u0004\u0008\u0016\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0015H\u0087 \u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0015H\u0087 \u00a2\u0006\u0004\u0008\u0019\u0010\u0018\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "",
        "size",
        "(J)V",
        "",
        "allocate",
        "allocateArray",
        "position",
        "at",
        "(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;",
        "",
        "AndroidHwIDFieldFilledFlag",
        "()Z",
        "value",
        "(Z)V",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "AndroidHwID",
        "()Lorg/bytedeco/javacpp/BytePointer;",
        "",
        "AndroidHwIDFieldEnum",
        "()I",
        "(I)V",
        "AndroidHwIDFieldLength",
        "Companion",
        "a",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "FairPlayAndroidHWInfo"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "FairPlayStructuresPublic.h"
    }
    link = {
        "storeapi"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo$a;

.field private static final kFairPlayAndroidAndroidID:I = 0x3

.field private static final kFairPlayAndroidHwProperties:I = 0x0

.field private static final kFairPlayAndroidMacAddress:I = 0x1

.field private static final kFairPlayAndroidReserved2:I = 0x4

.field private static final kFairPlayAndroidReserved3:I = 0x5

.field private static final kFairPlayAndroidSavedSerialNo:I = 0x2


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->Companion:Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->allocate()V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->allocateArray(J)V

    return-void
.end method

.method public static final synthetic access$getKFairPlayAndroidAndroidID$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->kFairPlayAndroidAndroidID:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFairPlayAndroidHwProperties$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->kFairPlayAndroidHwProperties:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFairPlayAndroidMacAddress$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->kFairPlayAndroidMacAddress:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFairPlayAndroidReserved2$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->kFairPlayAndroidReserved2:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFairPlayAndroidReserved3$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->kFairPlayAndroidReserved3:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getKFairPlayAndroidSavedSerialNo$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->kFairPlayAndroidSavedSerialNo:I

    .line 2
    .line 3
    return v0
.end method

.method private final native allocate()V
.end method

.method private final native allocateArray(J)V
.end method


# virtual methods
.method public final native AndroidHwID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "unsigned char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native AndroidHwIDFieldEnum()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "FairPlayAndroidHwInfoField"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native AndroidHwIDFieldEnum(I)V
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "FairPlayAndroidHwInfoField"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native AndroidHwIDFieldFilledFlag(Z)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native AndroidHwIDFieldFilledFlag()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native AndroidHwIDFieldLength()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public final native AndroidHwIDFieldLength(I)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "position(...)"

    .line 6
    .line 7
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 11
    .line 12
    return-object p0
.end method
