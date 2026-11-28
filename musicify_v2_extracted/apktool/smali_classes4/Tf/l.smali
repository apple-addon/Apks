.class public abstract enum LTf/l;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements LTf/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LTf/l;",
        ">;",
        "LTf/j<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LTf/l;

.field public static final enum ALWAYS_FALSE:LTf/l;

.field public static final enum ALWAYS_TRUE:LTf/l;

.field public static final enum IS_NULL:LTf/l;

.field public static final enum NOT_NULL:LTf/l;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LTf/l$a;

    .line 2
    .line 3
    invoke-direct {v0}, LTf/l$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LTf/l;->ALWAYS_TRUE:LTf/l;

    .line 7
    .line 8
    new-instance v1, LTf/l$b;

    .line 9
    .line 10
    invoke-direct {v1}, LTf/l$b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, LTf/l;->ALWAYS_FALSE:LTf/l;

    .line 14
    .line 15
    new-instance v2, LTf/l$c;

    .line 16
    .line 17
    invoke-direct {v2}, LTf/l$c;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v2, LTf/l;->IS_NULL:LTf/l;

    .line 21
    .line 22
    new-instance v3, LTf/l$d;

    .line 23
    .line 24
    invoke-direct {v3}, LTf/l$d;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v3, LTf/l;->NOT_NULL:LTf/l;

    .line 28
    .line 29
    const/4 v4, 0x4

    .line 30
    new-array v4, v4, [LTf/l;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    aput-object v0, v4, v5

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v4, v0

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    aput-object v2, v4, v0

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    aput-object v3, v4, v0

    .line 43
    .line 44
    sput-object v4, LTf/l;->$VALUES:[LTf/l;

    .line 45
    .line 46
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LTf/l;
    .locals 1

    .line 1
    const-class v0, LTf/l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LTf/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LTf/l;
    .locals 1

    .line 1
    sget-object v0, LTf/l;->$VALUES:[LTf/l;

    .line 2
    .line 3
    invoke-virtual {v0}, [LTf/l;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LTf/l;

    .line 8
    .line 9
    return-object v0
.end method
