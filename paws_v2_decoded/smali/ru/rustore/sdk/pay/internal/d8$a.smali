.class public final Lru/rustore/sdk/pay/internal/d8$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/d8;->a(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;F)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lׅ/oj1;

.field public final synthetic b:F


# direct methods
.method public constructor <init>(Lׅ/oj1;F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/d8$a;->a:Lׅ/oj1;

    .line 2
    .line 3
    iput p2, p0, Lru/rustore/sdk/pay/internal/d8$a;->b:F

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;

    .line 2
    .line 3
    const-string v0, "$this$load"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p1, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->х:Z

    .line 10
    .line 11
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/d8$a;->a:Lׅ/oj1;

    .line 12
    .line 13
    iput-object v1, p1, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->А:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iput-object v1, p1, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->A:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    sget-object v1, Lru/rustore/sdk/imaging/model/Transformation;->Companion:Lru/rustore/sdk/imaging/model/Transformation$Companion;

    .line 18
    .line 19
    iget v2, p0, Lru/rustore/sdk/pay/internal/d8$a;->b:F

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    new-instance v1, Lru/rustore/sdk/imaging/model/RoundedTransformation;

    .line 25
    .line 26
    invoke-direct {v1, v2}, Lru/rustore/sdk/imaging/model/RoundedTransformation;-><init>(F)V

    .line 27
    .line 28
    .line 29
    new-array v0, v0, [Lru/rustore/sdk/imaging/model/Transformation;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    aput-object v1, v0, v2

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lru/rustore/sdk/imaging/model/ImageRequest$Builder;->transformations([Lru/rustore/sdk/imaging/model/Transformation;)Lru/rustore/sdk/imaging/model/ImageRequest$Builder;

    .line 35
    .line 36
    .line 37
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p1
.end method
