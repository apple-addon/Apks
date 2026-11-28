.class public abstract enum Lcom/apple/android/music/common/actionsheet/M$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/M$a$a;,
        Lcom/apple/android/music/common/actionsheet/M$a$b;,
        Lcom/apple/android/music/common/actionsheet/M$a$c;,
        Lcom/apple/android/music/common/actionsheet/M$a$d;,
        Lcom/apple/android/music/common/actionsheet/M$a$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/common/actionsheet/M$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/common/actionsheet/M$a;

.field public static final enum ALBUM:Lcom/apple/android/music/common/actionsheet/M$a;

.field public static final enum ARTIST:Lcom/apple/android/music/common/actionsheet/M$a;

.field public static final enum PLAYLIST_ORDER:Lcom/apple/android/music/common/actionsheet/M$a;

.field public static final enum RELEASE_DATE:Lcom/apple/android/music/common/actionsheet/M$a;

.field public static final enum TITLE:Lcom/apple/android/music/common/actionsheet/M$a;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/M$a$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/actionsheet/M$a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/M$a;->PLAYLIST_ORDER:Lcom/apple/android/music/common/actionsheet/M$a;

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/common/actionsheet/M$a$e;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/apple/android/music/common/actionsheet/M$a$e;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/apple/android/music/common/actionsheet/M$a;->TITLE:Lcom/apple/android/music/common/actionsheet/M$a;

    .line 14
    .line 15
    new-instance v2, Lcom/apple/android/music/common/actionsheet/M$a$b;

    .line 16
    .line 17
    invoke-direct {v2}, Lcom/apple/android/music/common/actionsheet/M$a$b;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v2, Lcom/apple/android/music/common/actionsheet/M$a;->ARTIST:Lcom/apple/android/music/common/actionsheet/M$a;

    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/common/actionsheet/M$a$a;

    .line 23
    .line 24
    invoke-direct {v3}, Lcom/apple/android/music/common/actionsheet/M$a$a;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v3, Lcom/apple/android/music/common/actionsheet/M$a;->ALBUM:Lcom/apple/android/music/common/actionsheet/M$a;

    .line 28
    .line 29
    new-instance v4, Lcom/apple/android/music/common/actionsheet/M$a$d;

    .line 30
    .line 31
    invoke-direct {v4}, Lcom/apple/android/music/common/actionsheet/M$a$d;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v4, Lcom/apple/android/music/common/actionsheet/M$a;->RELEASE_DATE:Lcom/apple/android/music/common/actionsheet/M$a;

    .line 35
    .line 36
    const/4 v5, 0x5

    .line 37
    new-array v5, v5, [Lcom/apple/android/music/common/actionsheet/M$a;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    aput-object v0, v5, v6

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    aput-object v1, v5, v0

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    aput-object v2, v5, v0

    .line 47
    .line 48
    const/4 v0, 0x3

    .line 49
    aput-object v3, v5, v0

    .line 50
    .line 51
    const/4 v0, 0x4

    .line 52
    aput-object v4, v5, v0

    .line 53
    .line 54
    sput-object v5, Lcom/apple/android/music/common/actionsheet/M$a;->$VALUES:[Lcom/apple/android/music/common/actionsheet/M$a;

    .line 55
    .line 56
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Lcom/apple/android/music/common/actionsheet/M$a;->$ENTRIES:Lhi/a;

    .line 61
    .line 62
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static a()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/common/actionsheet/M$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/M$a;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/common/actionsheet/M$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/common/actionsheet/M$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/M$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/common/actionsheet/M$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/M$a;->$VALUES:[Lcom/apple/android/music/common/actionsheet/M$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/common/actionsheet/M$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract e()I
.end method

.method public abstract g()I
.end method
