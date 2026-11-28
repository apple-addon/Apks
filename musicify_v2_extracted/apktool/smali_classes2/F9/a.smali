.class public final LF9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF9/a$b;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LF9/a;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:LF9/a;


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:I

.field public final d:J

.field public final e:Z

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM6/d;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF9/a;

    .line 2
    .line 3
    new-instance v1, LF9/a$b;

    .line 4
    .line 5
    invoke-direct {v1}, LF9/a$b;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LF9/a;-><init>(LF9/a$b;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LF9/a;->h:LF9/a;

    .line 12
    .line 13
    new-instance v0, LF9/a$a;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, LF9/a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(LF9/a$b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    iget-boolean v0, p1, LF9/a$b;->a:Z

    iput-boolean v0, p0, LF9/a;->a:Z

    .line 4
    iget v0, p1, LF9/a$b;->b:I

    iput v0, p0, LF9/a;->b:I

    .line 5
    iget v0, p1, LF9/a$b;->c:I

    iput v0, p0, LF9/a;->c:I

    .line 6
    iget-wide v0, p1, LF9/a$b;->d:J

    iput-wide v0, p0, LF9/a;->d:J

    .line 7
    iget-boolean v0, p1, LF9/a$b;->e:Z

    iput-boolean v0, p0, LF9/a;->e:Z

    .line 8
    iget-object v0, p1, LF9/a$b;->f:Ljava/util/List;

    iput-object v0, p0, LF9/a;->f:Ljava/util/List;

    .line 9
    iget-boolean p1, p1, LF9/a$b;->g:Z

    iput-boolean p1, p0, LF9/a;->g:Z

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 6

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, LF9/a;->f:Ljava/util/List;

    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    iput-boolean v1, p0, LF9/a;->a:Z

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, LF9/a;->b:I

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, LF9/a;->c:I

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v4

    iput-wide v4, p0, LF9/a;->d:J

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-eqz v1, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    iput-boolean v1, p0, LF9/a;->e:Z

    .line 17
    const-class v1, LM6/d;

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->readList(Ljava/util/List;Ljava/lang/ClassLoader;)V

    .line 18
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result p1

    if-eqz p1, :cond_2

    move v2, v3

    :cond_2
    iput-boolean v2, p0, LF9/a;->g:Z

    return-void
.end method


# virtual methods
.method public final describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget-boolean p2, p0, LF9/a;->a:Z

    .line 2
    .line 3
    int-to-byte p2, p2

    .line 4
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 5
    .line 6
    .line 7
    iget p2, p0, LF9/a;->b:I

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    .line 11
    .line 12
    iget p2, p0, LF9/a;->c:I

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p0, LF9/a;->d:J

    .line 18
    .line 19
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 20
    .line 21
    .line 22
    iget-boolean p2, p0, LF9/a;->e:Z

    .line 23
    .line 24
    int-to-byte p2, p2

    .line 25
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p0, LF9/a;->f:Ljava/util/List;

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    iget-boolean p0, p0, LF9/a;->g:Z

    .line 34
    .line 35
    int-to-byte p0, p0

    .line 36
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeByte(B)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
