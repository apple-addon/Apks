.class public final Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;
.super Lcom/apple/android/music/data/onboarding/TastePreference;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$$serializer;,
        Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0010\u0008\u0007\u0018\u0000 (2\u00020\u0001:\u0002()B\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006BW\u0008\u0010\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000c\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0004\u0010\u0014J\'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008$\u0010%R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010&\u0012\u0004\u0008\'\u0010\u0006\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;",
        "Lcom/apple/android/music/data/onboarding/TastePreference;",
        "Landroid/os/Parcel;",
        "parcel",
        "<init>",
        "(Landroid/os/Parcel;)V",
        "()V",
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
        "imageUri",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IILjava/lang/String;IIDDLjava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$app_fuseRelease",
        "(Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;Lek/b;Ldk/e;)V",
        "write$Self",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "getImageUri",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
        "getImageUri$annotations",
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

.field public static final CREATOR:Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;


# instance fields
.field private imageUri:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->CREATOR:Lcom/apple/android/music/data/onboarding/TastePreferenceLabel$CREATOR;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/data/onboarding/TastePreference;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;IIDDLjava/lang/String;Lfk/k0;)V
    .locals 11

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v3, p3

    move v4, p4

    move/from16 v5, p5

    move-wide/from16 v6, p6

    move-wide/from16 v8, p8

    move-object/from16 v10, p11

    .line 1
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/data/onboarding/TastePreference;-><init>(IILjava/lang/String;IIDDLfk/k0;)V

    and-int/lit8 p1, p1, 0x40

    if-nez p1, :cond_0

    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->imageUri:Ljava/lang/String;

    return-void

    :cond_0
    move-object/from16 p1, p10

    goto :goto_0
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/data/onboarding/TastePreference;-><init>(Landroid/os/Parcel;)V

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->imageUri:Ljava/lang/String;

    return-void
.end method

.method private static synthetic getImageUri$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$app_fuseRelease(Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/onboarding/TastePreference;->write$Self(Lcom/apple/android/music/data/onboarding/TastePreference;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->imageUri:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->imageUri:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v1, 0x6

    .line 20
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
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

.method public final getImageUri()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->imageUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    const-string v0, "dest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/data/onboarding/TastePreference;->writeToParcel(Landroid/os/Parcel;I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;->imageUri:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
