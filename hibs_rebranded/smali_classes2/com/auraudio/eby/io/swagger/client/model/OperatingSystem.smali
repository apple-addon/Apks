.class public final enum Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime Lcom/google/gson/annotations/JsonAdapter;
    value = Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem$Adapter;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem$Adapter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

.field public static final enum c:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

.field public static final enum d:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

.field public static final enum e:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

.field public static final enum f:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

.field public static final synthetic g:[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Windows"

    .line 5
    .line 6
    const-string v3, "WINDOWS"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->b:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "Linux"

    .line 17
    .line 18
    const-string v3, "LINUX"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->c:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 26
    .line 27
    const-string v1, "OSX"

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    invoke-direct {v0, v1, v2, v1}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->d:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 36
    .line 37
    const-string v1, "BSD"

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    invoke-direct {v0, v1, v2, v1}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->e:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 44
    .line 45
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 46
    .line 47
    const/4 v1, 0x4

    .line 48
    const-string v2, "Android"

    .line 49
    .line 50
    const-string v3, "ANDROID"

    .line 51
    .line 52
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->f:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->a()[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->g:[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 62
    .line 63
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 3
    .line 4
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->b:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->c:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->d:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->e:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->f:Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->values()[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->g:[Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/OperatingSystem;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
