.class public final enum LS8/b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LS8/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LS8/b;

.field public static final enum Basic:LS8/b;

.field public static final enum Full:LS8/b;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LS8/b;

    .line 2
    .line 3
    const v1, 0x523ff388

    .line 4
    .line 5
    .line 6
    const-string v2, "Full"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v2, v3, v1}, LS8/b;-><init>(Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LS8/b;->Full:LS8/b;

    .line 13
    .line 14
    new-instance v1, LS8/b;

    .line 15
    .line 16
    const v2, 0x3c47d442

    .line 17
    .line 18
    .line 19
    const-string v3, "Basic"

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v1, v3, v4, v2}, LS8/b;-><init>(Ljava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    sput-object v1, LS8/b;->Basic:LS8/b;

    .line 26
    .line 27
    filled-new-array {v0, v1}, [LS8/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LS8/b;->$VALUES:[LS8/b;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, LS8/b;->$ENTRIES:Lhi/a;

    .line 38
    .line 39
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
    iput p3, p0, LS8/b;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LS8/b;
    .locals 1

    .line 1
    const-class v0, LS8/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS8/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LS8/b;
    .locals 1

    .line 1
    sget-object v0, LS8/b;->$VALUES:[LS8/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LS8/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LS8/b;->value:I

    .line 2
    .line 3
    return p0
.end method
