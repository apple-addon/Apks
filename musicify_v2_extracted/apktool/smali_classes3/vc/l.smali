.class public final enum Lvc/l;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvc/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lvc/l;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lvc/l;

.field public static final Companion:Lvc/l$a;

.field public static final enum Grid:Lvc/l;

.field public static final enum ScrollingList:Lvc/l;

.field private static final scrollListMinHeight:F

.field private static final scrollListMinWidth:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lvc/l;

    .line 2
    .line 3
    const-string v1, "ScrollingList"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lvc/l;->ScrollingList:Lvc/l;

    .line 10
    .line 11
    new-instance v1, Lvc/l;

    .line 12
    .line 13
    const-string v2, "Grid"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lvc/l;->Grid:Lvc/l;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Lvc/l;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lvc/l;->$VALUES:[Lvc/l;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lvc/l;->$ENTRIES:Lhi/a;

    .line 32
    .line 33
    new-instance v0, Lvc/l$a;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lvc/l;->Companion:Lvc/l$a;

    .line 39
    .line 40
    const/16 v0, 0xb4

    .line 41
    .line 42
    int-to-float v0, v0

    .line 43
    sput v0, Lvc/l;->scrollListMinWidth:F

    .line 44
    .line 45
    const/16 v0, 0x90

    .line 46
    .line 47
    int-to-float v0, v0

    .line 48
    sput v0, Lvc/l;->scrollListMinHeight:F

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static final synthetic a()F
    .locals 1

    .line 1
    sget v0, Lvc/l;->scrollListMinHeight:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic e()F
    .locals 1

    .line 1
    sget v0, Lvc/l;->scrollListMinWidth:F

    .line 2
    .line 3
    return v0
.end method

.method public static valueOf(Ljava/lang/String;)Lvc/l;
    .locals 1

    .line 1
    const-class v0, Lvc/l;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lvc/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lvc/l;
    .locals 1

    .line 1
    sget-object v0, Lvc/l;->$VALUES:[Lvc/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lvc/l;

    .line 8
    .line 9
    return-object v0
.end method
