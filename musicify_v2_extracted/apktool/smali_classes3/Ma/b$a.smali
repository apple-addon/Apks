.class public final enum LMa/b$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMa/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LMa/b$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LMa/b$a;

.field public static final enum ALLOW:LMa/b$a;

.field public static final enum DISALLOW:LMa/b$a;


# instance fields
.field private final allow:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LMa/b$a;

    .line 2
    .line 3
    const-string v1, "ALLOW"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LMa/b$a;-><init>(Ljava/lang/String;IZ)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LMa/b$a;->ALLOW:LMa/b$a;

    .line 11
    .line 12
    new-instance v1, LMa/b$a;

    .line 13
    .line 14
    const-string v4, "DISALLOW"

    .line 15
    .line 16
    invoke-direct {v1, v4, v3, v2}, LMa/b$a;-><init>(Ljava/lang/String;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LMa/b$a;->DISALLOW:LMa/b$a;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [LMa/b$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LMa/b$a;->$VALUES:[LMa/b$a;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, LMa/b$a;->allow:Z

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LMa/b$a;
    .locals 1

    .line 1
    const-class v0, LMa/b$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LMa/b$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LMa/b$a;
    .locals 1

    .line 1
    sget-object v0, LMa/b$a;->$VALUES:[LMa/b$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LMa/b$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LMa/b$a;

    .line 8
    .line 9
    return-object v0
.end method
