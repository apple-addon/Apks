.class public final synthetic Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Loi/r;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->d:LO0/i;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->e:Loi/r;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->f:I

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v8

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->b:Loi/a;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->c:Loi/a;

    .line 15
    .line 16
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->e:Loi/r;

    .line 17
    .line 18
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->f:I

    .line 19
    .line 20
    iget v6, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->g:I

    .line 21
    .line 22
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;->d:LO0/i;

    .line 23
    .line 24
    invoke-static/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->d(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
