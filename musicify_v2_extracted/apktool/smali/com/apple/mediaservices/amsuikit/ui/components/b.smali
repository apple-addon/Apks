.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->a:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->c:LO0/i;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->d:I

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v6

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->a:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->b:Loi/l;

    .line 13
    .line 14
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->d:I

    .line 15
    .line 16
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->e:I

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/b;->c:LO0/i;

    .line 19
    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->a(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
