.class public Landroidx/versionedparcelable/ParcelImpl;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "BanParcelableUsage"
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public final B:Lׅ/l62;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/f52;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/f52;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Landroidx/versionedparcelable/ParcelImpl;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lׅ/k62;

    invoke-direct {v0, p1}, Lׅ/k62;-><init>(Landroid/os/Parcel;)V

    invoke-virtual {v0}, Lׅ/j62;->x()Lׅ/l62;

    move-result-object p1

    iput-object p1, p0, Landroidx/versionedparcelable/ParcelImpl;->B:Lׅ/l62;

    return-void
.end method

.method public constructor <init>(Lׅ/l62;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/versionedparcelable/ParcelImpl;->B:Lׅ/l62;

    return-void
.end method


# virtual methods
.method public final describeContents()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    new-instance p2, Lׅ/k62;

    .line 2
    .line 3
    invoke-direct {p2, p1}, Lׅ/k62;-><init>(Landroid/os/Parcel;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Landroidx/versionedparcelable/ParcelImpl;->B:Lׅ/l62;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lׅ/j62;->K(Lׅ/l62;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
