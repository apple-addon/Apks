.class final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $loading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

.field final synthetic $loadingInt:Lz0/r0;

.field final synthetic $withSubText$delegate:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Lz0/r0;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
            "Lz0/r0;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$loading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$loadingInt:Lz0/r0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$withSubText$delegate:Lz0/t0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lz0/r0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->invoke$lambda$1$lambda$0(Lz0/r0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lz0/r0;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-interface {p0}, Lz0/r0;->p()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-interface {p0, v0}, Lz0/r0;->f(I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->invoke(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lz0/n;I)V
    .locals 11

    const-string v0, "style"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr p3, v0

    :cond_2
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_4

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_2

    .line 2
    :cond_3
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_4
    :goto_2
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$withSubText$delegate:Lz0/t0;

    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->access$LargeButtonLoadingPreview$lambda$10(Lz0/t0;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 4
    const-string v0, "Caption1"

    :goto_3
    move-object v3, v0

    goto :goto_4

    :cond_5
    const/4 v0, 0x0

    goto :goto_3

    .line 5
    :goto_4
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$loading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    const v0, 0x4c5de2

    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$loadingInt:Lz0/r0;

    invoke-interface {p2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;->$loadingInt:Lz0/r0;

    .line 7
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_6

    .line 8
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v1, v0, :cond_7

    .line 9
    :cond_6
    new-instance v1, Lcom/apple/mediaservices/amsuikit/ui/components/C;

    invoke-direct {v1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/C;-><init>(Lz0/r0;)V

    .line 10
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 11
    :cond_7
    move-object v7, v1

    check-cast v7, Loi/a;

    invoke-interface {p2}, Lz0/n;->J()V

    shl-int/lit8 p0, p3, 0xc

    const p3, 0xe000

    and-int/2addr p0, p3

    or-int/lit8 v9, p0, 0x6

    const/4 v2, 0x0

    const/4 v4, 0x0

    .line 12
    const-string v1, "Headline"

    const/16 v10, 0xa

    move-object v5, p1

    move-object v8, p2

    invoke-static/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    return-void
.end method
