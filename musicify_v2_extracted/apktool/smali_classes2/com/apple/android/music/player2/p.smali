.class public final enum Lcom/apple/android/music/player2/p;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/player2/l0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player2/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/player2/p;",
        ">;",
        "Lcom/apple/android/music/player2/l0;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/player2/p;

.field public static final Companion:Lcom/apple/android/music/player2/p$a;

.field public static final enum LANGUAGE:Lcom/apple/android/music/player2/p;

.field public static final enum OFF:Lcom/apple/android/music/player2/p;

.field public static final enum ON:Lcom/apple/android/music/player2/p;

.field public static final enum STYLE:Lcom/apple/android/music/player2/p;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final hasBottomDivider:Z

.field private final id:I

.field private final isMenu:Z

.field private final title:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lcom/apple/android/music/player2/p;

    .line 2
    .line 3
    const v3, 0x7f0a08c7

    .line 4
    .line 5
    .line 6
    const v4, 0x7f1407a8

    .line 7
    .line 8
    .line 9
    const-string v1, "ON"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player2/p;-><init>(Ljava/lang/String;IIIZZ)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/apple/android/music/player2/p;->ON:Lcom/apple/android/music/player2/p;

    .line 18
    .line 19
    new-instance v1, Lcom/apple/android/music/player2/p;

    .line 20
    .line 21
    const v4, 0x7f0a08c6

    .line 22
    .line 23
    .line 24
    const v5, 0x7f1407a0

    .line 25
    .line 26
    .line 27
    const-string v2, "OFF"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    const/4 v6, 0x1

    .line 31
    const/4 v7, 0x0

    .line 32
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/player2/p;-><init>(Ljava/lang/String;IIIZZ)V

    .line 33
    .line 34
    .line 35
    sput-object v1, Lcom/apple/android/music/player2/p;->OFF:Lcom/apple/android/music/player2/p;

    .line 36
    .line 37
    new-instance v2, Lcom/apple/android/music/player2/p;

    .line 38
    .line 39
    const v5, 0x7f0a08c8

    .line 40
    .line 41
    .line 42
    const v6, 0x7f140bd0

    .line 43
    .line 44
    .line 45
    const-string v3, "LANGUAGE"

    .line 46
    .line 47
    const/4 v4, 0x2

    .line 48
    const/4 v8, 0x1

    .line 49
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/player2/p;-><init>(Ljava/lang/String;IIIZZ)V

    .line 50
    .line 51
    .line 52
    sput-object v2, Lcom/apple/android/music/player2/p;->LANGUAGE:Lcom/apple/android/music/player2/p;

    .line 53
    .line 54
    new-instance v3, Lcom/apple/android/music/player2/p;

    .line 55
    .line 56
    const v6, 0x7f0a08ca

    .line 57
    .line 58
    .line 59
    const v7, 0x7f140bd4

    .line 60
    .line 61
    .line 62
    const-string v4, "STYLE"

    .line 63
    .line 64
    const/4 v5, 0x3

    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v9, 0x1

    .line 67
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/player2/p;-><init>(Ljava/lang/String;IIIZZ)V

    .line 68
    .line 69
    .line 70
    sput-object v3, Lcom/apple/android/music/player2/p;->STYLE:Lcom/apple/android/music/player2/p;

    .line 71
    .line 72
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/player2/p;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lcom/apple/android/music/player2/p;->$VALUES:[Lcom/apple/android/music/player2/p;

    .line 77
    .line 78
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Lcom/apple/android/music/player2/p;->$ENTRIES:Lhi/a;

    .line 83
    .line 84
    new-instance v0, Lcom/apple/android/music/player2/p$a;

    .line 85
    .line 86
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 87
    .line 88
    .line 89
    sput-object v0, Lcom/apple/android/music/player2/p;->Companion:Lcom/apple/android/music/player2/p$a;

    .line 90
    .line 91
    const-class v0, Lcom/apple/android/music/player2/p;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Lcom/apple/android/music/player2/p;->TAG:Ljava/lang/String;

    .line 98
    .line 99
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIIZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/music/player2/p;->id:I

    .line 5
    .line 6
    iput p4, p0, Lcom/apple/android/music/player2/p;->title:I

    .line 7
    .line 8
    iput-boolean p5, p0, Lcom/apple/android/music/player2/p;->hasBottomDivider:Z

    .line 9
    .line 10
    iput-boolean p6, p0, Lcom/apple/android/music/player2/p;->isMenu:Z

    .line 11
    .line 12
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/player2/p;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/player2/p;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player2/p;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/player2/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player2/p;->$VALUES:[Lcom/apple/android/music/player2/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/player2/p;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player2/p;->hasBottomDivider:Z

    .line 2
    .line 3
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player2/p;->isMenu:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player2/p;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public final getTitle()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player2/p;->title:I

    .line 2
    .line 3
    return p0
.end method
