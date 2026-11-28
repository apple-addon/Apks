.class public final enum LG1/b$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LG1/b$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:LG1/b$a;

.field public static final enum c:LG1/b$a;

.field public static final enum d:LG1/b$a;

.field public static final synthetic e:[LG1/b$a;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LG1/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "20000920"

    .line 5
    .line 6
    const-string v3, "Invoice"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LG1/b$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LG1/b$a;->b:LG1/b$a;

    .line 12
    .line 13
    new-instance v2, LG1/b$a;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const-string v4, "20000067"

    .line 17
    .line 18
    const-string v5, "AccountAuth"

    .line 19
    .line 20
    invoke-direct {v2, v5, v3, v4}, LG1/b$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, LG1/b$a;->c:LG1/b$a;

    .line 24
    .line 25
    new-instance v4, LG1/b$a;

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    const-string v6, "60000157"

    .line 29
    .line 30
    const-string v7, "Deduct"

    .line 31
    .line 32
    invoke-direct {v4, v7, v5, v6}, LG1/b$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v4, LG1/b$a;->d:LG1/b$a;

    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    new-array v6, v6, [LG1/b$a;

    .line 39
    .line 40
    aput-object v0, v6, v1

    .line 41
    .line 42
    aput-object v2, v6, v3

    .line 43
    .line 44
    aput-object v4, v6, v5

    .line 45
    .line 46
    sput-object v6, LG1/b$a;->e:[LG1/b$a;

    .line 47
    .line 48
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
    iput-object p3, p0, LG1/b$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LG1/b$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LG1/b$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LG1/b$a;
    .locals 1

    .line 1
    const-class v0, LG1/b$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LG1/b$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LG1/b$a;
    .locals 1

    .line 1
    sget-object v0, LG1/b$a;->e:[LG1/b$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LG1/b$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LG1/b$a;

    .line 8
    .line 9
    return-object v0
.end method
