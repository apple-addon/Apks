.class public final enum LO2/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LO2/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum c:LO2/c;

.field public static final enum d:LO2/c;

.field public static final enum e:LO2/c;

.field public static final enum f:LO2/c;

.field public static final synthetic g:[LO2/c;


# instance fields
.field public final a:Z

.field public final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LO2/c;

    .line 2
    .line 3
    const-string v1, "ALL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3, v3}, LO2/c;-><init>(Ljava/lang/String;IZZ)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LO2/c;->c:LO2/c;

    .line 11
    .line 12
    new-instance v1, LO2/c;

    .line 13
    .line 14
    const-string v4, "NONE"

    .line 15
    .line 16
    invoke-direct {v1, v4, v3, v2, v2}, LO2/c;-><init>(Ljava/lang/String;IZZ)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LO2/c;->d:LO2/c;

    .line 20
    .line 21
    new-instance v4, LO2/c;

    .line 22
    .line 23
    const-string v5, "SOURCE"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v4, v5, v6, v3, v2}, LO2/c;-><init>(Ljava/lang/String;IZZ)V

    .line 27
    .line 28
    .line 29
    sput-object v4, LO2/c;->e:LO2/c;

    .line 30
    .line 31
    new-instance v5, LO2/c;

    .line 32
    .line 33
    const-string v7, "RESULT"

    .line 34
    .line 35
    const/4 v8, 0x3

    .line 36
    invoke-direct {v5, v7, v8, v2, v3}, LO2/c;-><init>(Ljava/lang/String;IZZ)V

    .line 37
    .line 38
    .line 39
    sput-object v5, LO2/c;->f:LO2/c;

    .line 40
    .line 41
    const/4 v7, 0x4

    .line 42
    new-array v7, v7, [LO2/c;

    .line 43
    .line 44
    aput-object v0, v7, v2

    .line 45
    .line 46
    aput-object v1, v7, v3

    .line 47
    .line 48
    aput-object v4, v7, v6

    .line 49
    .line 50
    aput-object v5, v7, v8

    .line 51
    .line 52
    sput-object v7, LO2/c;->g:[LO2/c;

    .line 53
    .line 54
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, LO2/c;->a:Z

    .line 5
    .line 6
    iput-boolean p4, p0, LO2/c;->b:Z

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LO2/c;
    .locals 1

    .line 1
    const-class v0, LO2/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO2/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LO2/c;
    .locals 1

    .line 1
    sget-object v0, LO2/c;->g:[LO2/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [LO2/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LO2/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO2/c;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO2/c;->a:Z

    .line 2
    .line 3
    return v0
.end method
