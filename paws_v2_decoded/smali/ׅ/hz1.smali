.class public final Lׅ/hz1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/hz1;


# instance fields
.field public final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/hz1;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/hz1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/hz1;->B:Lׅ/hz1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-static {}, Lcom/maxmpz/audioplayer/scanner/TagReader;->В()Z

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    const-string v1, "TagReader"

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput v0, p0, Lׅ/hz1;->В:I

    .line 19
    .line 20
    return-void
.end method
