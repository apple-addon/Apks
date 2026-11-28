.class public final enum Lcom/apple/android/music/common/z;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/z$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/common/z;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/common/z;

.field public static final Companion:Lcom/apple/android/music/common/z$a;

.field public static final enum HOME:Lcom/apple/android/music/common/z;

.field public static final enum LIBRARY:Lcom/apple/android/music/common/z;

.field public static final enum NEW:Lcom/apple/android/music/common/z;

.field public static final enum RADIO:Lcom/apple/android/music/common/z;

.field public static final enum SEARCH:Lcom/apple/android/music/common/z;


# instance fields
.field private final icon:I

.field private final navId:I

.field private final serverId:Ljava/lang/String;

.field private final tabNameRes:I


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, Lcom/apple/android/music/common/z;

    .line 2
    .line 3
    const-string v5, "my_music"

    .line 4
    .line 5
    const v3, 0x7f14092e

    .line 6
    .line 7
    .line 8
    const-string v1, "LIBRARY"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const v4, 0x7f0a0b03

    .line 12
    .line 13
    .line 14
    const v6, 0x7f080645

    .line 15
    .line 16
    .line 17
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/z;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/common/z;->LIBRARY:Lcom/apple/android/music/common/z;

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/common/z;

    .line 23
    .line 24
    const-string v6, "browse"

    .line 25
    .line 26
    const v4, 0x7f140786

    .line 27
    .line 28
    .line 29
    const-string v2, "NEW"

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const v5, 0x7f0a0b04

    .line 33
    .line 34
    .line 35
    const v7, 0x7f080644

    .line 36
    .line 37
    .line 38
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/common/z;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    sput-object v1, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 42
    .line 43
    new-instance v2, Lcom/apple/android/music/common/z;

    .line 44
    .line 45
    const-string v7, "for_you"

    .line 46
    .line 47
    const v5, 0x7f140627

    .line 48
    .line 49
    .line 50
    const-string v3, "HOME"

    .line 51
    .line 52
    const/4 v4, 0x2

    .line 53
    const v6, 0x7f0a0b02

    .line 54
    .line 55
    .line 56
    const v8, 0x7f080853

    .line 57
    .line 58
    .line 59
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/common/z;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    sput-object v2, Lcom/apple/android/music/common/z;->HOME:Lcom/apple/android/music/common/z;

    .line 63
    .line 64
    new-instance v3, Lcom/apple/android/music/common/z;

    .line 65
    .line 66
    const-string v8, "radio"

    .line 67
    .line 68
    const v6, 0x7f14084d

    .line 69
    .line 70
    .line 71
    const-string v4, "RADIO"

    .line 72
    .line 73
    const/4 v5, 0x3

    .line 74
    const v7, 0x7f0a0b05

    .line 75
    .line 76
    .line 77
    const v9, 0x7f080647

    .line 78
    .line 79
    .line 80
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/common/z;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    sput-object v3, Lcom/apple/android/music/common/z;->RADIO:Lcom/apple/android/music/common/z;

    .line 84
    .line 85
    new-instance v4, Lcom/apple/android/music/common/z;

    .line 86
    .line 87
    const-string v9, "search"

    .line 88
    .line 89
    const v7, 0x7f1408ce

    .line 90
    .line 91
    .line 92
    const-string v5, "SEARCH"

    .line 93
    .line 94
    const/4 v6, 0x4

    .line 95
    const v8, 0x7f0a0b06

    .line 96
    .line 97
    .line 98
    const v10, 0x7f080648

    .line 99
    .line 100
    .line 101
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/common/z;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    sput-object v4, Lcom/apple/android/music/common/z;->SEARCH:Lcom/apple/android/music/common/z;

    .line 105
    .line 106
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/apple/android/music/common/z;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sput-object v0, Lcom/apple/android/music/common/z;->$VALUES:[Lcom/apple/android/music/common/z;

    .line 111
    .line 112
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sput-object v0, Lcom/apple/android/music/common/z;->$ENTRIES:Lhi/a;

    .line 117
    .line 118
    new-instance v0, Lcom/apple/android/music/common/z$a;

    .line 119
    .line 120
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lcom/apple/android/music/common/z;->Companion:Lcom/apple/android/music/common/z$a;

    .line 124
    .line 125
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lcom/apple/android/music/common/z;->serverId:Ljava/lang/String;

    .line 5
    .line 6
    iput p3, p0, Lcom/apple/android/music/common/z;->tabNameRes:I

    .line 7
    .line 8
    iput p4, p0, Lcom/apple/android/music/common/z;->navId:I

    .line 9
    .line 10
    iput p6, p0, Lcom/apple/android/music/common/z;->icon:I

    .line 11
    .line 12
    return-void
.end method

.method public static a()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/common/z;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/common/z;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final e(I)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/common/z;->Companion:Lcom/apple/android/music/common/z$a;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Lcom/apple/android/music/common/z$a;->a(Ljava/lang/Integer;)Lcom/apple/android/music/common/z;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v1, "Fragment tag does not exist for id: "

    .line 40
    .line 41
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/common/z;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/common/z;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/z;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/common/z;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/z;->$VALUES:[Lcom/apple/android/music/common/z;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/common/z;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/z;->icon:I

    .line 2
    .line 3
    return p0
.end method

.method public final n()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/z;->navId:I

    .line 2
    .line 3
    return p0
.end method

.method public final o()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/z;->serverId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget p0, p0, Lcom/apple/android/music/common/z;->tabNameRes:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "getString(...)"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method
