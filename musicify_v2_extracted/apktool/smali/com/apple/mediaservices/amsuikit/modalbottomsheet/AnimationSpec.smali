.class public interface abstract Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;,
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;,
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;,
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008p\u0018\u0000 \u00062\u00020\u0001:\u0004\u0007\u0008\t\u0006J\u0017\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\u0008\u00030\u0002H&\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u0082\u0001\u0003\n\u000b\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;",
        "",
        "LH/q;",
        "LH/b0;",
        "transitionSpec",
        "(LH/q;)LH/b0;",
        "Companion",
        "NoAnimation",
        "Forward",
        "Back",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;",
        "AMSUIKit_release"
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
.field public static final Companion:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;->Companion:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract transitionSpec(LH/q;)LH/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/q<",
            "*>;)",
            "LH/b0;"
        }
    .end annotation
.end method
