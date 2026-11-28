.class public final Lcom/apple/android/music/settings/fragment/f;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Lcom/apple/android/music/settings/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/e;Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/f;->b:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/f;->a:Ljava/lang/Long;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final getSecondarySubTitle()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/f;->b:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/f;->a:Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const-wide/16 v3, 0x400

    .line 14
    .line 15
    mul-long/2addr v1, v3

    .line 16
    invoke-static {v0, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/f;->b:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    const v0, 0x7f140488

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
