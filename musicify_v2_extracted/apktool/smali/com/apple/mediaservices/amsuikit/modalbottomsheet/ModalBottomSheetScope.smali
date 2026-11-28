.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<PageState:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0004\u0008\u0001\u0010\u00022\u00020\u0003B1\u0008\u0000\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;",
        "PageState",
        "R",
        "",
        "state",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "modal",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V",
        "getModal$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
        }
    .end annotation
.end field

.field private final state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "modal"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getModal$AMSUIKit_release()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;->modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 2
    .line 3
    return-object p0
.end method
