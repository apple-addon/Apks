.class final Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;->invoke$lambda$1$lambda$0()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final invoke$lambda$1$lambda$0()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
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

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt$lambda$2028162889$1;->invoke(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lz0/n;I)V
    .locals 10

    const-string p0, "style"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p0, p3, 0x6

    if-nez p0, :cond_2

    and-int/lit8 p0, p3, 0x8

    if-nez p0, :cond_0

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result p0

    goto :goto_0

    :cond_0
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p0

    :goto_0
    if-eqz p0, :cond_1

    const/4 p0, 0x4

    goto :goto_1

    :cond_1
    const/4 p0, 0x2

    :goto_1
    or-int/2addr p3, p0

    :cond_2
    and-int/lit8 p0, p3, 0x13

    const/16 v0, 0x12

    if-ne p0, v0, :cond_4

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_2

    .line 2
    :cond_3
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    :cond_4
    :goto_2
    const p0, 0x6e3c21fe

    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 3
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p0

    .line 4
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p0, v0, :cond_5

    .line 5
    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/components/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-interface {p2, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 7
    :cond_5
    move-object v6, p0

    check-cast v6, Loi/a;

    invoke-interface {p2}, Lz0/n;->J()V

    shl-int/lit8 p0, p3, 0xc

    const p3, 0xe000

    and-int/2addr p0, p3

    const p3, 0x180006

    or-int v8, p0, p3

    const/4 v3, 0x0

    const/4 v5, 0x0

    const-string v0, "Headline"

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v9, 0x2e

    move-object v4, p1

    move-object v7, p2

    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    return-void
.end method
