.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NoAnimation"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\u0008\u00030\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;",
        "<init>",
        "()V",
        "LH/q;",
        "LH/b0;",
        "transitionSpec",
        "(LH/q;)LH/b0;",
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;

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


# virtual methods
.method public transitionSpec(LH/q;)LH/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/q<",
            "*>;)",
            "LH/b0;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LH/M0;->a:LH/N0;

    .line 7
    .line 8
    sget-object v0, LH/O0;->a:LH/P0;

    .line 9
    .line 10
    sget v1, LH/c;->b:I

    .line 11
    .line 12
    new-instance v1, LH/b0;

    .line 13
    .line 14
    invoke-direct {v1, p0, v0}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    invoke-interface {p1, v1, p0}, LH/q;->f(LH/b0;LH/b1;)LH/b0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
