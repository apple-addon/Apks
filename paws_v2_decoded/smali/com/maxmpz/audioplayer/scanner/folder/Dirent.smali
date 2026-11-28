.class public final Lcom/maxmpz/audioplayer/scanner/folder/Dirent;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final Companion:Lׅ/lu;

.field public static final DT_DIR:I = 0x4

.field public static final DT_REG:I = 0x8

.field public static final S_IFDIR:I = 0x4000

.field public static final S_IFREG:I = 0x8000


# instance fields
.field public d_name:Ljava/lang/String;

.field public d_type:I

.field public st_mode:I

.field public st_mtime:J

.field public st_size:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/lu;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;->Companion:Lׅ/lu;

    .line 7
    .line 8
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
