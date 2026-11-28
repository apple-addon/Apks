.class public final Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt;->rememberSavableEnumState(Ljava/lang/Enum;Lz0/n;I)Lz0/t0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Integer;",
        "Lz0/t0<",
        "TT;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0xb0
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$2;->invoke(Ljava/lang/Integer;)Lz0/t0;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Integer;)Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Lz0/t0<",
            "TT;>;"
        }
    .end annotation

    const/4 p0, 0x0

    if-nez p1, :cond_0

    return-object p0

    .line 2
    :cond_0
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    throw p0
.end method
