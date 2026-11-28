.class public final Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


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
        "Loi/a<",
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


# instance fields
.field final synthetic $initialState:Ljava/lang/Enum;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Enum;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$1$1;->$initialState:Ljava/lang/Enum;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$1$1;->invoke()Lz0/t0;

    move-result-object p0

    return-object p0
.end method

.method public final invoke()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "TT;>;"
        }
    .end annotation

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/utils/EnumUtilsKt$rememberSavableEnumState$1$1;->$initialState:Ljava/lang/Enum;

    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p0

    return-object p0
.end method
