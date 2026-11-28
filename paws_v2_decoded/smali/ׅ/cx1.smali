.class public final Lׅ/cx1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lׅ/cx1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/cx1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/cx1;->INSTANCE:Lׅ/cx1;

    .line 7
    .line 8
    return-void
.end method

.method public static final В(Landroid/content/Context;)Lׅ/bx1;
    .locals 1

    .line 1
    const-class v0, Lׅ/bx1;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, Lׅ/bx1;

    .line 11
    .line 12
    return-object p0
.end method
