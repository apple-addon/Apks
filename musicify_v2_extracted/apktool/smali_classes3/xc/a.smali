.class public final enum Lxc/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lxc/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lxc/a;

.field public static final enum GroupSessionRouteTypeAppleTV:Lxc/a;

.field public static final enum GroupSessionRouteTypeCarKit:Lxc/a;

.field public static final enum GroupSessionRouteTypeCarPlay:Lxc/a;

.field public static final enum GroupSessionRouteTypeHomePod:Lxc/a;

.field public static final enum GroupSessionRouteTypeHomePodMini:Lxc/a;

.field public static final enum GroupSessionRouteTypeSpeaker:Lxc/a;

.field public static final enum GroupSessionRouteTypeUnknown:Lxc/a;


# instance fields
.field private final type:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lxc/a;

    .line 2
    .line 3
    const-string v1, "GroupSessionRouteTypeUnknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lxc/a;->GroupSessionRouteTypeUnknown:Lxc/a;

    .line 10
    .line 11
    new-instance v1, Lxc/a;

    .line 12
    .line 13
    const-string v2, "GroupSessionRouteTypeCarKit"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lxc/a;->GroupSessionRouteTypeCarKit:Lxc/a;

    .line 20
    .line 21
    new-instance v2, Lxc/a;

    .line 22
    .line 23
    const-string v3, "GroupSessionRouteTypeCarPlay"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lxc/a;->GroupSessionRouteTypeCarPlay:Lxc/a;

    .line 30
    .line 31
    new-instance v3, Lxc/a;

    .line 32
    .line 33
    const-string v4, "GroupSessionRouteTypeSpeaker"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    const/4 v6, 0x5

    .line 37
    invoke-direct {v3, v4, v5, v6}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, Lxc/a;->GroupSessionRouteTypeSpeaker:Lxc/a;

    .line 41
    .line 42
    new-instance v4, Lxc/a;

    .line 43
    .line 44
    const/16 v5, 0x8

    .line 45
    .line 46
    const-string v7, "GroupSessionRouteTypeHomePod"

    .line 47
    .line 48
    const/4 v8, 0x4

    .line 49
    invoke-direct {v4, v7, v8, v5}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    sput-object v4, Lxc/a;->GroupSessionRouteTypeHomePod:Lxc/a;

    .line 53
    .line 54
    new-instance v5, Lxc/a;

    .line 55
    .line 56
    const-string v7, "GroupSessionRouteTypeHomePodMini"

    .line 57
    .line 58
    const/16 v8, 0x9

    .line 59
    .line 60
    invoke-direct {v5, v7, v6, v8}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v5, Lxc/a;->GroupSessionRouteTypeHomePodMini:Lxc/a;

    .line 64
    .line 65
    new-instance v6, Lxc/a;

    .line 66
    .line 67
    const/16 v7, 0xb

    .line 68
    .line 69
    const-string v8, "GroupSessionRouteTypeAppleTV"

    .line 70
    .line 71
    const/4 v9, 0x6

    .line 72
    invoke-direct {v6, v8, v9, v7}, Lxc/a;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v6, Lxc/a;->GroupSessionRouteTypeAppleTV:Lxc/a;

    .line 76
    .line 77
    filled-new-array/range {v0 .. v6}, [Lxc/a;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lxc/a;->$VALUES:[Lxc/a;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lxc/a;->$ENTRIES:Lhi/a;

    .line 88
    .line 89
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
    iput p3, p0, Lxc/a;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lxc/a;
    .locals 1

    .line 1
    const-class v0, Lxc/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lxc/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lxc/a;
    .locals 1

    .line 1
    sget-object v0, Lxc/a;->$VALUES:[Lxc/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lxc/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lxc/a;->type:I

    .line 2
    .line 3
    return p0
.end method
