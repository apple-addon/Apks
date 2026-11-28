.class public final enum Lcom/sun/jersey/core/spi/component/ComponentScope;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/sun/jersey/core/spi/component/ComponentScope;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/sun/jersey/core/spi/component/ComponentScope;

.field public static final PERREQUEST_UNDEFINED:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;"
        }
    .end annotation
.end field

.field public static final PERREQUEST_UNDEFINED_SINGLETON:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum PerRequest:Lcom/sun/jersey/core/spi/component/ComponentScope;

.field public static final enum Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

.field public static final UNDEFINED_SINGLETON:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum Undefined:Lcom/sun/jersey/core/spi/component/ComponentScope;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    const-string v1, "Singleton"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/core/spi/component/ComponentScope;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 10
    .line 11
    new-instance v1, Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 12
    .line 13
    const-string v3, "PerRequest"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lcom/sun/jersey/core/spi/component/ComponentScope;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/sun/jersey/core/spi/component/ComponentScope;->PerRequest:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 20
    .line 21
    new-instance v3, Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 22
    .line 23
    const-string v5, "Undefined"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6}, Lcom/sun/jersey/core/spi/component/ComponentScope;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lcom/sun/jersey/core/spi/component/ComponentScope;->Undefined:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 30
    .line 31
    const/4 v5, 0x3

    .line 32
    new-array v7, v5, [Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 33
    .line 34
    aput-object v0, v7, v2

    .line 35
    .line 36
    aput-object v1, v7, v4

    .line 37
    .line 38
    aput-object v3, v7, v6

    .line 39
    .line 40
    sput-object v7, Lcom/sun/jersey/core/spi/component/ComponentScope;->$VALUES:[Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 41
    .line 42
    new-array v7, v6, [Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 43
    .line 44
    aput-object v3, v7, v2

    .line 45
    .line 46
    aput-object v0, v7, v4

    .line 47
    .line 48
    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    sput-object v7, Lcom/sun/jersey/core/spi/component/ComponentScope;->UNDEFINED_SINGLETON:Ljava/util/List;

    .line 57
    .line 58
    new-array v5, v5, [Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 59
    .line 60
    aput-object v1, v5, v2

    .line 61
    .line 62
    aput-object v3, v5, v4

    .line 63
    .line 64
    aput-object v0, v5, v6

    .line 65
    .line 66
    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sput-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->PERREQUEST_UNDEFINED_SINGLETON:Ljava/util/List;

    .line 75
    .line 76
    new-array v0, v6, [Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 77
    .line 78
    aput-object v1, v0, v2

    .line 79
    .line 80
    aput-object v3, v0, v4

    .line 81
    .line 82
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sput-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->PERREQUEST_UNDEFINED:Ljava/util/List;

    .line 91
    .line 92
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->$VALUES:[Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/sun/jersey/core/spi/component/ComponentScope;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 8
    .line 9
    return-object v0
.end method
