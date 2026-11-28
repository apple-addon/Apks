.class public final enum Lׅ/mq1;
.super Ljava/lang/Enum;
.source "_"

# interfaces
.implements Lׅ/q20;


# static fields
.field public static A:I

.field public static final B:Lׅ/eq1;

.field public static final enum X:Lׅ/mq1;

.field public static final synthetic x:[Lׅ/mq1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/mq1;

    .line 2
    .line 3
    const-string v1, "dvc_devices"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/mq1;->X:Lׅ/mq1;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    new-array v3, v1, [Lׅ/mq1;

    .line 13
    .line 14
    aput-object v0, v3, v2

    .line 15
    .line 16
    sput-object v3, Lׅ/mq1;->x:[Lׅ/mq1;

    .line 17
    .line 18
    new-instance v0, Lׅ/eq1;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lׅ/eq1;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/mq1;->B:Lׅ/eq1;

    .line 24
    .line 25
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lׅ/mq1;
    .locals 1

    .line 1
    const-class v0, Lׅ/mq1;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/mq1;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lׅ/mq1;
    .locals 1

    .line 1
    sget-object v0, Lׅ/mq1;->x:[Lׅ/mq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lׅ/mq1;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final synthetic B(I)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/fw1;->B(Lׅ/q20;I)Z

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
    invoke-virtual {p0}, Lׅ/mq1;->А()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    shl-int/2addr v0, v1

    .line 7
    return v0
.end method
