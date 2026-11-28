.class public final Lcom/maxmpz/widget/MsgBusHostHelper;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lcom/maxmpz/widget/MsgBusHostHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/MsgBusHostHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/widget/MsgBusHostHelper;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/MsgBusHostHelper;->INSTANCE:Lcom/maxmpz/widget/MsgBusHostHelper;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final fromContextOrThrow(Landroid/content/Context;)Lׅ/wu0;
    .locals 1

    .line 1
    const-class v0, Lׅ/wu0;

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
    check-cast p0, Lׅ/wu0;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final fromContext(Landroid/content/Context;)Lׅ/wu0;
    .locals 1

    .line 1
    const-class v0, Lׅ/wu0;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lׅ/wu0;

    .line 8
    .line 9
    return-object p1
.end method
