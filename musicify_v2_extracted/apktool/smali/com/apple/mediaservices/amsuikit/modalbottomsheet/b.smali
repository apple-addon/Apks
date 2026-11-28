.class public final synthetic Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LI/C0;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Loi/q;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LI/C0;LO0/i;Loi/p;Loi/q;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->a:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->d:Loi/q;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->e:I

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->a:LI/C0;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->c:Loi/p;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->d:Loi/q;

    .line 15
    .line 16
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->e:I

    .line 17
    .line 18
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->f:I

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/b;->b:LO0/i;

    .line 21
    .line 22
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->a(LI/C0;LO0/i;Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
