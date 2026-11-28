.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;


# direct methods
.method public synthetic constructor <init>(Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/j;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/j;->b:Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/j;->a:Loi/l;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/j;->b:Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$9;->a(Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
