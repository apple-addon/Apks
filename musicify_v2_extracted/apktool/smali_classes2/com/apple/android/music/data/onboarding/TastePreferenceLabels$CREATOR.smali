.class public final Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CREATOR"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;",
        ">;"
    }
.end annotation

.annotation runtime Lfk/V;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0087\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0013\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;",
        "Landroid/os/Parcelable$Creator;",
        "Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;",
        "<init>",
        "()V",
        "Landroid/os/Parcel;",
        "parcel",
        "createFromParcel",
        "(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;",
        "",
        "size",
        "",
        "newArray",
        "(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;-><init>()V

    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;
    .locals 0

    const-string p0, "parcel"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;

    invoke-direct {p0, p1}, Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;-><init>(Landroid/os/Parcel;)V

    return-object p0
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;->createFromParcel(Landroid/os/Parcel;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;

    move-result-object p0

    return-object p0
.end method

.method public newArray(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;
    .locals 0

    .line 2
    new-array p0, p1, [Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;

    return-object p0
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$CREATOR;->newArray(I)[Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;

    move-result-object p0

    return-object p0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/android/music/data/onboarding/TastePreferenceLabels;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$$serializer;->INSTANCE:Lcom/apple/android/music/data/onboarding/TastePreferenceLabels$$serializer;

    .line 2
    .line 3
    return-object p0
.end method
