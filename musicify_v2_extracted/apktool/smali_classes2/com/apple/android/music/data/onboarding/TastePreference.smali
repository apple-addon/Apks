.class public Lcom/apple/android/music/data/onboarding/TastePreference;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/onboarding/TastePreference$$serializer;,
        Lcom/apple/android/music/data/onboarding/TastePreference$CREATOR;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008%\u0008\u0017\u0018\u0000 <2\u00020\u0001:\u0002<=B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006BM\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000c\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0002\u0010\u0013J\'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008$\u0010%R\u001c\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\t\u0010&\u0012\u0004\u0008\'\u0010\u0003R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000b\u0010(\u0012\u0004\u0008,\u0010\u0003\u001a\u0004\u0008)\u0010\u001d\"\u0004\u0008*\u0010+R(\u0010\u000c\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000c\u0010&\u0012\u0004\u0008/\u0010\u0003\u001a\u0004\u0008-\u0010%\"\u0004\u0008.\u0010\u001fR(\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\r\u0010&\u0012\u0004\u00082\u0010\u0003\u001a\u0004\u00080\u0010%\"\u0004\u00081\u0010\u001fR(\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000f\u00103\u0012\u0004\u00088\u0010\u0003\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R(\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0010\u00103\u0012\u0004\u0008;\u0010\u0003\u001a\u0004\u00089\u00105\"\u0004\u0008:\u00107\u00a8\u0006>"
    }
    d2 = {
        "Lcom/apple/android/music/data/onboarding/TastePreference;",
        "Landroid/os/Parcelable;",
        "<init>",
        "()V",
        "Landroid/os/Parcel;",
        "parcel",
        "(Landroid/os/Parcel;)V",
        "",
        "seen0",
        "id",
        "",
        "name",
        "score",
        "userPreference",
        "",
        "x",
        "y",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IILjava/lang/String;IIDDLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/data/onboarding/TastePreference;Lek/b;Ldk/e;)V",
        "getId",
        "()Ljava/lang/String;",
        "setId",
        "(I)V",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "I",
        "getId$annotations",
        "Ljava/lang/String;",
        "getName",
        "setName",
        "(Ljava/lang/String;)V",
        "getName$annotations",
        "getScore",
        "setScore",
        "getScore$annotations",
        "getUserPreference",
        "setUserPreference",
        "getUserPreference$annotations",
        "D",
        "getX",
        "()D",
        "setX",
        "(D)V",
        "getX$annotations",
        "getY",
        "setY",
        "getY$annotations",
        "CREATOR",
        "$serializer",
        "app_fuseRelease"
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
.field public static final $stable:I

.field public static final CREATOR:Lcom/apple/android/music/data/onboarding/TastePreference$CREATOR;


# instance fields
.field private id:I

.field private name:Ljava/lang/String;

.field private score:I

.field private userPreference:I

.field private x:D

.field private y:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/onboarding/TastePreference$CREATOR;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/onboarding/TastePreference$CREATOR;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/onboarding/TastePreference;->CREATOR:Lcom/apple/android/music/data/onboarding/TastePreference$CREATOR;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/onboarding/TastePreference;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;IIDDLfk/k0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p10, p1, 0x1

    const/4 v0, 0x0

    if-nez p10, :cond_0

    iput v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    goto :goto_0

    :cond_0
    iput p2, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    const/4 p2, 0x0

    iput-object p2, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    goto :goto_2

    :cond_2
    iput p4, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    goto :goto_3

    :cond_3
    iput p5, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    :goto_3
    and-int/lit8 p2, p1, 0x10

    const-wide/16 p3, 0x0

    if-nez p2, :cond_4

    iput-wide p3, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    goto :goto_4

    :cond_4
    iput-wide p6, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    :goto_4
    and-int/lit8 p1, p1, 0x20

    if-nez p1, :cond_5

    iput-wide p3, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    return-void

    :cond_5
    iput-wide p8, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    .line 7
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readDouble()D

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readDouble()D

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    return-void
.end method

.method private static synthetic getId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getName$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getScore$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getUserPreference$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getX$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getY$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/data/onboarding/TastePreference;Lek/b;Ldk/e;)V
    .locals 5

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_4
    iget v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    :goto_2
    iget v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    .line 49
    .line 50
    const/4 v1, 0x2

    .line 51
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 52
    .line 53
    .line 54
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_6

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_6
    iget v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    .line 62
    .line 63
    if-eqz v0, :cond_7

    .line 64
    .line 65
    :goto_3
    iget v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    .line 66
    .line 67
    const/4 v1, 0x3

    .line 68
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 69
    .line 70
    .line 71
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const-wide/16 v1, 0x0

    .line 76
    .line 77
    if-eqz v0, :cond_8

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_8
    iget-wide v3, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    .line 81
    .line 82
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Double;->compare(DD)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    :goto_4
    iget-wide v3, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    .line 89
    .line 90
    const/4 v0, 0x4

    .line 91
    invoke-interface {p1, p2, v0, v3, v4}, Lek/b;->N(Ldk/e;ID)V

    .line 92
    .line 93
    .line 94
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_a

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_a
    iget-wide v3, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    .line 102
    .line 103
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Double;->compare(DD)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_b

    .line 108
    .line 109
    :goto_5
    iget-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    .line 110
    .line 111
    const/4 p0, 0x5

    .line 112
    invoke-interface {p1, p2, p0, v0, v1}, Lek/b;->N(Ldk/e;ID)V

    .line 113
    .line 114
    .line 115
    :cond_b
    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScore()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    .line 2
    .line 3
    return p0
.end method

.method public final getUserPreference()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    .line 2
    .line 3
    return p0
.end method

.method public final getX()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getY()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public final setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setScore(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    .line 2
    .line 3
    return-void
.end method

.method public final setUserPreference(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    .line 2
    .line 3
    return-void
.end method

.method public final setX(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    .line 2
    .line 3
    return-void
.end method

.method public final setY(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    const-string p2, "dest"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->id:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->name:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget p2, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->score:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget p2, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->userPreference:I

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->x:D

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeDouble(D)V

    .line 29
    .line 30
    .line 31
    iget-wide v0, p0, Lcom/apple/android/music/data/onboarding/TastePreference;->y:D

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeDouble(D)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
