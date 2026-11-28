.class public final enum Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0007\u0008\u0087\u0081\u0002\u0018\u0000 \u00072\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "start",
        "close",
        "review",
        "Companion",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

.field private static final $cachedSerializer$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;

.field public static final enum close:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

.field public static final enum review:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

.field public static final enum start:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->start:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->close:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->review:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 2
    .line 3
    const-string v1, "start"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->start:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 12
    .line 13
    const-string v1, "close"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->close:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 22
    .line 23
    const-string v1, "review"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->review:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$values()[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$VALUES:[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$ENTRIES:Lhi/a;

    .line 42
    .line 43
    new-instance v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->Companion:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;

    .line 50
    .line 51
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 52
    .line 53
    new-instance v1, LBa/k0;

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v1, v2}, LBa/k0;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$cachedSerializer$delegate:Lai/k;

    .line 64
    .line 65
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final synthetic _init_$_anonymous_()Lbk/c;
    .locals 2

    .line 1
    const-string v0, "com.apple.android.music.mediaapi.models.mli.ProgressAction"

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->values()[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static synthetic a()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->_init_$_anonymous_()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$get$cachedSerializer$delegate$cp()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$cachedSerializer$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->$VALUES:[Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 8
    .line 9
    return-object v0
.end method
