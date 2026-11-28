.class public final Lׅ/e51;
.super Lׅ/ps;
.source "_"


# static fields
.field public static final B:Lׅ/e51;

.field public static А:Lׅ/ot0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/e51;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/ps;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/e51;->B:Lׅ/e51;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;)Lׅ/c20;
    .locals 3

    .line 1
    new-instance v0, Lׅ/c20;

    .line 2
    .line 3
    sget-object v1, Lׅ/e51;->А:Lׅ/ot0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, p1, v1, v2}, Lׅ/c20;-><init>(Ljava/lang/String;Lׅ/ot0;Z)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const-string p1, "migrationAssistant"

    .line 13
    .line 14
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    throw p1
.end method
