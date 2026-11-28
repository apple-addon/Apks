.class final Lcom/savitech_ic/lhdclib/LHDCConf$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCConf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/savitech_ic/lhdclib/LHDCConf;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Lcom/savitech_ic/lhdclib/LHDCConf;
    .locals 1

    .line 2
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCConf;

    invoke-direct {v0, p1}, Lcom/savitech_ic/lhdclib/LHDCConf;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCConf$1;->createFromParcel(Landroid/os/Parcel;)Lcom/savitech_ic/lhdclib/LHDCConf;

    move-result-object p1

    return-object p1
.end method

.method public newArray(I)[Lcom/savitech_ic/lhdclib/LHDCConf;
    .locals 0

    .line 2
    new-array p1, p1, [Lcom/savitech_ic/lhdclib/LHDCConf;

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/savitech_ic/lhdclib/LHDCConf$1;->newArray(I)[Lcom/savitech_ic/lhdclib/LHDCConf;

    move-result-object p1

    return-object p1
.end method
