.class public final enum Lv6/d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv6/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lv6/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lv6/d;

.field public static final Companion:Lv6/d$a;

.field public static final enum DELETE_FILES_FROM_PLAYLIST:Lv6/d;

.field public static final enum FULL_PLAYLIST_REMOVED:Lv6/d;

.field public static final enum ML_ITEM_REMOVED:Lv6/d;

.field public static final enum MUTATED_PLAYLIST:Lv6/d;

.field public static final enum PINS_UPDATED:Lv6/d;

.field public static final enum PLAYLIST_EDIT:Lv6/d;

.field public static final enum REPOSITION:Lv6/d;

.field public static final enum UPDATED_PLAYLIST:Lv6/d;

.field private static final allValues:[Lv6/d;


# instance fields
.field private final type:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lv6/d;

    .line 2
    .line 3
    const-string v1, "UPDATED_PLAYLIST"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lv6/d;->UPDATED_PLAYLIST:Lv6/d;

    .line 10
    .line 11
    new-instance v1, Lv6/d;

    .line 12
    .line 13
    const-string v2, "PLAYLIST_EDIT"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lv6/d;->PLAYLIST_EDIT:Lv6/d;

    .line 20
    .line 21
    new-instance v2, Lv6/d;

    .line 22
    .line 23
    const-string v3, "REPOSITION"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lv6/d;->REPOSITION:Lv6/d;

    .line 30
    .line 31
    new-instance v3, Lv6/d;

    .line 32
    .line 33
    const-string v4, "ML_ITEM_REMOVED"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lv6/d;->ML_ITEM_REMOVED:Lv6/d;

    .line 40
    .line 41
    new-instance v4, Lv6/d;

    .line 42
    .line 43
    const-string v5, "FULL_PLAYLIST_REMOVED"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lv6/d;->FULL_PLAYLIST_REMOVED:Lv6/d;

    .line 50
    .line 51
    new-instance v5, Lv6/d;

    .line 52
    .line 53
    const-string v6, "DELETE_FILES_FROM_PLAYLIST"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lv6/d;->DELETE_FILES_FROM_PLAYLIST:Lv6/d;

    .line 60
    .line 61
    new-instance v6, Lv6/d;

    .line 62
    .line 63
    const-string v7, "MUTATED_PLAYLIST"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Lv6/d;->MUTATED_PLAYLIST:Lv6/d;

    .line 70
    .line 71
    new-instance v7, Lv6/d;

    .line 72
    .line 73
    const-string v8, "PINS_UPDATED"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, Lv6/d;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lv6/d;->PINS_UPDATED:Lv6/d;

    .line 80
    .line 81
    filled-new-array/range {v0 .. v7}, [Lv6/d;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lv6/d;->$VALUES:[Lv6/d;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Lv6/d;->$ENTRIES:Lhi/a;

    .line 92
    .line 93
    new-instance v0, Lv6/d$a;

    .line 94
    .line 95
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lv6/d;->Companion:Lv6/d$a;

    .line 99
    .line 100
    invoke-static {}, Lv6/d;->values()[Lv6/d;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    sput-object v0, Lv6/d;->allValues:[Lv6/d;

    .line 105
    .line 106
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
    iput p3, p0, Lv6/d;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic a()[Lv6/d;
    .locals 1

    .line 1
    sget-object v0, Lv6/d;->allValues:[Lv6/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lv6/d;
    .locals 1

    .line 1
    const-class v0, Lv6/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lv6/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lv6/d;
    .locals 1

    .line 1
    sget-object v0, Lv6/d;->$VALUES:[Lv6/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lv6/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lv6/d;->type:I

    .line 2
    .line 3
    return p0
.end method
