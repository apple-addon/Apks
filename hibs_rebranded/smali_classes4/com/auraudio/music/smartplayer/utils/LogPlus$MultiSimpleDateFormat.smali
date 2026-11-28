.class Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/LogPlus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MultiSimpleDateFormat"
.end annotation


# instance fields
.field private yyyyMMdd:Ljava/text/SimpleDateFormat;

.field private yyyyMMddHHmmssSSS:Ljava/text/SimpleDateFormat;


# direct methods
.method public constructor <init>(Ljava/text/SimpleDateFormat;Ljava/text/SimpleDateFormat;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;->yyyyMMdd:Ljava/text/SimpleDateFormat;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;->yyyyMMddHHmmssSSS:Ljava/text/SimpleDateFormat;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;)Ljava/text/SimpleDateFormat;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;->yyyyMMddHHmmssSSS:Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;)Ljava/text/SimpleDateFormat;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/utils/LogPlus$MultiSimpleDateFormat;->yyyyMMdd:Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    return-object p0
.end method
