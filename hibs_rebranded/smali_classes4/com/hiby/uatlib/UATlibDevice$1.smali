.class Lcom/hiby/uatlib/UATlibDevice$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlibDevice;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/hiby/uatlib/UATlibDevice;",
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
.method public createFromParcel(Landroid/os/Parcel;)Lcom/hiby/uatlib/UATlibDevice;
    .locals 1

    .line 2
    new-instance v0, Lcom/hiby/uatlib/UATlibDevice;

    invoke-direct {v0, p1}, Lcom/hiby/uatlib/UATlibDevice;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/hiby/uatlib/UATlibDevice$1;->createFromParcel(Landroid/os/Parcel;)Lcom/hiby/uatlib/UATlibDevice;

    move-result-object p1

    return-object p1
.end method

.method public newArray(I)[Lcom/hiby/uatlib/UATlibDevice;
    .locals 0

    .line 2
    new-array p1, p1, [Lcom/hiby/uatlib/UATlibDevice;

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/hiby/uatlib/UATlibDevice$1;->newArray(I)[Lcom/hiby/uatlib/UATlibDevice;

    move-result-object p1

    return-object p1
.end method
