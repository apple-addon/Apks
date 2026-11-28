.class public final enum LNg/h$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNg/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LNg/h$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LNg/h$a;

.field public static final enum COMBINED:LNg/h$a;

.field public static final enum GLOBAL:LNg/h$a;

.field public static final enum NONE:LNg/h$a;

.field public static final enum SDK:LNg/h$a;


# instance fields
.field private final code:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LNg/h$a;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LNg/h$a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LNg/h$a;->NONE:LNg/h$a;

    .line 10
    .line 11
    new-instance v1, LNg/h$a;

    .line 12
    .line 13
    const-string v2, "SDK"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, LNg/h$a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LNg/h$a;->SDK:LNg/h$a;

    .line 20
    .line 21
    new-instance v2, LNg/h$a;

    .line 22
    .line 23
    const-string v3, "GLOBAL"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, LNg/h$a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LNg/h$a;->GLOBAL:LNg/h$a;

    .line 30
    .line 31
    new-instance v3, LNg/h$a;

    .line 32
    .line 33
    const-string v4, "COMBINED"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, LNg/h$a;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LNg/h$a;->COMBINED:LNg/h$a;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [LNg/h$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LNg/h$a;->$VALUES:[LNg/h$a;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LNg/h$a;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LNg/h$a;
    .locals 1

    .line 1
    const-class v0, LNg/h$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNg/h$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LNg/h$a;
    .locals 1

    .line 1
    sget-object v0, LNg/h$a;->$VALUES:[LNg/h$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LNg/h$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LNg/h$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LNg/h$a;->code:I

    .line 2
    .line 3
    return p0
.end method
