.class public final enum Lׅ/ro1;
.super Ljava/lang/Enum;
.source "_"

# interfaces
.implements Lׅ/f10;


# static fields
.field public static A:I

.field public static final B:Lׅ/qo1;

.field public static final enum X:Lׅ/ro1;

.field public static final enum x:Lׅ/ro1;

.field public static final synthetic y:[Lׅ/ro1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lׅ/ro1;

    .line 2
    .line 3
    const-string v1, "pipeline64_opts"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/ro1;->X:Lׅ/ro1;

    .line 10
    .line 11
    new-instance v1, Lׅ/ro1;

    .line 12
    .line 13
    const-string v3, "follow_sr_opts"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lׅ/ro1;->x:Lׅ/ro1;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    new-array v3, v3, [Lׅ/ro1;

    .line 23
    .line 24
    aput-object v0, v3, v2

    .line 25
    .line 26
    aput-object v1, v3, v4

    .line 27
    .line 28
    sput-object v3, Lׅ/ro1;->y:[Lׅ/ro1;

    .line 29
    .line 30
    new-instance v0, Lׅ/qo1;

    .line 31
    .line 32
    invoke-direct {v0, v2}, Lׅ/qo1;-><init>(I)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lׅ/ro1;->B:Lׅ/qo1;

    .line 36
    .line 37
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lׅ/ro1;
    .locals 1

    .line 1
    const-class v0, Lׅ/ro1;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/ro1;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lׅ/ro1;
    .locals 1

    .line 1
    sget-object v0, Lׅ/ro1;->y:[Lׅ/ro1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lׅ/ro1;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final synthetic B(I)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->B(Lׅ/f10;I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final bridge synthetic getName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final bridge synthetic А()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final В()I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lׅ/ro1;->А()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    shl-int/2addr v0, v1

    .line 7
    return v0
.end method
