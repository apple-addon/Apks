.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz1/X;

.field public final synthetic c:F

.field public final synthetic d:I

.field public final synthetic e:LO0/i;

.field public final synthetic f:LK1/h;

.field public final synthetic g:J

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->b:Lz1/X;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->c:F

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->e:LO0/i;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->f:LK1/h;

    .line 15
    .line 16
    iput-wide p7, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->g:J

    .line 17
    .line 18
    iput p9, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->h:I

    .line 19
    .line 20
    iput p10, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v11

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->b:Lz1/X;

    .line 13
    .line 14
    iget v8, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->h:I

    .line 15
    .line 16
    iget v9, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->j:I

    .line 17
    .line 18
    iget v2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->c:F

    .line 19
    .line 20
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->d:I

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->e:LO0/i;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->f:LK1/h;

    .line 25
    .line 26
    iget-wide v6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/o;->g:J

    .line 27
    .line 28
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->b(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JIILz0/n;I)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
