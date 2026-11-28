.class public final Lru/rustore/sdk/imaging/model/Transformation$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/imaging/model/Transformation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final circle()Lru/rustore/sdk/imaging/model/Transformation;
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/imaging/model/CircleTransformation;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final roundedCorners(F)Lru/rustore/sdk/imaging/model/Transformation;
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/imaging/model/RoundedTransformation;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lru/rustore/sdk/imaging/model/RoundedTransformation;-><init>(F)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
