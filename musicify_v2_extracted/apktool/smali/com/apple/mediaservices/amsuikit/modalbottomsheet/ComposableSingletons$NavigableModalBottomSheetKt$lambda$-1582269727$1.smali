.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;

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
    check-cast p1, LS/b1;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ComposableSingletons$NavigableModalBottomSheetKt$lambda$-1582269727$1;->invoke(LS/b1;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/b1;Lz0/n;I)V
    .locals 26

    const-string v0, "$this$Button"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x11

    const/16 v1, 0x10

    if-ne v0, v1, :cond_1

    invoke-interface/range {p2 .. p2}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface/range {p2 .. p2}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const/16 v21, 0x0

    const/16 v23, 0x6

    const-string v1, "Pop modal"

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x0

    const v25, 0x3fffe

    move-object/from16 v22, p2

    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    return-void
.end method
