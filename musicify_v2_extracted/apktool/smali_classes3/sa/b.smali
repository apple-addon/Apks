.class public final enum Lsa/b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lsa/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lsa/b;

.field public static final enum Head:Lsa/b;

.field public static final enum Last:Lsa/b;

.field public static final enum Specified:Lsa/b;


# instance fields
.field private afterContentItemId:Ljava/lang/String;

.field private beforeContentItemId:Ljava/lang/String;

.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lsa/b;

    .line 2
    .line 3
    const-string v1, "Head"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lsa/b;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lsa/b;->Head:Lsa/b;

    .line 10
    .line 11
    new-instance v1, Lsa/b;

    .line 12
    .line 13
    const-string v2, "Last"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v1, v2, v3, v4}, Lsa/b;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lsa/b;->Last:Lsa/b;

    .line 21
    .line 22
    new-instance v2, Lsa/b;

    .line 23
    .line 24
    const-string v3, "Specified"

    .line 25
    .line 26
    const/4 v5, 0x3

    .line 27
    invoke-direct {v2, v3, v4, v5}, Lsa/b;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lsa/b;->Specified:Lsa/b;

    .line 31
    .line 32
    filled-new-array {v0, v1, v2}, [Lsa/b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lsa/b;->$VALUES:[Lsa/b;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lsa/b;->$ENTRIES:Lhi/a;

    .line 43
    .line 44
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput p3, p0, Lsa/b;->value:I

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lsa/b;->beforeContentItemId:Ljava/lang/String;

    .line 4
    iput-object p1, p0, Lsa/b;->afterContentItemId:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lsa/b;
    .locals 1

    .line 1
    const-class v0, Lsa/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lsa/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lsa/b;
    .locals 1

    .line 1
    sget-object v0, Lsa/b;->$VALUES:[Lsa/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lsa/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lsa/b;->afterContentItemId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lsa/b;->beforeContentItemId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lsa/b;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final n(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsa/b;->afterContentItemId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
