.class public final synthetic Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Loi/l;

.field public final synthetic e:Loi/q;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->e:Loi/q;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->f:I

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->g:I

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
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->c:Loi/p;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->e:Loi/q;

    .line 13
    .line 14
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->f:I

    .line 15
    .line 16
    iget v6, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->g:I

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->a:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->b:LO0/i;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/a;->d:Loi/l;

    .line 23
    .line 24
    invoke-static/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->b(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
