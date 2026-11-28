.class public final enum Lcom/apple/android/music/utils/A0;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/A0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/utils/A0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/utils/A0;

.field public static final enum CAMERA:Lcom/apple/android/music/utils/A0;

.field public static final enum CANCEL:Lcom/apple/android/music/utils/A0;

.field public static final Companion:Lcom/apple/android/music/utils/A0$a;

.field public static final enum FILE:Lcom/apple/android/music/utils/A0;

.field public static final enum NAME:Lcom/apple/android/music/utils/A0;

.field public static final enum REMOVE:Lcom/apple/android/music/utils/A0;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/A0;

    .line 2
    .line 3
    const v1, 0x7f140908

    .line 4
    .line 5
    .line 6
    const-string v2, "CAMERA"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/utils/A0;-><init>(Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/apple/android/music/utils/A0;->CAMERA:Lcom/apple/android/music/utils/A0;

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/utils/A0;

    .line 15
    .line 16
    const v2, 0x7f14090a

    .line 17
    .line 18
    .line 19
    const-string v3, "FILE"

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v1, v3, v4, v2}, Lcom/apple/android/music/utils/A0;-><init>(Ljava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/apple/android/music/utils/A0;->FILE:Lcom/apple/android/music/utils/A0;

    .line 26
    .line 27
    new-instance v2, Lcom/apple/android/music/utils/A0;

    .line 28
    .line 29
    const v3, 0x7f14090c

    .line 30
    .line 31
    .line 32
    const-string v4, "REMOVE"

    .line 33
    .line 34
    const/4 v5, 0x2

    .line 35
    invoke-direct {v2, v4, v5, v3}, Lcom/apple/android/music/utils/A0;-><init>(Ljava/lang/String;II)V

    .line 36
    .line 37
    .line 38
    sput-object v2, Lcom/apple/android/music/utils/A0;->REMOVE:Lcom/apple/android/music/utils/A0;

    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/utils/A0;

    .line 41
    .line 42
    const v4, 0x7f14090b

    .line 43
    .line 44
    .line 45
    const-string v5, "NAME"

    .line 46
    .line 47
    const/4 v6, 0x3

    .line 48
    invoke-direct {v3, v5, v6, v4}, Lcom/apple/android/music/utils/A0;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v3, Lcom/apple/android/music/utils/A0;->NAME:Lcom/apple/android/music/utils/A0;

    .line 52
    .line 53
    new-instance v4, Lcom/apple/android/music/utils/A0;

    .line 54
    .line 55
    const v5, 0x7f140909

    .line 56
    .line 57
    .line 58
    const-string v6, "CANCEL"

    .line 59
    .line 60
    const/4 v7, 0x4

    .line 61
    invoke-direct {v4, v6, v7, v5}, Lcom/apple/android/music/utils/A0;-><init>(Ljava/lang/String;II)V

    .line 62
    .line 63
    .line 64
    sput-object v4, Lcom/apple/android/music/utils/A0;->CANCEL:Lcom/apple/android/music/utils/A0;

    .line 65
    .line 66
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/utils/A0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sput-object v0, Lcom/apple/android/music/utils/A0;->$VALUES:[Lcom/apple/android/music/utils/A0;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lcom/apple/android/music/utils/A0;->$ENTRIES:Lhi/a;

    .line 77
    .line 78
    new-instance v0, Lcom/apple/android/music/utils/A0$a;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/android/music/utils/A0;->Companion:Lcom/apple/android/music/utils/A0$a;

    .line 84
    .line 85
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
    iput p3, p0, Lcom/apple/android/music/utils/A0;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/utils/A0;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/utils/A0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/utils/A0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/utils/A0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/A0;->$VALUES:[Lcom/apple/android/music/utils/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/utils/A0;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/utils/A0;->value:I

    .line 2
    .line 3
    return p0
.end method
