.class public final enum Luc/z;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation build Lac/h0;
    version = "1.8"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Luc/z;",
        ">;"
    }
.end annotation

.annotation build Luc/s;
.end annotation


# static fields
.field public static final enum a:Luc/z;

.field public static final enum b:Luc/z;

.field public static final synthetic c:[Luc/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Luc/z;

    .line 2
    .line 3
    const-string v1, "SKIP_SUBTREE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Luc/z;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Luc/z;->a:Luc/z;

    .line 10
    .line 11
    new-instance v0, Luc/z;

    .line 12
    .line 13
    const-string v1, "TERMINATE"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Luc/z;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Luc/z;->b:Luc/z;

    .line 20
    .line 21
    invoke-static {}, Luc/z;->a()[Luc/z;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Luc/z;->c:[Luc/z;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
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

.method public static final synthetic a()[Luc/z;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Luc/z;

    .line 3
    .line 4
    sget-object v1, Luc/z;->a:Luc/z;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Luc/z;->b:Luc/z;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Luc/z;
    .locals 1

    .line 1
    const-class v0, Luc/z;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Luc/z;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Luc/z;
    .locals 1

    .line 1
    sget-object v0, Luc/z;->c:[Luc/z;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Luc/z;

    .line 8
    .line 9
    return-object v0
.end method
