.class public final enum Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime Lcom/google/gson/annotations/JsonAdapter;
    value = Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType$Adapter;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType$Adapter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

.field public static final enum c:Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

.field public static final synthetic d:[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 2
    .line 3
    const-string v1, "TV"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v1}, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->b:Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const-string v2, "Radio"

    .line 15
    .line 16
    const-string v3, "RADIO"

    .line 17
    .line 18
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->c:Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->a()[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->d:[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 28
    .line 29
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
    iput-object p3, p0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 3
    .line 4
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->b:Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->c:Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->values()[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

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
    iget-object v4, v3, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->a:Ljava/lang/String;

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

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->d:[Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/LiveTvChannelType;->a:Ljava/lang/String;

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
