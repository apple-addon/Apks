.class final enum Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/bytedeco/javacpp/tools/Generator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "BooleanEnum"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

.field public static final enum BOOLEAN:Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;


# instance fields
.field value:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 2
    .line 3
    const-string v1, "BOOLEAN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;->BOOLEAN:Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 10
    .line 11
    filled-new-array {v0}, [Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;->$VALUES:[Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 16
    .line 17
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;
    .locals 1

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;->$VALUES:[Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lorg/bytedeco/javacpp/tools/Generator$BooleanEnum;

    .line 8
    .line 9
    return-object v0
.end method
