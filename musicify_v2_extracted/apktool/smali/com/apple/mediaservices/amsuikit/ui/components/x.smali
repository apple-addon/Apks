.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LO0/i;

.field public final synthetic c:Z

.field public final synthetic d:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Loi/p;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->d:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->f:Loi/p;

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->g:I

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v9

    .line 10
    iget v6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->g:I

    .line 11
    .line 12
    iget v7, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->h:I

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->a:Z

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->b:LO0/i;

    .line 17
    .line 18
    iget-boolean v2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->c:Z

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->d:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->e:Loi/a;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/x;->f:Loi/p;

    .line 25
    .line 26
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->g(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
