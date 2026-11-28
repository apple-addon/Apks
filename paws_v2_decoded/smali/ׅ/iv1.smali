.class public final Lׅ/iv1;
.super Lׅ/pv1;
.source "_"


# instance fields
.field public final K:Lׅ/g71;

.field public final x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lׅ/g71;)V
    .locals 1

    .line 1
    const v0, 0x7f0d03ea

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, v0}, Lׅ/pv1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/iv1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/iv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 10
    .line 11
    iput-object p3, p0, Lׅ/iv1;->K:Lׅ/g71;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final B(Landroid/net/Uri;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/pv1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 11
    .line 12
    new-instance v2, Lׅ/m;

    .line 13
    .line 14
    const/16 v3, 0x15

    .line 15
    .line 16
    invoke-direct {v2, p0, v0, p1, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
