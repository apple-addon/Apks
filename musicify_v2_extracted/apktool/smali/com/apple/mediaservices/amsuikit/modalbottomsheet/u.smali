.class public final synthetic Lcom/apple/mediaservices/amsuikit/modalbottomsheet/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/u;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/u;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3;->b(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Z)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
