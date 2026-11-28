.class final Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;->INSTANCE:Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;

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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Loi/p;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1;->invoke(Loi/p;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Loi/p;Lz0/n;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string p0, "content"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p0, p3, 0x6

    if-nez p0, :cond_1

    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x4

    goto :goto_0

    :cond_0
    const/4 p0, 0x2

    :goto_0
    or-int/2addr p3, p0

    :cond_1
    and-int/lit8 p0, p3, 0x13

    const/16 p3, 0x12

    if-ne p0, p3, :cond_3

    .line 2
    invoke-interface {p2}, Lz0/n;->j()Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_1

    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    :cond_3
    :goto_1
    invoke-static {p2}, LB3/h;->m(Lz0/n;)Z

    move-result v1

    new-instance p0, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1$1;

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsfacade/ComposableSingletons$AmsApiBuilderKt$lambda-1$1$1;-><init>(Loi/p;)V

    const p1, 0x4c26bd3e    # 4.370969E7f

    const/4 p3, 0x1

    invoke-static {p1, p3, p0, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v7

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v0, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/high16 v9, 0xc00000

    const/16 v10, 0x7d

    move-object v8, p2

    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    return-void
.end method
