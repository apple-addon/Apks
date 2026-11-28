.class public final enum LNi/K$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNi/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LNi/K$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LNi/K$b;

.field public static final enum OBJECT_PARAMETER_GENERIC:LNi/K$b;

.field public static final enum OBJECT_PARAMETER_NON_GENERIC:LNi/K$b;

.field public static final enum ONE_COLLECTION_PARAMETER:LNi/K$b;


# instance fields
.field private final isObjectReplacedWithTypeParameter:Z

.field private final valueParametersSignature:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LNi/K$b;

    .line 2
    .line 3
    const-string v1, "Ljava/util/Collection<+Ljava/lang/Object;>;"

    .line 4
    .line 5
    const-string v2, "ONE_COLLECTION_PARAMETER"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v1, v3, v3}, LNi/K$b;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LNi/K$b;->ONE_COLLECTION_PARAMETER:LNi/K$b;

    .line 12
    .line 13
    new-instance v1, LNi/K$b;

    .line 14
    .line 15
    const-string v2, "OBJECT_PARAMETER_NON_GENERIC"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v1, v2, v4, v3, v3}, LNi/K$b;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 20
    .line 21
    .line 22
    sput-object v1, LNi/K$b;->OBJECT_PARAMETER_NON_GENERIC:LNi/K$b;

    .line 23
    .line 24
    new-instance v2, LNi/K$b;

    .line 25
    .line 26
    const-string v4, "Ljava/lang/Object;"

    .line 27
    .line 28
    const-string v5, "OBJECT_PARAMETER_GENERIC"

    .line 29
    .line 30
    const/4 v6, 0x2

    .line 31
    invoke-direct {v2, v5, v4, v6, v3}, LNi/K$b;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 32
    .line 33
    .line 34
    sput-object v2, LNi/K$b;->OBJECT_PARAMETER_GENERIC:LNi/K$b;

    .line 35
    .line 36
    filled-new-array {v0, v1, v2}, [LNi/K$b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, LNi/K$b;->$VALUES:[LNi/K$b;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LNi/K$b;->$ENTRIES:Lhi/a;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LNi/K$b;->valueParametersSignature:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p4, p0, LNi/K$b;->isObjectReplacedWithTypeParameter:Z

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LNi/K$b;
    .locals 1

    .line 1
    const-class v0, LNi/K$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNi/K$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LNi/K$b;
    .locals 1

    .line 1
    sget-object v0, LNi/K$b;->$VALUES:[LNi/K$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LNi/K$b;

    .line 8
    .line 9
    return-object v0
.end method
