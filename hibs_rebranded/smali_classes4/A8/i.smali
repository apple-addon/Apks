.class public final enum LA8/i;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LA8/i;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:LA8/i;

.field public static final enum c:LA8/i;

.field public static final synthetic d:[LA8/i;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LA8/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "start"

    .line 5
    .line 6
    const-string v3, "START_SERVICE"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LA8/i;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LA8/i;->b:LA8/i;

    .line 12
    .line 13
    new-instance v2, LA8/i;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const-string v4, "stop"

    .line 17
    .line 18
    const-string v5, "STOP_SERVICE"

    .line 19
    .line 20
    invoke-direct {v2, v5, v3, v4}, LA8/i;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, LA8/i;->c:LA8/i;

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    new-array v4, v4, [LA8/i;

    .line 27
    .line 28
    aput-object v0, v4, v1

    .line 29
    .line 30
    aput-object v2, v4, v3

    .line 31
    .line 32
    sput-object v4, LA8/i;->d:[LA8/i;

    .line 33
    .line 34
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
    iput-object p3, p0, LA8/i;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LA8/i;
    .locals 1

    .line 1
    const-class v0, LA8/i;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LA8/i;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LA8/i;
    .locals 1

    .line 1
    sget-object v0, LA8/i;->d:[LA8/i;

    .line 2
    .line 3
    invoke-virtual {v0}, [LA8/i;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LA8/i;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/i;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
