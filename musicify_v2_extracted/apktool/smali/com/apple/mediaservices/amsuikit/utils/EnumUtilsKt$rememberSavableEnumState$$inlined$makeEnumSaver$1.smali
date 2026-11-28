.class public final Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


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
        "Loi/p<",
        "LL0/w;",
        "Lz0/t0<",
        "TT;>;",
        "Ljava/lang/Integer;",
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
    xi = 0xb0
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;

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
.method public final invoke(LL0/w;Lz0/t0;)Ljava/lang/Integer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL0/w;",
            "Lz0/t0<",
            "TT;>;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    const-string p0, "$this$Saver"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "mutableState"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Enum;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL0/w;

    check-cast p2, Lz0/t0;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1;->invoke(LL0/w;Lz0/t0;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method
