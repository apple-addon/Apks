.class public final enum Lcom/apple/android/music/player2/m;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/player2/l0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/player2/m;",
        ">;",
        "Lcom/apple/android/music/player2/l0;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/player2/m;

.field public static final enum LANGUAGES:Lcom/apple/android/music/player2/m;

.field public static final enum OVERFLOW:Lcom/apple/android/music/player2/m;

.field public static final enum SUBTITLES:Lcom/apple/android/music/player2/m;


# instance fields
.field private final icon:I

.field private final id:I

.field private final title:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/player2/m;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const v3, 0x7f0a08c2

    .line 5
    .line 6
    .line 7
    const-string v1, "OVERFLOW"

    .line 8
    .line 9
    const v4, 0x7f140bcf

    .line 10
    .line 11
    .line 12
    const v5, 0x7f08064d

    .line 13
    .line 14
    .line 15
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player2/m;-><init>(Ljava/lang/String;IIII)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/apple/android/music/player2/m;->OVERFLOW:Lcom/apple/android/music/player2/m;

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/player2/m;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    const v4, 0x7f0a08c0

    .line 24
    .line 25
    .line 26
    const-string v2, "LANGUAGES"

    .line 27
    .line 28
    const v5, 0x7f140bce

    .line 29
    .line 30
    .line 31
    const v6, 0x7f080650

    .line 32
    .line 33
    .line 34
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player2/m;-><init>(Ljava/lang/String;IIII)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Lcom/apple/android/music/player2/m;->LANGUAGES:Lcom/apple/android/music/player2/m;

    .line 38
    .line 39
    new-instance v2, Lcom/apple/android/music/player2/m;

    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    const v5, 0x7f0a08c9

    .line 43
    .line 44
    .line 45
    const-string v3, "SUBTITLES"

    .line 46
    .line 47
    const v6, 0x7f140bd9

    .line 48
    .line 49
    .line 50
    const v7, 0x7f080655

    .line 51
    .line 52
    .line 53
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/player2/m;-><init>(Ljava/lang/String;IIII)V

    .line 54
    .line 55
    .line 56
    sput-object v2, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 57
    .line 58
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/player2/m;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lcom/apple/android/music/player2/m;->$VALUES:[Lcom/apple/android/music/player2/m;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lcom/apple/android/music/player2/m;->$ENTRIES:Lhi/a;

    .line 69
    .line 70
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/music/player2/m;->id:I

    .line 5
    .line 6
    iput p4, p0, Lcom/apple/android/music/player2/m;->title:I

    .line 7
    .line 8
    iput p5, p0, Lcom/apple/android/music/player2/m;->icon:I

    .line 9
    .line 10
    return-void
.end method

.method public static a()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/player2/m;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/player2/m;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/player2/m;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/player2/m;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player2/m;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/player2/m;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player2/m;->$VALUES:[Lcom/apple/android/music/player2/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/player2/m;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player2/m;->icon:I

    .line 2
    .line 3
    return p0
.end method

.method public final getId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player2/m;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public final getTitle()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player2/m;->title:I

    .line 2
    .line 3
    return p0
.end method
