.class public final enum Lze/s$a;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lze/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lze/s$a;",
        ">;",
        "Landroid/os/Parcelable;"
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lze/s$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum NOT_SUPPORTED:Lze/s$a;

.field public static final enum PRESENT:Lze/s$a;

.field public static final enum SUPPORTED:Lze/s$a;

.field private static final synthetic zza:[Lze/s$a;


# instance fields
.field private final zzb:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lze/s$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "present"

    .line 5
    .line 6
    const-string v3, "PRESENT"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lze/s$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lze/s$a;->PRESENT:Lze/s$a;

    .line 12
    .line 13
    new-instance v1, Lze/s$a;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const-string v3, "supported"

    .line 17
    .line 18
    const-string v4, "SUPPORTED"

    .line 19
    .line 20
    invoke-direct {v1, v4, v2, v3}, Lze/s$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lze/s$a;->SUPPORTED:Lze/s$a;

    .line 24
    .line 25
    new-instance v2, Lze/s$a;

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    const-string v4, "not-supported"

    .line 29
    .line 30
    const-string v5, "NOT_SUPPORTED"

    .line 31
    .line 32
    invoke-direct {v2, v5, v3, v4}, Lze/s$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lze/s$a;->NOT_SUPPORTED:Lze/s$a;

    .line 36
    .line 37
    filled-new-array {v0, v1, v2}, [Lze/s$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lze/s$a;->zza:[Lze/s$a;

    .line 42
    .line 43
    new-instance v0, Lze/S;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lze/s$a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lze/s$a;->zzb:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Ljava/lang/String;)Lze/s$a;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lze/s$b;
        }
    .end annotation

    .line 1
    invoke-static {}, Lze/s$a;->values()[Lze/s$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lze/s$a;->zzb:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v0, Lze/s$b;

    .line 24
    .line 25
    const-string v1, "TokenBindingStatus "

    .line 26
    .line 27
    const-string v2, " not supported"

    .line 28
    .line 29
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lze/s$a;
    .locals 1

    .line 1
    const-class v0, Lze/s$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lze/s$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lze/s$a;
    .locals 1

    .line 1
    sget-object v0, Lze/s$a;->zza:[Lze/s$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lze/s$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lze/s$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lze/s$a;->zzb:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lze/s$a;->zzb:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
