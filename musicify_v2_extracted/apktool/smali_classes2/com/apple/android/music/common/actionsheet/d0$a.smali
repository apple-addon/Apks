.class public abstract enum Lcom/apple/android/music/common/actionsheet/d0$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/d0$a$a;,
        Lcom/apple/android/music/common/actionsheet/d0$a$b;,
        Lcom/apple/android/music/common/actionsheet/d0$a$c;,
        Lcom/apple/android/music/common/actionsheet/d0$a$d;,
        Lcom/apple/android/music/common/actionsheet/d0$a$e;,
        Lcom/apple/android/music/common/actionsheet/d0$a$f;,
        Lcom/apple/android/music/common/actionsheet/d0$a$g;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/common/actionsheet/d0$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum END_OF_CONTAINER:Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum END_OF_ITEM:Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum MIN_15:Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum MIN_30:Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum MIN_45:Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum MIN_60:Lcom/apple/android/music/common/actionsheet/d0$a;

.field public static final enum TIMER_OFF:Lcom/apple/android/music/common/actionsheet/d0$a;


# instance fields
.field private final DURATION_MS_15MIN:J

.field private final DURATION_MS_30MIN:J

.field private final DURATION_MS_45MIN:J

.field private final DURATION_MS_60MIN:J

.field private final context:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x5

    .line 3
    const/4 v2, 0x4

    .line 4
    const/4 v3, 0x3

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x1

    .line 7
    const/4 v6, 0x0

    .line 8
    new-instance v7, Lcom/apple/android/music/common/actionsheet/d0$a$g;

    .line 9
    .line 10
    const-string v8, "TIMER_OFF"

    .line 11
    .line 12
    invoke-direct {v7, v8, v6}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    sput-object v7, Lcom/apple/android/music/common/actionsheet/d0$a;->TIMER_OFF:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 16
    .line 17
    new-instance v8, Lcom/apple/android/music/common/actionsheet/d0$a$c;

    .line 18
    .line 19
    const-string v9, "MIN_15"

    .line 20
    .line 21
    invoke-direct {v8, v9, v5}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    sput-object v8, Lcom/apple/android/music/common/actionsheet/d0$a;->MIN_15:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 25
    .line 26
    new-instance v9, Lcom/apple/android/music/common/actionsheet/d0$a$d;

    .line 27
    .line 28
    const-string v10, "MIN_30"

    .line 29
    .line 30
    invoke-direct {v9, v10, v4}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    sput-object v9, Lcom/apple/android/music/common/actionsheet/d0$a;->MIN_30:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 34
    .line 35
    new-instance v10, Lcom/apple/android/music/common/actionsheet/d0$a$e;

    .line 36
    .line 37
    const-string v11, "MIN_45"

    .line 38
    .line 39
    invoke-direct {v10, v11, v3}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    sput-object v10, Lcom/apple/android/music/common/actionsheet/d0$a;->MIN_45:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 43
    .line 44
    new-instance v11, Lcom/apple/android/music/common/actionsheet/d0$a$f;

    .line 45
    .line 46
    const-string v12, "MIN_60"

    .line 47
    .line 48
    invoke-direct {v11, v12, v2}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    sput-object v11, Lcom/apple/android/music/common/actionsheet/d0$a;->MIN_60:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 52
    .line 53
    new-instance v12, Lcom/apple/android/music/common/actionsheet/d0$a$b;

    .line 54
    .line 55
    const-string v13, "END_OF_ITEM"

    .line 56
    .line 57
    invoke-direct {v12, v13, v1}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    sput-object v12, Lcom/apple/android/music/common/actionsheet/d0$a;->END_OF_ITEM:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 61
    .line 62
    new-instance v13, Lcom/apple/android/music/common/actionsheet/d0$a$a;

    .line 63
    .line 64
    const-string v14, "END_OF_CONTAINER"

    .line 65
    .line 66
    invoke-direct {v13, v14, v0}, Lcom/apple/android/music/common/actionsheet/d0$a;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v13, Lcom/apple/android/music/common/actionsheet/d0$a;->END_OF_CONTAINER:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 70
    .line 71
    const/4 v14, 0x7

    .line 72
    new-array v14, v14, [Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 73
    .line 74
    aput-object v7, v14, v6

    .line 75
    .line 76
    aput-object v8, v14, v5

    .line 77
    .line 78
    aput-object v9, v14, v4

    .line 79
    .line 80
    aput-object v10, v14, v3

    .line 81
    .line 82
    aput-object v11, v14, v2

    .line 83
    .line 84
    aput-object v12, v14, v1

    .line 85
    .line 86
    aput-object v13, v14, v0

    .line 87
    .line 88
    sput-object v14, Lcom/apple/android/music/common/actionsheet/d0$a;->$VALUES:[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 89
    .line 90
    invoke-static {v14}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sput-object v0, Lcom/apple/android/music/common/actionsheet/d0$a;->$ENTRIES:Lhi/a;

    .line 95
    .line 96
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    const-wide/32 p1, 0xdbba0

    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_15MIN:J

    const-wide/32 p1, 0x1b7740

    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_30MIN:J

    const-wide/32 p1, 0x2932e0

    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_45MIN:J

    const-wide/32 p1, 0x36ee80

    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_60MIN:J

    .line 2
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->context:Landroid/content/Context;

    return-void
.end method

.method public static t(Lcom/apple/android/music/common/actionsheet/d0$a;J)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1, p2}, Lcom/apple/android/music/playback/SleepTimer;->setTimer(J)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/SleepTimer;->setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance p2, Lcom/apple/android/music/events/SnackBarEvent;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/actionsheet/d0$a;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {p2, p0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/common/actionsheet/d0$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/common/actionsheet/d0$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/d0$a;->$VALUES:[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_15MIN:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_30MIN:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final n()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_45MIN:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final o()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/d0$a;->DURATION_MS_60MIN:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public abstract p(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
.end method

.method public abstract q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
.end method

.method public abstract r(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
.end method

.method public abstract s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
.end method
