.class public final Lׅ/ez;
.super Lׅ/rz1;
.source "_"


# static fields
.field public static final В:Lׅ/ez;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ez;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ez;->В:Lׅ/ez;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lׅ/rz1;
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/mk0;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, p0}, Lׅ/mk0;-><init>(Lkotlin/reflect/KClass;Ljava/lang/Object;Lׅ/rz1;)V

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "{}"

    .line 2
    .line 3
    return-object v0
.end method

.method public final В(Lkotlin/reflect/KClass;)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
