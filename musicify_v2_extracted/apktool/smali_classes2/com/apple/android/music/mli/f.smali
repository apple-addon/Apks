.class public final Lcom/apple/android/music/mli/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mli/f$a;,
        Lcom/apple/android/music/mli/f$b;,
        Lcom/apple/android/music/mli/f$c;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/mli/f$c;

.field public static final h:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:Lcom/apple/android/music/mli/f$b;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/Integer;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lcom/apple/android/music/mli/f$c;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/apple/android/music/mli/f$c;-><init>()V

    .line 5
    .line 6
    .line 7
    sput-object v1, Lcom/apple/android/music/mli/f;->Companion:Lcom/apple/android/music/mli/f$c;

    .line 8
    .line 9
    const-string v1, "com.apple.android.music.mli.MLIPayload.ActionType"

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/mli/f$b;->values()[Lcom/apple/android/music/mli/f$b;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v1, v2}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x7

    .line 20
    new-array v2, v2, [Lbk/c;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object v1, v2, v3

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    aput-object v0, v2, v1

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    aput-object v0, v2, v1

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    aput-object v0, v2, v1

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    aput-object v0, v2, v1

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    aput-object v0, v2, v1

    .line 39
    .line 40
    const/4 v1, 0x6

    .line 41
    aput-object v0, v2, v1

    .line 42
    .line 43
    sput-object v2, Lcom/apple/android/music/mli/f;->h:[Lbk/c;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
