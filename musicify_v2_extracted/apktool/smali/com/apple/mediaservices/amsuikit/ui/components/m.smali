.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/m;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/m;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/m;->a:Lz0/t0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/m;->b:Lz0/t0;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->c(Lz0/t0;Lz0/t0;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
