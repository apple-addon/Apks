.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:F

.field public final synthetic d:Loi/p;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JFLoi/p;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->b:J

    .line 7
    .line 8
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->c:F

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->d:Loi/p;

    .line 11
    .line 12
    iput p6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->e:I

    .line 13
    .line 14
    iput p7, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->f:I

    .line 15
    .line 16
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
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->d:Loi/p;

    .line 11
    .line 12
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->e:I

    .line 13
    .line 14
    iget v6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->f:I

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->a:LO0/i;

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->b:J

    .line 19
    .line 20
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/D;->c:F

    .line 21
    .line 22
    invoke-static/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->d(LO0/i;JFLoi/p;IILz0/n;I)Lkotlin/Unit;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
