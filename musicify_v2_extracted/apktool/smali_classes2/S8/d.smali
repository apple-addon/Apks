.class public final enum LS8/d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LS8/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LS8/d;

.field public static final enum High:LS8/d;

.field public static final enum Low:LS8/d;

.field public static final enum Medium:LS8/d;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LS8/d;

    .line 2
    .line 3
    const v1, 0x523ff388

    .line 4
    .line 5
    .line 6
    const-string v2, "Low"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v2, v3, v1}, LS8/d;-><init>(Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LS8/d;->Low:LS8/d;

    .line 13
    .line 14
    new-instance v1, LS8/d;

    .line 15
    .line 16
    const v2, 0x2b2f18ca

    .line 17
    .line 18
    .line 19
    const-string v3, "Medium"

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v1, v3, v4, v2}, LS8/d;-><init>(Ljava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    sput-object v1, LS8/d;->Medium:LS8/d;

    .line 26
    .line 27
    new-instance v2, LS8/d;

    .line 28
    .line 29
    const v3, 0x3c47d442

    .line 30
    .line 31
    .line 32
    const-string v4, "High"

    .line 33
    .line 34
    const/4 v5, 0x2

    .line 35
    invoke-direct {v2, v4, v5, v3}, LS8/d;-><init>(Ljava/lang/String;II)V

    .line 36
    .line 37
    .line 38
    sput-object v2, LS8/d;->High:LS8/d;

    .line 39
    .line 40
    filled-new-array {v0, v1, v2}, [LS8/d;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, LS8/d;->$VALUES:[LS8/d;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, LS8/d;->$ENTRIES:Lhi/a;

    .line 51
    .line 52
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
    iput p3, p0, LS8/d;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LS8/d;
    .locals 1

    .line 1
    const-class v0, LS8/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS8/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LS8/d;
    .locals 1

    .line 1
    sget-object v0, LS8/d;->$VALUES:[LS8/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LS8/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LS8/d;->value:I

    .line 2
    .line 3
    return p0
.end method
