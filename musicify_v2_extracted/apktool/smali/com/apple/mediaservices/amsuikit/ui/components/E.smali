.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Loi/a;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(JLoi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->b:Loi/a;

    .line 7
    .line 8
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->c:I

    .line 9
    .line 10
    iput p5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->d:I

    .line 11
    .line 12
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
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->b:Loi/a;

    .line 11
    .line 12
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->c:I

    .line 13
    .line 14
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->d:I

    .line 15
    .line 16
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;->a:J

    .line 17
    .line 18
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->a(JLoi/a;IILz0/n;I)Lkotlin/Unit;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
