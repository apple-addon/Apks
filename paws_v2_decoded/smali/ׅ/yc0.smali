.class public final synthetic Lׅ/yc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:J

.field public final synthetic B:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

.field public final synthetic X:J


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yc0;->B:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/yc0;->A:J

    .line 7
    .line 8
    iput-wide p4, p0, Lׅ/yc0;->X:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/yc0;->B:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-wide v2, p0, Lׅ/yc0;->A:J

    .line 13
    .line 14
    invoke-static {v0, v2, v3}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-wide v3, p0, Lׅ/yc0;->X:J

    .line 19
    .line 20
    invoke-static {v0, v3, v4}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x2

    .line 25
    new-array v4, v4, [Ljava/lang/Object;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    aput-object v2, v4, v5

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    aput-object v3, v4, v2

    .line 32
    .line 33
    const v2, 0x7f080313

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method
