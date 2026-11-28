.class public final Lׅ/ev1;
.super Lׅ/pv1;
.source "_"


# instance fields
.field public H:Ljava/lang/String;

.field public K:J

.field public final x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V
    .locals 1

    .line 1
    const v0, 0x7f0d03e8

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, v0}, Lׅ/pv1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/ev1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/ev1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 10
    .line 11
    const-wide/16 p1, -0x1

    .line 12
    .line 13
    iput-wide p1, p0, Lׅ/ev1;->K:J

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final B(Landroid/net/Uri;)V
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lׅ/zu1;->B:Lׅ/zu1;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ev1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lׅ/l20;->getAll()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/pv1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    iget-wide v7, p0, Lׅ/ev1;->K:J

    .line 23
    .line 24
    iget-object v9, p0, Lׅ/ev1;->H:Ljava/lang/String;

    .line 25
    .line 26
    sget-object v1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 27
    .line 28
    new-instance v2, Lׅ/dv1;

    .line 29
    .line 30
    move-object v6, v0

    .line 31
    check-cast v6, Ljava/util/HashMap;

    .line 32
    .line 33
    move-object v3, p0

    .line 34
    move-object v5, p1

    .line 35
    invoke-direct/range {v2 .. v9}, Lׅ/dv1;-><init>(Lׅ/ev1;Landroid/content/Context;Landroid/net/Uri;Ljava/util/HashMap;JLjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
