.class public final Lׅ/ls0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokio/Socket;
.implements Lׅ/mc1;
.implements Lׅ/if0;
.implements Lׅ/r20;
.implements Lׅ/pn1;
.implements Lׅ/a22;


# static fields
.field public static final H:Ljava/lang/Object;

.field public static volatile K:Lׅ/ls0;

.field public static P:Ljava/lang/String;

.field public static y:I

.field public static Р:J


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I

.field public X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ls0;->H:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, Lׅ/ls0;->B:I

    packed-switch p1, :pswitch_data_0

    .line 27
    new-instance p1, Lׅ/ta0;

    .line 28
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance v0, Lׅ/ra0;

    .line 30
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 33
    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 34
    iput-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    return-void

    .line 35
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 36
    const-string p1, ""

    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 37
    new-instance p1, Ljava/lang/StringBuilder;

    const/16 v0, 0x80

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ls0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/ls0;->B:I

    .line 231
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 232
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 233
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 234
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 1

    const/16 v0, 0x1c

    iput v0, p0, Lׅ/ls0;->B:I

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 48
    iput-object p2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V
    .locals 1

    const/16 v0, 0x1a

    iput v0, p0, Lׅ/ls0;->B:I

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 43
    new-array v0, v0, [I

    iput-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 44
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 45
    iput-object p2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;)V
    .locals 5

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ls0;->B:I

    .line 260
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 261
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    if-eqz p1, :cond_b

    .line 262
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_a

    const/4 v1, 0x1

    .line 263
    const-string v2, "android.intent.action.MEDIA_BUTTON"

    if-nez p3, :cond_2

    .line 264
    sget p3, Lׅ/rs0;->B:I

    .line 265
    new-instance p3, Landroid/content/Intent;

    invoke-direct {p3, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 266
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 267
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    .line 268
    invoke-virtual {v3, p3, v0}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object p3

    .line 269
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v3

    if-ne v3, v1, :cond_0

    .line 270
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/content/pm/ResolveInfo;

    .line 271
    new-instance v3, Landroid/content/ComponentName;

    iget-object p3, p3, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object v4, p3, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget-object p3, p3, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    invoke-direct {v3, v4, p3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    move-object p3, v3

    goto :goto_0

    .line 272
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p3

    if-le p3, v1, :cond_1

    .line 273
    const-string p3, "MediaButtonReceiver"

    const-string v3, "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null."

    invoke-static {p3, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    const/4 p3, 0x0

    :goto_0
    if-nez p3, :cond_2

    .line 274
    const-string v3, "MediaSessionCompat"

    const-string v4, "Couldn\'t find a unique registered media button receiver in the given context."

    invoke-static {v3, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    if-eqz p3, :cond_4

    if-nez p4, :cond_4

    .line 275
    new-instance p4, Landroid/content/Intent;

    invoke-direct {p4, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 276
    invoke-virtual {p4, p3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 277
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt p3, v2, :cond_3

    const/high16 p3, 0x2000000

    goto :goto_1

    :cond_3
    const/4 p3, 0x0

    .line 278
    :goto_1
    invoke-static {p1, v0, p4, p3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p4

    .line 279
    :cond_4
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1d

    if-lt p3, v0, :cond_5

    .line 280
    new-instance p3, Lׅ/js0;

    .line 281
    invoke-direct {p3, p1, p2}, Lׅ/fs0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 282
    iput-object p3, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    goto :goto_2

    :cond_5
    const/16 v0, 0x1c

    if-lt p3, v0, :cond_6

    .line 283
    new-instance p3, Lׅ/hs0;

    .line 284
    invoke-direct {p3, p1, p2}, Lׅ/fs0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 285
    iput-object p3, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    goto :goto_2

    :cond_6
    const/16 v0, 0x16

    if-lt p3, v0, :cond_7

    .line 286
    new-instance p3, Lׅ/gs0;

    .line 287
    invoke-direct {p3, p1, p2}, Lׅ/fs0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 288
    iput-object p3, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    goto :goto_2

    .line 289
    :cond_7
    new-instance p3, Lׅ/fs0;

    invoke-direct {p3, p1, p2}, Lׅ/fs0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iput-object p3, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 290
    :goto_2
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p3

    if-eqz p3, :cond_8

    .line 291
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p3

    goto :goto_3

    :cond_8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    :goto_3
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 292
    new-instance p3, Lׅ/cs0;

    .line 293
    invoke-direct {p3}, Lׅ/es0;-><init>()V

    .line 294
    invoke-virtual {p0, p3, p2}, Lׅ/ls0;->R(Lׅ/es0;Landroid/os/Handler;)V

    .line 295
    iget-object p2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast p2, Lׅ/fs0;

    .line 296
    iget-object p2, p2, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 297
    invoke-virtual {p2, p4}, Landroid/media/session/MediaSession;->setMediaButtonReceiver(Landroid/app/PendingIntent;)V

    .line 298
    new-instance p2, Lׅ/ul0;

    .line 299
    iget-object p3, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast p3, Lׅ/fs0;

    .line 300
    iget-object p3, p3, Lׅ/fs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 301
    invoke-direct {p2, p1, p3}, Lׅ/ul0;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 302
    iput-object p2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 303
    sget p2, Lׅ/ls0;->y:I

    if-nez p2, :cond_9

    .line 304
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    const/high16 p2, 0x43a00000    # 320.0f

    .line 305
    invoke-static {v1, p2, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    const/high16 p2, 0x3f000000    # 0.5f

    add-float/2addr p1, p2

    float-to-int p1, p1

    sput p1, Lׅ/ls0;->y:I

    :cond_9
    return-void

    .line 306
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "tag must not be null or empty"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 307
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "context must not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Landroid/preference/Preference;)V
    .locals 1

    const/16 v0, 0x1b

    iput v0, p0, Lׅ/ls0;->B:I

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/cast/CastDevice;Lׅ/tv2;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lׅ/ls0;->B:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "CastDevice parameter cannot be null"

    invoke-static {p1, v0}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/maxmpz/widget/MsgBusSubscriber;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lׅ/ls0;->B:I

    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p4, p0, Lׅ/ls0;->B:I

    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lׅ/lc0;)V
    .locals 1

    const/16 v0, 0x10

    iput v0, p0, Lׅ/ls0;->B:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    const-string v0, "POST"

    iput-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 9
    iput-object p2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lokio/Socket;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, Lׅ/ls0;->B:I

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 25
    invoke-interface {p1}, Lokio/Socket;->getSource()Lokio/Source;

    move-result-object v0

    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    move-result-object v0

    iput-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 26
    invoke-interface {p1}, Lokio/Socket;->getSink()Lokio/Sink;

    move-result-object p1

    invoke-static {p1}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    move-result-object p1

    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/bx0;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/16 v2, 0x14

    iput v2, v0, Lׅ/ls0;->B:I

    .line 53
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 54
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 55
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 56
    iput-object v1, v0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 57
    iget-object v2, v1, Lׅ/bx0;->В:Landroid/content/Context;

    iget-object v3, v1, Lׅ/bx0;->p:Ljava/util/ArrayList;

    iget-object v4, v1, Lׅ/bx0;->А:Ljava/util/ArrayList;

    iget-object v5, v1, Lׅ/bx0;->A:Ljava/util/ArrayList;

    .line 58
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1a

    if-lt v6, v7, :cond_0

    .line 59
    iget-object v8, v1, Lׅ/bx0;->Р:Ljava/lang/String;

    invoke-static {v2, v8}, Lׅ/qf0;->В(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v8

    iput-object v8, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    goto :goto_0

    .line 60
    :cond_0
    new-instance v8, Landroid/app/Notification$Builder;

    invoke-direct {v8, v2}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    iput-object v8, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 61
    :goto_0
    iget-object v8, v1, Lׅ/bx0;->р:Landroid/app/Notification;

    .line 62
    iget-object v9, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v9, Landroid/app/Notification$Builder;

    iget-wide v10, v8, Landroid/app/Notification;->when:J

    invoke-virtual {v9, v10, v11}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->icon:I

    iget v11, v8, Landroid/app/Notification;->iconLevel:I

    .line 63
    invoke-virtual {v9, v10, v11}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v8, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 64
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v8, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    const/4 v11, 0x0

    .line 65
    invoke-virtual {v9, v10, v11}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v8, Landroid/app/Notification;->vibrate:[J

    .line 66
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->ledARGB:I

    iget v12, v8, Landroid/app/Notification;->ledOnMS:I

    iget v13, v8, Landroid/app/Notification;->ledOffMS:I

    .line 67
    invoke-virtual {v9, v10, v12, v13}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->flags:I

    and-int/lit8 v10, v10, 0x2

    const/4 v12, 0x1

    const/4 v13, 0x0

    if-eqz v10, :cond_1

    const/4 v10, 0x1

    goto :goto_1

    :cond_1
    const/4 v10, 0x0

    .line 68
    :goto_1
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->flags:I

    and-int/lit8 v10, v10, 0x8

    if-eqz v10, :cond_2

    const/4 v10, 0x1

    goto :goto_2

    :cond_2
    const/4 v10, 0x0

    .line 69
    :goto_2
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->flags:I

    and-int/lit8 v10, v10, 0x10

    if-eqz v10, :cond_3

    const/4 v10, 0x1

    goto :goto_3

    :cond_3
    const/4 v10, 0x0

    .line 70
    :goto_3
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->defaults:I

    .line 71
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v1, Lׅ/bx0;->х:Ljava/lang/CharSequence;

    .line 72
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v1, Lׅ/bx0;->Х:Ljava/lang/CharSequence;

    .line 73
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v9

    .line 74
    invoke-virtual {v9, v11}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v1, Lׅ/bx0;->X:Landroid/app/PendingIntent;

    .line 75
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v9

    iget-object v10, v8, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 76
    invoke-virtual {v9, v10}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v9

    iget v10, v8, Landroid/app/Notification;->flags:I

    and-int/lit16 v10, v10, 0x80

    if-eqz v10, :cond_4

    const/4 v10, 0x1

    goto :goto_4

    :cond_4
    const/4 v10, 0x0

    .line 77
    :goto_4
    invoke-virtual {v9, v11, v10}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    move-result-object v9

    .line 78
    invoke-virtual {v9, v13}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    move-result-object v9

    .line 79
    invoke-virtual {v9, v13, v13, v13}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    const/16 v9, 0x17

    if-ge v6, v9, :cond_a

    .line 80
    iget-object v2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v2, Landroid/app/Notification$Builder;

    iget-object v10, v1, Lׅ/bx0;->x:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v10, :cond_6

    :cond_5
    move-object v6, v11

    goto :goto_5

    .line 81
    :cond_6
    iget v14, v10, Landroidx/core/graphics/drawable/IconCompat;->В:I

    const/4 v15, -0x1

    if-ne v14, v15, :cond_7

    if-lt v6, v9, :cond_7

    .line 82
    iget-object v6, v10, Landroidx/core/graphics/drawable/IconCompat;->B:Ljava/lang/Object;

    instance-of v10, v6, Landroid/graphics/Bitmap;

    if-eqz v10, :cond_5

    .line 83
    check-cast v6, Landroid/graphics/Bitmap;

    goto :goto_5

    :cond_7
    if-ne v14, v12, :cond_8

    .line 84
    iget-object v6, v10, Landroidx/core/graphics/drawable/IconCompat;->B:Ljava/lang/Object;

    check-cast v6, Landroid/graphics/Bitmap;

    goto :goto_5

    :cond_8
    const/4 v6, 0x5

    if-ne v14, v6, :cond_9

    .line 85
    iget-object v6, v10, Landroidx/core/graphics/drawable/IconCompat;->B:Ljava/lang/Object;

    check-cast v6, Landroid/graphics/Bitmap;

    invoke-static {v6, v12}, Landroidx/core/graphics/drawable/IconCompat;->В(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    move-result-object v6

    .line 86
    :goto_5
    invoke-virtual {v2, v6}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    goto :goto_7

    .line 87
    :cond_9
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "called getBitmap() on "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 88
    :cond_a
    iget-object v6, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v6, Landroid/app/Notification$Builder;

    .line 89
    iget-object v10, v1, Lׅ/bx0;->x:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v10, :cond_b

    move-object v2, v11

    goto :goto_6

    :cond_b
    invoke-virtual {v10, v2}, Landroidx/core/graphics/drawable/IconCompat;->х(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v2

    .line 90
    :goto_6
    invoke-static {v6, v2}, Lׅ/i2;->k(Landroid/app/Notification$Builder;Landroid/graphics/drawable/Icon;)V

    .line 91
    :goto_7
    iget-object v2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v2, Landroid/app/Notification$Builder;

    invoke-virtual {v2, v11}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v2

    .line 92
    invoke-virtual {v2, v13}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    move-result-object v2

    .line 93
    iget v6, v1, Lׅ/bx0;->y:I

    invoke-virtual {v2, v6}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 94
    iget-object v2, v1, Lׅ/bx0;->B:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v10, 0x0

    :goto_8
    const-string v15, "android.support.allowGeneratedReplies"

    const-string v7, ""

    if-ge v10, v6, :cond_17

    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v12, v16

    check-cast v12, Lׅ/xw0;

    const/16 v16, 0x0

    .line 95
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 96
    iget-object v14, v12, Lׅ/xw0;->B:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v14, :cond_c

    .line 97
    iget v14, v12, Lׅ/xw0;->Х:I

    if-eqz v14, :cond_c

    .line 98
    invoke-static {v14, v11, v7}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v7

    iput-object v7, v12, Lׅ/xw0;->B:Landroidx/core/graphics/drawable/IconCompat;

    .line 99
    :cond_c
    iget-object v7, v12, Lׅ/xw0;->B:Landroidx/core/graphics/drawable/IconCompat;

    .line 100
    iget-boolean v14, v12, Lׅ/xw0;->A:Z

    iget-object v11, v12, Lׅ/xw0;->В:Landroid/os/Bundle;

    move-object/from16 v18, v2

    iget-object v2, v12, Lׅ/xw0;->x:Landroid/app/PendingIntent;

    move-object/from16 v19, v4

    iget-object v4, v12, Lׅ/xw0;->X:Ljava/lang/CharSequence;

    if-lt v13, v9, :cond_e

    if-eqz v7, :cond_d

    const/4 v13, 0x0

    .line 101
    invoke-virtual {v7, v13}, Landroidx/core/graphics/drawable/IconCompat;->х(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v7

    goto :goto_9

    :cond_d
    const/4 v7, 0x0

    .line 102
    :goto_9
    invoke-static {v7, v4, v2}, Lׅ/i2;->х(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    move-result-object v2

    goto :goto_b

    :cond_e
    if-eqz v7, :cond_f

    .line 103
    invoke-virtual {v7}, Landroidx/core/graphics/drawable/IconCompat;->А()I

    move-result v7

    goto :goto_a

    :cond_f
    const/4 v7, 0x0

    .line 104
    :goto_a
    new-instance v13, Landroid/app/Notification$Action$Builder;

    invoke-direct {v13, v7, v4, v2}, Landroid/app/Notification$Action$Builder;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    move-object v2, v13

    .line 105
    :goto_b
    iget-object v4, v12, Lׅ/xw0;->А:[Lׅ/ub1;

    if-eqz v4, :cond_11

    .line 106
    array-length v7, v4

    new-array v13, v7, [Landroid/app/RemoteInput;

    .line 107
    array-length v9, v4

    if-gtz v9, :cond_10

    const/4 v4, 0x0

    :goto_c
    if-ge v4, v7, :cond_11

    .line 108
    aget-object v9, v13, v4

    .line 109
    invoke-virtual {v2, v9}, Landroid/app/Notification$Action$Builder;->addRemoteInput(Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_c

    .line 110
    :cond_10
    aget-object v1, v4, v16

    .line 111
    new-instance v1, Landroid/app/RemoteInput$Builder;

    const/16 v17, 0x0

    .line 112
    throw v17

    :cond_11
    if-eqz v11, :cond_12

    .line 113
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4, v11}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_d

    .line 114
    :cond_12
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 115
    :goto_d
    invoke-virtual {v4, v15, v14}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 116
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x18

    if-lt v7, v9, :cond_13

    .line 117
    invoke-static {v2, v14}, Lׅ/kg;->P(Landroid/app/Notification$Action$Builder;Z)V

    .line 118
    :cond_13
    const-string v9, "android.support.action.semanticAction"

    const/4 v11, 0x0

    invoke-virtual {v4, v9, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/16 v9, 0x1c

    if-lt v7, v9, :cond_14

    .line 119
    invoke-static {v2}, Lׅ/jv1;->O(Landroid/app/Notification$Action$Builder;)V

    :cond_14
    const/16 v9, 0x1d

    if-lt v7, v9, :cond_15

    .line 120
    invoke-static {v2}, Lׅ/t8;->Р(Landroid/app/Notification$Action$Builder;)V

    :cond_15
    const/16 v9, 0x1f

    if-lt v7, v9, :cond_16

    .line 121
    invoke-static {v2}, Lׅ/bg0;->B(Landroid/app/Notification$Action$Builder;)V

    .line 122
    :cond_16
    const-string v7, "android.support.action.showsUserInterface"

    .line 123
    iget-boolean v9, v12, Lׅ/xw0;->х:Z

    .line 124
    invoke-virtual {v4, v7, v9}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 125
    invoke-virtual {v2, v4}, Landroid/app/Notification$Action$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 126
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    .line 127
    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object v2

    .line 128
    invoke-virtual {v4, v2}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    move-object/from16 v2, v18

    move-object/from16 v4, v19

    const/16 v7, 0x1a

    const/16 v9, 0x17

    const/4 v11, 0x0

    const/4 v13, 0x0

    goto/16 :goto_8

    :cond_17
    move-object/from16 v19, v4

    .line 129
    iget-object v2, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    if-eqz v2, :cond_18

    .line 130
    iget-object v4, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    check-cast v4, Landroid/os/Bundle;

    invoke-virtual {v4, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 131
    :cond_18
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 132
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    iget-boolean v6, v1, Lׅ/bx0;->у:Z

    invoke-virtual {v4, v6}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 133
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    iget-boolean v6, v1, Lׅ/bx0;->K:Z

    .line 134
    invoke-virtual {v4, v6}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    .line 135
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    const/4 v13, 0x0

    .line 136
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 137
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    .line 138
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setSortKey(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 139
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    const/4 v11, 0x0

    .line 140
    invoke-virtual {v4, v11}, Landroid/app/Notification$Builder;->setGroupSummary(Z)Landroid/app/Notification$Builder;

    .line 141
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    .line 142
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 143
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    .line 144
    invoke-virtual {v4, v11}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 145
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    iget v6, v1, Lׅ/bx0;->H:I

    .line 146
    invoke-virtual {v4, v6}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    .line 147
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    .line 148
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setPublicVersion(Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 149
    iget-object v4, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v4, Landroid/app/Notification$Builder;

    iget-object v6, v8, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v8, v8, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 150
    invoke-virtual {v4, v6, v8}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroid/app/Notification$Builder;

    const/16 v9, 0x1c

    if-ge v2, v9, :cond_1d

    if-nez v19, :cond_19

    const/4 v2, 0x0

    goto :goto_e

    .line 151
    :cond_19
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual/range {v19 .. v19}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 152
    invoke-virtual/range {v19 .. v19}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_1c

    :goto_e
    if-nez v2, :cond_1a

    goto :goto_f

    :cond_1a
    if-nez v3, :cond_1b

    move-object v3, v2

    goto :goto_f

    .line 153
    :cond_1b
    new-instance v4, Lׅ/i9;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    add-int/2addr v8, v6

    invoke-direct {v4, v8}, Lׅ/i9;-><init>(I)V

    .line 154
    invoke-virtual {v4, v2}, Lׅ/i9;->addAll(Ljava/util/Collection;)Z

    .line 155
    invoke-virtual {v4, v3}, Lׅ/i9;->addAll(Ljava/util/Collection;)Z

    .line 156
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_f

    .line 157
    :cond_1c
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 158
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    new-instance v1, Ljava/lang/ClassCastException;

    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    throw v1

    :cond_1d
    :goto_f
    if-eqz v3, :cond_1e

    .line 160
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1e

    .line 161
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v4, 0x0

    :goto_10
    if-ge v4, v2, :cond_1e

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v4, v4, 0x1

    check-cast v6, Ljava/lang/String;

    .line 162
    iget-object v8, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v8, Landroid/app/Notification$Builder;

    .line 163
    invoke-virtual {v8, v6}, Landroid/app/Notification$Builder;->addPerson(Ljava/lang/String;)Landroid/app/Notification$Builder;

    goto :goto_10

    .line 164
    :cond_1e
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_28

    .line 165
    iget-object v2, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    if-nez v2, :cond_1f

    .line 166
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    .line 167
    :cond_1f
    iget-object v2, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    .line 168
    const-string v3, "android.car.EXTENSIONS"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    if-nez v2, :cond_20

    .line 169
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 170
    :cond_20
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 171
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    const/4 v8, 0x0

    .line 172
    :goto_11
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-ge v8, v9, :cond_26

    .line 173
    invoke-static {v8}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v9

    .line 174
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lׅ/xw0;

    .line 175
    new-instance v11, Landroid/os/Bundle;

    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 176
    iget-object v12, v10, Lׅ/xw0;->B:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v12, :cond_21

    .line 177
    iget v12, v10, Lׅ/xw0;->Х:I

    if-eqz v12, :cond_21

    const/4 v13, 0x0

    .line 178
    invoke-static {v12, v13, v7}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v12

    iput-object v12, v10, Lׅ/xw0;->B:Landroidx/core/graphics/drawable/IconCompat;

    .line 179
    :cond_21
    iget-object v12, v10, Lׅ/xw0;->B:Landroidx/core/graphics/drawable/IconCompat;

    .line 180
    iget-object v13, v10, Lׅ/xw0;->В:Landroid/os/Bundle;

    if-eqz v12, :cond_22

    .line 181
    invoke-virtual {v12}, Landroidx/core/graphics/drawable/IconCompat;->А()I

    move-result v12

    goto :goto_12

    :cond_22
    const/4 v12, 0x0

    :goto_12
    const-string v14, "icon"

    invoke-virtual {v11, v14, v12}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 182
    const-string v12, "title"

    .line 183
    iget-object v14, v10, Lׅ/xw0;->X:Ljava/lang/CharSequence;

    .line 184
    invoke-virtual {v11, v12, v14}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 185
    const-string v12, "actionIntent"

    .line 186
    iget-object v14, v10, Lׅ/xw0;->x:Landroid/app/PendingIntent;

    .line 187
    invoke-virtual {v11, v12, v14}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    if-eqz v13, :cond_23

    .line 188
    new-instance v12, Landroid/os/Bundle;

    invoke-direct {v12, v13}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_13

    .line 189
    :cond_23
    new-instance v12, Landroid/os/Bundle;

    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 190
    :goto_13
    iget-boolean v13, v10, Lׅ/xw0;->A:Z

    .line 191
    invoke-virtual {v12, v15, v13}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 192
    const-string v13, "extras"

    invoke-virtual {v11, v13, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 193
    iget-object v12, v10, Lׅ/xw0;->А:[Lׅ/ub1;

    if-nez v12, :cond_24

    const/4 v13, 0x0

    goto :goto_14

    .line 194
    :cond_24
    array-length v13, v12

    new-array v13, v13, [Landroid/os/Bundle;

    .line 195
    array-length v14, v12

    if-gtz v14, :cond_25

    .line 196
    :goto_14
    const-string v12, "remoteInputs"

    invoke-virtual {v11, v12, v13}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 197
    const-string v12, "showsUserInterface"

    .line 198
    iget-boolean v10, v10, Lׅ/xw0;->х:Z

    .line 199
    invoke-virtual {v11, v12, v10}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 200
    const-string v10, "semanticAction"

    const/4 v13, 0x0

    invoke-virtual {v11, v10, v13}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 201
    invoke-virtual {v6, v9, v11}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_11

    :cond_25
    const/4 v13, 0x0

    .line 202
    aget-object v1, v12, v13

    .line 203
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const/16 v17, 0x0

    .line 204
    throw v17

    .line 205
    :cond_26
    const-string v5, "invisible_actions"

    invoke-virtual {v2, v5, v6}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 206
    invoke-virtual {v4, v5, v6}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 207
    iget-object v5, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    if-nez v5, :cond_27

    .line 208
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    iput-object v5, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    .line 209
    :cond_27
    iget-object v5, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    .line 210
    invoke-virtual {v5, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 211
    iget-object v2, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    check-cast v2, Landroid/os/Bundle;

    invoke-virtual {v2, v3, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 212
    :cond_28
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v9, 0x18

    if-lt v2, v9, :cond_29

    .line 213
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-object v4, v1, Lׅ/bx0;->Н:Landroid/os/Bundle;

    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 214
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, Lׅ/kg;->р(Landroid/app/Notification$Builder;)V

    :cond_29
    const/16 v3, 0x1a

    if-lt v2, v3, :cond_2a

    .line 215
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, Lׅ/qf0;->Н(Landroid/app/Notification$Builder;)V

    .line 216
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, Lׅ/qf0;->о(Landroid/app/Notification$Builder;)V

    .line 217
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, Lׅ/qf0;->o(Landroid/app/Notification$Builder;)V

    .line 218
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, Lׅ/qf0;->C(Landroid/app/Notification$Builder;)V

    .line 219
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    invoke-static {v3}, Lׅ/qf0;->р(Landroid/app/Notification$Builder;)V

    .line 220
    iget-object v3, v1, Lׅ/bx0;->Р:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_2a

    .line 221
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    const/4 v13, 0x0

    invoke-virtual {v3, v13}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    move-result-object v3

    const/4 v11, 0x0

    .line 222
    invoke-virtual {v3, v11}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v3

    .line 223
    invoke-virtual {v3, v11, v11, v11}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v3

    .line 224
    invoke-virtual {v3, v13}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    :cond_2a
    const/16 v9, 0x1c

    if-lt v2, v9, :cond_2b

    .line 225
    invoke-virtual/range {v19 .. v19}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_2c

    :cond_2b
    const/16 v9, 0x1d

    goto :goto_15

    :cond_2c
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 226
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 227
    new-instance v1, Ljava/lang/ClassCastException;

    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    throw v1

    :goto_15
    if-lt v2, v9, :cond_2d

    .line 228
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v3, Landroid/app/Notification$Builder;

    iget-boolean v1, v1, Lׅ/bx0;->P:Z

    invoke-static {v3, v1}, Lׅ/t8;->Н(Landroid/app/Notification$Builder;Z)V

    .line 229
    iget-object v1, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v1, Landroid/app/Notification$Builder;

    invoke-static {v1}, Lׅ/t8;->H(Landroid/app/Notification$Builder;)V

    :cond_2d
    const/16 v1, 0x24

    if-lt v2, v1, :cond_2e

    .line 230
    iget-object v1, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    check-cast v1, Landroid/app/Notification$Builder;

    invoke-static {v1}, Lׅ/p1;->х(Landroid/app/Notification$Builder;)V

    :cond_2e
    return-void
.end method

.method public constructor <init>(Lׅ/j22;Lׅ/ev0;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, Lׅ/ls0;->B:I

    const-string v0, "tracer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "limits"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 12
    iget-object p1, p1, Lׅ/j22;->y:Lׅ/ka1;

    .line 13
    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 14
    new-instance p1, Lׅ/um;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p2, p1, Lׅ/um;->В:Lׅ/ev0;

    .line 17
    new-instance p2, Lׅ/um;

    .line 18
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 19
    iget-object p1, p1, Lׅ/um;->В:Lׅ/ev0;

    .line 20
    iput-object p1, p2, Lׅ/um;->В:Lׅ/ev0;

    .line 21
    iput-object p2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/p01;Lׅ/sa0;Lׅ/rr;Ljava/util/Set;)V
    .locals 7

    const/16 v0, 0xd

    iput v0, p0, Lׅ/ls0;->B:I

    .line 235
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 236
    iput-object p2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 237
    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 238
    iput-object p3, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 239
    invoke-interface {p4}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    .line 240
    :cond_0
    invoke-interface {p4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [I

    .line 241
    new-instance v1, Ljava/lang/String;

    const/4 p3, 0x0

    array-length p4, p2

    invoke-direct {v1, p2, p3, p4}, Ljava/lang/String;-><init>([III)V

    .line 242
    new-instance v6, Lׅ/uy;

    const/4 p2, 0x0

    invoke-direct {v6, v1, p2}, Lׅ/uy;-><init>(Ljava/lang/String;I)V

    .line 243
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x1

    const/4 v2, 0x0

    move-object v0, p0

    invoke-virtual/range {v0 .. v6}, Lׅ/ls0;->F(Ljava/lang/CharSequence;IIIZLׅ/ty;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public constructor <init>(Lׅ/q80;Lׅ/ls0;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, Lׅ/ls0;->B:I

    .line 308
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 309
    iput-object p2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/ra1;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, Lׅ/ls0;->B:I

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 40
    new-instance p1, Lׅ/j41;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lׅ/j41;-><init>(I)V

    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 41
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/v00;)V
    .locals 13

    const/16 v0, 0xe

    iput v0, p0, Lׅ/ls0;->B:I

    .line 246
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 247
    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 248
    new-instance v1, Lׅ/t00;

    .line 249
    iget-object v0, p1, Lׅ/v00;->A:Lׅ/x00;

    .line 250
    invoke-interface {v0}, Lׅ/x00;->Х()Lokio/Socket;

    move-result-object v2

    invoke-interface {v2}, Lokio/Socket;->getSink()Lokio/Sink;

    move-result-object v3

    const-wide/16 v4, -0x1

    const/4 v6, 0x1

    move-object v2, p1

    .line 251
    invoke-direct/range {v1 .. v6}, Lׅ/t00;-><init>(Lׅ/v00;Lokio/Sink;JZ)V

    iput-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 252
    new-instance v7, Lׅ/u00;

    .line 253
    invoke-interface {v0}, Lׅ/x00;->Х()Lokio/Socket;

    move-result-object p1

    invoke-interface {p1}, Lokio/Socket;->getSource()Lokio/Source;

    move-result-object v9

    const-wide/16 v10, -0x1

    const/4 v12, 0x1

    move-object v8, v2

    .line 254
    invoke-direct/range {v7 .. v12}, Lׅ/u00;-><init>(Lׅ/v00;Lokio/Source;JZ)V

    iput-object v7, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/v61;)V
    .locals 1

    const/16 v0, 0x1d

    iput v0, p0, Lׅ/ls0;->B:I

    .line 244
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 245
    new-instance p1, Landroid/graphics/PointF;

    invoke-direct {p1}, Landroid/graphics/PointF;-><init>()V

    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/z4;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/ls0;->B:I

    .line 255
    iput v0, p0, Lׅ/ls0;->B:I

    .line 256
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 257
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 258
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object p1

    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 259
    new-instance p1, Lׅ/p5;

    const/4 v0, 0x0

    invoke-direct {p1, v0, p0}, Lׅ/p5;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/Н;)V
    .locals 1

    const/16 v0, 0x13

    iput v0, p0, Lׅ/ls0;->B:I

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 50
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 51
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 52
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    return-void
.end method

.method public static E(Landroid/content/Context;Landroid/util/AttributeSet;[II)Lׅ/ls0;
    .locals 2

    .line 1
    new-instance v0, Lׅ/ls0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, p3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-direct {v0, p0, p1}, Lׅ/ls0;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static G(Lׅ/ls0;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    move-object v0, p0

    .line 10
    move-object v1, p2

    .line 11
    move-object v2, p3

    .line 12
    move-object v3, p5

    .line 13
    move-object v4, p6

    .line 14
    move-object v5, p7

    .line 15
    invoke-virtual/range {v0 .. v5}, Lׅ/ls0;->р([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    iget-object p0, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 20
    .line 21
    move-object p2, p0

    .line 22
    check-cast p2, Lׅ/pi0;

    .line 23
    .line 24
    iget-object p0, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p0}, Landroid/database/sqlite/SQLiteDatabase;->findEditTable(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p5

    .line 32
    const/4 p6, 0x0

    .line 33
    invoke-virtual/range {p1 .. p6}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static W(Landroid/view/View;Z)V
    .locals 1

    .line 1
    check-cast p0, Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    const v0, 0x7f0d0020

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/16 p1, 0x8

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static Z(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {p0}, Lׅ/ls0;->g(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/os/BaseBundle;->isEmpty()Z
    :try_end_0
    .catch Landroid/os/BadParcelableException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-object p0

    .line 12
    :catch_0
    const-string p0, "MediaSessionCompat"

    .line 13
    .line 14
    const-string v1, "Could not unparcel the data."

    .line 15
    .line 16
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static b0(Landroid/view/View;Landroid/view/ViewGroup;)Lcom/maxmpz/widget/base/FastLayout;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "layout_inflater"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/LayoutInflater;

    .line 12
    .line 13
    const v1, 0x7f040137

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {p1, v0, v2, v1, v2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {p0, v2, v0, v2, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    return-object p1
.end method

.method public static g(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const-class v0, Lׅ/ls0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public static h(Ljava/util/List;I[I)Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;
    .locals 5

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_2

    .line 8
    .line 9
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 14
    .line 15
    instance-of v4, v3, Lcom/maxmpz/audioplayer/plugin/SkinCategoryOptions;

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/SkinCategoryOptions;

    .line 20
    .line 21
    iget-object v3, v3, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {v3, p1, p2}, Lׅ/ls0;->h(Ljava/util/List;I[I)Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    return-object v3

    .line 30
    :cond_0
    instance-of v4, v3, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    aget v4, p2, v1

    .line 35
    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 37
    .line 38
    aput v4, p2, v1

    .line 39
    .line 40
    if-ne v4, p1, :cond_1

    .line 41
    .line 42
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 43
    .line 44
    return-object v3

    .line 45
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 p0, 0x0

    .line 49
    return-object p0
.end method

.method public static q(Landroid/content/Context;)Lׅ/ls0;
    .locals 2

    .line 1
    sget-object v0, Lׅ/ls0;->K:Lׅ/ls0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lׅ/ls0;->H:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lׅ/ls0;->K:Lׅ/ls0;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lׅ/ls0;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lׅ/ls0;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lׅ/ls0;->K:Lׅ/ls0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p0

    .line 26
    :cond_1
    :goto_2
    sget-object p0, Lׅ/ls0;->K:Lׅ/ls0;

    .line 27
    .line 28
    return-object p0
.end method

.method public static с(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getMetaState()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Landroid/view/KeyEvent;->metaStateHasNoModifiers(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-static {p0}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p0}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, -0x1

    .line 22
    if-eq p1, v2, :cond_6

    .line 23
    .line 24
    if-eq v1, v2, :cond_6

    .line 25
    .line 26
    if-eq p1, v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const-class v2, Lׅ/j42;

    .line 30
    .line 31
    invoke-interface {p0, p1, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, [Lׅ/j42;

    .line 36
    .line 37
    if-eqz v1, :cond_6

    .line 38
    .line 39
    array-length v2, v1

    .line 40
    if-lez v2, :cond_6

    .line 41
    .line 42
    array-length v2, v1

    .line 43
    const/4 v3, 0x0

    .line 44
    :goto_0
    if-ge v3, v2, :cond_6

    .line 45
    .line 46
    aget-object v4, v1, v3

    .line 47
    .line 48
    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    if-eq v5, p1, :cond_4

    .line 59
    .line 60
    :cond_2
    if-nez p2, :cond_3

    .line 61
    .line 62
    if-eq v4, p1, :cond_4

    .line 63
    .line 64
    :cond_3
    if-le p1, v5, :cond_5

    .line 65
    .line 66
    if-ge p1, v4, :cond_5

    .line 67
    .line 68
    :cond_4
    invoke-interface {p0, v5, v4}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x1

    .line 72
    return p0

    .line 73
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_6
    :goto_1
    return v0
.end method


# virtual methods
.method public A()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/Uri;

    .line 4
    .line 5
    return-object v0
.end method

.method public C(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/preference/PreferenceGroup;ZZLjava/lang/String;)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v8, p3

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v9, v0

    .line 8
    check-cast v9, Landroid/content/Context;

    .line 9
    .line 10
    move-object/from16 v0, p2

    .line 11
    .line 12
    iget-object v10, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 13
    .line 14
    iget-object v0, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v11, v0

    .line 17
    check-cast v11, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 18
    .line 19
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_15

    .line 24
    .line 25
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v12

    .line 29
    const/4 v13, 0x0

    .line 30
    const/4 v0, 0x0

    .line 31
    :goto_0
    if-ge v0, v12, :cond_15

    .line 32
    .line 33
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    add-int/lit8 v14, v0, 0x1

    .line 38
    .line 39
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 40
    .line 41
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    move-object v4, v2

    .line 47
    check-cast v4, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 48
    .line 49
    new-instance v5, Lcom/maxmpz/audioplayer/preference/RedirectPreference;

    .line 50
    .line 51
    invoke-direct {v5, v9, v3}, Lcom/maxmpz/audioplayer/preference/RedirectPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v5, v0}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v5, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v6, "_page"

    .line 67
    .line 68
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget v6, v4, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->K:I

    .line 72
    .line 73
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v5, v0}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-nez v0, :cond_0

    .line 90
    .line 91
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v5, v0}, Lcom/maxmpz/audioplayer/preference/RedirectPreference;->setDependencyRaw(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_0
    invoke-virtual {v5, v13}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v9}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iget v2, v4, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->Н:I

    .line 104
    .line 105
    const-string v6, ""

    .line 106
    .line 107
    if-eqz v2, :cond_1

    .line 108
    .line 109
    :try_start_0
    iget-object v7, v11, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->b:Landroid/content/pm/ApplicationInfo;

    .line 110
    .line 111
    iget-object v15, v7, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v0, v15, v2, v7}, Landroid/content/pm/PackageManager;->getDrawable(Ljava/lang/String;ILandroid/content/pm/ApplicationInfo;)Landroid/graphics/drawable/Drawable;

    .line 114
    .line 115
    .line 116
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    goto :goto_1

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    const-string v2, "SkinPageOptions"

    .line 120
    .line 121
    invoke-static {v2, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 122
    .line 123
    .line 124
    :cond_1
    :goto_1
    invoke-virtual {v5, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 125
    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-static/range {p6 .. p6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_2

    .line 137
    .line 138
    move-object/from16 v7, p6

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_2
    const-string v2, "/"

    .line 142
    .line 143
    move-object/from16 v7, p6

    .line 144
    .line 145
    invoke-static {v7, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    :goto_2
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    iget v2, v4, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->K:I

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v2, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v3, "ui_theme_opts?theme_pak="

    .line 164
    .line 165
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget-object v3, v11, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v3, "&theme_id="

    .line 174
    .line 175
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget v3, v11, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 179
    .line 180
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v3, "&theme_page_path="

    .line 184
    .line 185
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v5, v0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v8, v5}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 199
    .line 200
    .line 201
    move-object/from16 v1, p1

    .line 202
    .line 203
    move/from16 v5, p4

    .line 204
    .line 205
    move/from16 v6, p5

    .line 206
    .line 207
    :goto_3
    const/4 v3, 0x0

    .line 208
    goto/16 :goto_8

    .line 209
    .line 210
    :cond_3
    move-object/from16 v7, p6

    .line 211
    .line 212
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinCategoryOptions;

    .line 213
    .line 214
    if-eqz v0, :cond_4

    .line 215
    .line 216
    new-instance v4, Landroid/preference/PreferenceCategory;

    .line 217
    .line 218
    invoke-direct {v4, v9}, Landroid/preference/PreferenceCategory;-><init>(Landroid/content/Context;)V

    .line 219
    .line 220
    .line 221
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v4, v0}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v8, v4}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 227
    .line 228
    .line 229
    move-object v3, v2

    .line 230
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/SkinCategoryOptions;

    .line 231
    .line 232
    move-object/from16 v2, p1

    .line 233
    .line 234
    move/from16 v5, p4

    .line 235
    .line 236
    move/from16 v6, p5

    .line 237
    .line 238
    invoke-virtual/range {v1 .. v7}, Lׅ/ls0;->C(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/preference/PreferenceGroup;ZZLjava/lang/String;)V

    .line 239
    .line 240
    .line 241
    move-object v1, v2

    .line 242
    goto :goto_3

    .line 243
    :cond_4
    move-object/from16 v1, p1

    .line 244
    .line 245
    move/from16 v5, p4

    .line 246
    .line 247
    move/from16 v6, p5

    .line 248
    .line 249
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;

    .line 250
    .line 251
    if-eqz v0, :cond_c

    .line 252
    .line 253
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;

    .line 254
    .line 255
    new-instance v15, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 256
    .line 257
    invoke-direct {v15, v9, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v15, v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIndent(Z)V

    .line 261
    .line 262
    .line 263
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->Н:Ljava/lang/String;

    .line 264
    .line 265
    iget-object v4, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->р:Ljava/lang/String;

    .line 266
    .line 267
    iget-object v13, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->H:Ljava/lang/String;

    .line 268
    .line 269
    iget-object v3, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->p:Ljava/lang/String;

    .line 270
    .line 271
    iget-object v7, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->Р:Ljava/lang/String;

    .line 272
    .line 273
    move-object/from16 v18, v0

    .line 274
    .line 275
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->О:Ljava/lang/String;

    .line 276
    .line 277
    move-object/from16 v23, v0

    .line 278
    .line 279
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->P:Ljava/lang/String;

    .line 280
    .line 281
    move-object/from16 v24, v0

    .line 282
    .line 283
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->O:Ljava/lang/String;

    .line 284
    .line 285
    const/16 v16, 0x1

    .line 286
    .line 287
    const/16 v17, 0x1

    .line 288
    .line 289
    move-object/from16 v25, v0

    .line 290
    .line 291
    move-object/from16 v21, v3

    .line 292
    .line 293
    move-object/from16 v19, v4

    .line 294
    .line 295
    move-object/from16 v22, v7

    .line 296
    .line 297
    move-object/from16 v20, v13

    .line 298
    .line 299
    invoke-virtual/range {v15 .. v25}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines(ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 303
    .line 304
    if-eqz v0, :cond_8

    .line 305
    .line 306
    iget v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 307
    .line 308
    const/4 v3, 0x1

    .line 309
    if-ne v0, v3, :cond_5

    .line 310
    .line 311
    const/4 v4, 0x0

    .line 312
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconTint(Landroid/content/res/ColorStateList;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v15, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 316
    .line 317
    .line 318
    const/4 v3, 0x0

    .line 319
    goto :goto_5

    .line 320
    :cond_5
    const/4 v4, 0x0

    .line 321
    if-nez v0, :cond_6

    .line 322
    .line 323
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconTint(Landroid/content/res/ColorStateList;)V

    .line 324
    .line 325
    .line 326
    const/4 v3, 0x0

    .line 327
    invoke-virtual {v15, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 328
    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_6
    const/4 v3, 0x0

    .line 332
    invoke-virtual {v15, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 333
    .line 334
    .line 335
    iget v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 336
    .line 337
    if-nez v0, :cond_7

    .line 338
    .line 339
    move-object v0, v4

    .line 340
    goto :goto_4

    .line 341
    :cond_7
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    :goto_4
    invoke-virtual {v15, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconTint(Landroid/content/res/ColorStateList;)V

    .line 346
    .line 347
    .line 348
    :goto_5
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 349
    .line 350
    iget-object v4, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 351
    .line 352
    invoke-virtual {v0, v4, v11}, Lׅ/yq0;->В(Ljava/lang/String;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/graphics/drawable/Drawable;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v15, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 357
    .line 358
    .line 359
    goto :goto_6

    .line 360
    :cond_8
    const/4 v3, 0x0

    .line 361
    :goto_6
    iget v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->К:I

    .line 362
    .line 363
    const/4 v4, 0x1

    .line 364
    if-eq v0, v4, :cond_a

    .line 365
    .line 366
    const/4 v7, 0x2

    .line 367
    if-eq v0, v7, :cond_9

    .line 368
    .line 369
    goto :goto_7

    .line 370
    :cond_9
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setZeroBottomPad(Z)V

    .line 371
    .line 372
    .line 373
    goto :goto_7

    .line 374
    :cond_a
    const/4 v7, 0x2

    .line 375
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setZeroTopPad(Z)V

    .line 376
    .line 377
    .line 378
    :goto_7
    iget v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinMsg;->K:I

    .line 379
    .line 380
    if-ne v0, v4, :cond_b

    .line 381
    .line 382
    invoke-virtual {v15, v7}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlignedTop(I)V

    .line 383
    .line 384
    .line 385
    :cond_b
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlignedHorCenter(Z)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v8, v15}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 389
    .line 390
    .line 391
    goto :goto_8

    .line 392
    :cond_c
    const/4 v3, 0x0

    .line 393
    if-eqz v2, :cond_e

    .line 394
    .line 395
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 396
    .line 397
    if-eqz v0, :cond_e

    .line 398
    .line 399
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 400
    .line 401
    if-eqz v0, :cond_d

    .line 402
    .line 403
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 404
    .line 405
    new-instance v0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;

    .line 406
    .line 407
    invoke-direct {v0, v9}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;-><init>(Landroid/content/Context;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, v1, v11, v2}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v0, v5}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->setIndent(Z)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v0, v6}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->setShowOwnDivider(Z)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v8, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 420
    .line 421
    .line 422
    goto :goto_8

    .line 423
    :cond_d
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 424
    .line 425
    if-eqz v0, :cond_14

    .line 426
    .line 427
    move-object v0, v2

    .line 428
    check-cast v0, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 429
    .line 430
    iget-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 431
    .line 432
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 433
    .line 434
    .line 435
    move-result v4

    .line 436
    if-nez v4, :cond_f

    .line 437
    .line 438
    :cond_e
    :goto_8
    move-object/from16 v1, p0

    .line 439
    .line 440
    move v0, v14

    .line 441
    const/4 v13, 0x0

    .line 442
    goto/16 :goto_0

    .line 443
    .line 444
    :cond_f
    iget-object v2, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 445
    .line 446
    iget v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->О:I

    .line 447
    .line 448
    invoke-virtual {v1, v2, v4}, Lׅ/l20;->getInt(Ljava/lang/String;I)I

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    iget v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->p:I

    .line 453
    .line 454
    if-eqz v4, :cond_13

    .line 455
    .line 456
    const/4 v7, 0x1

    .line 457
    if-eq v4, v7, :cond_12

    .line 458
    .line 459
    const/4 v7, 0x2

    .line 460
    if-eq v4, v7, :cond_11

    .line 461
    .line 462
    const/4 v7, 0x3

    .line 463
    if-eq v4, v7, :cond_10

    .line 464
    .line 465
    goto :goto_a

    .line 466
    :cond_10
    new-instance v4, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;

    .line 467
    .line 468
    invoke-direct {v4, v9}, Lcom/maxmpz/audioplayer/preference/SkinSelectableMultiSwitchOptionPreference;-><init>(Landroid/content/Context;)V

    .line 469
    .line 470
    .line 471
    goto :goto_9

    .line 472
    :cond_11
    new-instance v4, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;

    .line 473
    .line 474
    invoke-direct {v4, v9}, Lcom/maxmpz/audioplayer/preference/SkinSelectableSeekbarOptionPreference;-><init>(Landroid/content/Context;)V

    .line 475
    .line 476
    .line 477
    goto :goto_9

    .line 478
    :cond_12
    new-instance v4, Lcom/maxmpz/audioplayer/preference/SkinSelectablePopupOptionPreference;

    .line 479
    .line 480
    invoke-direct {v4, v9}, Lcom/maxmpz/audioplayer/preference/SkinSelectablePopupOptionPreference;-><init>(Landroid/content/Context;)V

    .line 481
    .line 482
    .line 483
    goto :goto_9

    .line 484
    :cond_13
    new-instance v4, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;

    .line 485
    .line 486
    invoke-direct {v4, v9}, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;-><init>(Landroid/content/Context;)V

    .line 487
    .line 488
    .line 489
    :goto_9
    invoke-interface {v4, v1, v11, v0, v2}, Lׅ/bv1;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V

    .line 490
    .line 491
    .line 492
    invoke-interface {v4, v5}, Lׅ/bv1;->setIndent(Z)V

    .line 493
    .line 494
    .line 495
    invoke-interface {v4, v6}, Lׅ/bv1;->setShowOwnDivider(Z)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v8, v4}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 499
    .line 500
    .line 501
    goto :goto_8

    .line 502
    :cond_14
    new-instance v0, Lcom/maxmpz/audioplayer/preference/SkinSwitchOptionPreference;

    .line 503
    .line 504
    invoke-direct {v0, v9}, Lcom/maxmpz/audioplayer/preference/SkinSwitchOptionPreference;-><init>(Landroid/content/Context;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0, v1, v11, v2}, Lcom/maxmpz/audioplayer/preference/SkinSwitchOptionPreference;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinOption;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v0, v5}, Lcom/maxmpz/audioplayer/preference/SkinSwitchOptionPreference;->setIndent(Z)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v0, v6}, Lcom/maxmpz/audioplayer/preference/SkinSwitchOptionPreference;->setShowOwnDivider(Z)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v8, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 517
    .line 518
    .line 519
    goto :goto_8

    .line 520
    :cond_15
    :goto_a
    return-void
.end method

.method public D()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/preference/Preference;

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/ls0;->С()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v1, :cond_4

    .line 18
    .line 19
    const-string v2, "http:"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x1

    .line 26
    if-nez v2, :cond_3

    .line 27
    .line 28
    const-string v2, "https://"

    .line 29
    .line 30
    invoke-static {v1, v2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v2, v1}, Lcom/maxmpz/widget/app/В;->Х(Landroid/content/Context;Landroid/net/Uri;)Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/preference/Preference;->peekExtras()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    invoke-virtual {v2}, Landroid/os/BaseBundle;->size()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-lez v4, :cond_2

    .line 62
    .line 63
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    move-object v10, v2

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    move-object v10, v1

    .line 69
    :goto_0
    const-string v1, "no_backstack"

    .line 70
    .line 71
    invoke-virtual {v10, v1, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const v1, 0x7f0d015c

    .line 79
    .line 80
    .line 81
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    const v7, 0x7f0d003e

    .line 88
    .line 89
    .line 90
    move-object v6, p0

    .line 91
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    :goto_1
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    new-instance v2, Landroid/content/Intent;

    .line 100
    .line 101
    const-string v4, "android.intent.action.VIEW"

    .line 102
    .line 103
    invoke-direct {v2, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string v4, "confirm"

    .line 107
    .line 108
    invoke-virtual {v2, v4, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v2, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    :goto_2
    return-void
.end method

.method public F(Ljava/lang/CharSequence;IIIZLׅ/ty;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    new-instance v5, Lׅ/vy;

    .line 12
    .line 13
    iget-object v6, v0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v6, Lׅ/p01;

    .line 16
    .line 17
    iget-object v6, v6, Lׅ/p01;->x:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v6, Lׅ/nt0;

    .line 20
    .line 21
    invoke-direct {v5, v6}, Lׅ/vy;-><init>(Lׅ/nt0;)V

    .line 22
    .line 23
    .line 24
    invoke-static/range {p1 .. p2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x1

    .line 30
    move/from16 v7, p2

    .line 31
    .line 32
    move v9, v6

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x1

    .line 35
    move v6, v7

    .line 36
    :goto_0
    const/4 v12, 0x2

    .line 37
    if-ge v6, v2, :cond_f

    .line 38
    .line 39
    if-ge v10, v3, :cond_f

    .line 40
    .line 41
    if-eqz v11, :cond_f

    .line 42
    .line 43
    iget-object v13, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v13, Lׅ/nt0;

    .line 46
    .line 47
    iget-object v13, v13, Lׅ/nt0;->В:Landroid/util/SparseArray;

    .line 48
    .line 49
    if-nez v13, :cond_0

    .line 50
    .line 51
    const/4 v13, 0x0

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-virtual {v13, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v13

    .line 57
    check-cast v13, Lׅ/nt0;

    .line 58
    .line 59
    :goto_1
    iget v14, v5, Lׅ/vy;->В:I

    .line 60
    .line 61
    const/4 v15, 0x3

    .line 62
    if-eq v14, v12, :cond_2

    .line 63
    .line 64
    if-nez v13, :cond_1

    .line 65
    .line 66
    invoke-virtual {v5}, Lׅ/vy;->B()V

    .line 67
    .line 68
    .line 69
    :goto_2
    const/4 v13, 0x1

    .line 70
    goto :goto_5

    .line 71
    :cond_1
    iput v12, v5, Lׅ/vy;->В:I

    .line 72
    .line 73
    iput-object v13, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 74
    .line 75
    iput v8, v5, Lׅ/vy;->А:I

    .line 76
    .line 77
    :goto_3
    const/4 v13, 0x2

    .line 78
    goto :goto_5

    .line 79
    :cond_2
    if-eqz v13, :cond_3

    .line 80
    .line 81
    iput-object v13, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 82
    .line 83
    iget v13, v5, Lׅ/vy;->А:I

    .line 84
    .line 85
    add-int/2addr v13, v8

    .line 86
    iput v13, v5, Lׅ/vy;->А:I

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_3
    const v13, 0xfe0e

    .line 90
    .line 91
    .line 92
    if-ne v9, v13, :cond_4

    .line 93
    .line 94
    invoke-virtual {v5}, Lׅ/vy;->B()V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    const v13, 0xfe0f

    .line 99
    .line 100
    .line 101
    if-ne v9, v13, :cond_5

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    iget-object v13, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v13, Lׅ/nt0;

    .line 107
    .line 108
    iget-object v14, v13, Lׅ/nt0;->B:Lׅ/i42;

    .line 109
    .line 110
    if-eqz v14, :cond_8

    .line 111
    .line 112
    iget v14, v5, Lׅ/vy;->А:I

    .line 113
    .line 114
    if-ne v14, v8, :cond_7

    .line 115
    .line 116
    invoke-virtual {v5}, Lׅ/vy;->А()Z

    .line 117
    .line 118
    .line 119
    move-result v13

    .line 120
    if-eqz v13, :cond_6

    .line 121
    .line 122
    iget-object v13, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v13, Lׅ/nt0;

    .line 125
    .line 126
    iput-object v13, v5, Lׅ/vy;->Х:Ljava/lang/Object;

    .line 127
    .line 128
    invoke-virtual {v5}, Lׅ/vy;->B()V

    .line 129
    .line 130
    .line 131
    :goto_4
    const/4 v13, 0x3

    .line 132
    goto :goto_5

    .line 133
    :cond_6
    invoke-virtual {v5}, Lׅ/vy;->B()V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_7
    iput-object v13, v5, Lׅ/vy;->Х:Ljava/lang/Object;

    .line 138
    .line 139
    invoke-virtual {v5}, Lׅ/vy;->B()V

    .line 140
    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_8
    invoke-virtual {v5}, Lׅ/vy;->B()V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :goto_5
    iput v9, v5, Lׅ/vy;->B:I

    .line 148
    .line 149
    if-eq v13, v8, :cond_e

    .line 150
    .line 151
    if-eq v13, v12, :cond_c

    .line 152
    .line 153
    if-eq v13, v15, :cond_9

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_9
    if-nez p5, :cond_a

    .line 157
    .line 158
    iget-object v12, v5, Lׅ/vy;->Х:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v12, Lׅ/nt0;

    .line 161
    .line 162
    iget-object v12, v12, Lׅ/nt0;->B:Lׅ/i42;

    .line 163
    .line 164
    invoke-virtual {v0, v1, v7, v6, v12}, Lׅ/ls0;->v(Ljava/lang/CharSequence;IILׅ/i42;)Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-nez v12, :cond_b

    .line 169
    .line 170
    :cond_a
    iget-object v11, v5, Lׅ/vy;->Х:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v11, Lׅ/nt0;

    .line 173
    .line 174
    iget-object v11, v11, Lׅ/nt0;->B:Lׅ/i42;

    .line 175
    .line 176
    invoke-interface {v4, v1, v7, v6, v11}, Lׅ/ty;->B(Ljava/lang/CharSequence;IILׅ/i42;)Z

    .line 177
    .line 178
    .line 179
    move-result v11

    .line 180
    add-int/lit8 v10, v10, 0x1

    .line 181
    .line 182
    :cond_b
    :goto_6
    move v7, v6

    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_c
    invoke-static {v9}, Ljava/lang/Character;->charCount(I)I

    .line 186
    .line 187
    .line 188
    move-result v12

    .line 189
    add-int/2addr v12, v6

    .line 190
    if-ge v12, v2, :cond_d

    .line 191
    .line 192
    invoke-static {v1, v12}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    move v9, v6

    .line 197
    :cond_d
    move v6, v12

    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_e
    invoke-static {v1, v7}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    invoke-static {v6}, Ljava/lang/Character;->charCount(I)I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    add-int/2addr v6, v7

    .line 209
    if-ge v6, v2, :cond_b

    .line 210
    .line 211
    invoke-static {v1, v6}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    move v9, v7

    .line 216
    goto :goto_6

    .line 217
    :cond_f
    iget v2, v5, Lׅ/vy;->В:I

    .line 218
    .line 219
    if-ne v2, v12, :cond_12

    .line 220
    .line 221
    iget-object v2, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v2, Lׅ/nt0;

    .line 224
    .line 225
    iget-object v2, v2, Lׅ/nt0;->B:Lׅ/i42;

    .line 226
    .line 227
    if-eqz v2, :cond_12

    .line 228
    .line 229
    iget v2, v5, Lׅ/vy;->А:I

    .line 230
    .line 231
    if-gt v2, v8, :cond_10

    .line 232
    .line 233
    invoke-virtual {v5}, Lׅ/vy;->А()Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_12

    .line 238
    .line 239
    :cond_10
    if-ge v10, v3, :cond_12

    .line 240
    .line 241
    if-eqz v11, :cond_12

    .line 242
    .line 243
    if-nez p5, :cond_11

    .line 244
    .line 245
    iget-object v2, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 246
    .line 247
    check-cast v2, Lׅ/nt0;

    .line 248
    .line 249
    iget-object v2, v2, Lׅ/nt0;->B:Lׅ/i42;

    .line 250
    .line 251
    invoke-virtual {v0, v1, v7, v6, v2}, Lׅ/ls0;->v(Ljava/lang/CharSequence;IILׅ/i42;)Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-nez v2, :cond_12

    .line 256
    .line 257
    :cond_11
    iget-object v2, v5, Lׅ/vy;->х:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v2, Lׅ/nt0;

    .line 260
    .line 261
    iget-object v2, v2, Lׅ/nt0;->B:Lׅ/i42;

    .line 262
    .line 263
    invoke-interface {v4, v1, v7, v6, v2}, Lׅ/ty;->B(Ljava/lang/CharSequence;IILׅ/i42;)Z

    .line 264
    .line 265
    .line 266
    :cond_12
    invoke-interface {v4}, Lׅ/ty;->getResult()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    return-object v1
.end method

.method public H(FFFFLandroid/graphics/PointF;FF)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/v61;

    .line 4
    .line 5
    instance-of p2, p1, Landroid/view/View;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object p2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p2, Lׅ/ql0;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Lׅ/ql0;->А()V

    .line 18
    .line 19
    .line 20
    :cond_1
    const/4 p2, 0x0

    .line 21
    iput-object p2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    const/4 p4, 0x1

    .line 25
    cmpg-float p2, p6, p2

    .line 26
    .line 27
    if-gez p2, :cond_2

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 p2, 0x0

    .line 32
    :goto_0
    check-cast p1, Lcom/maxmpz/widget/list/PowerList;

    .line 33
    .line 34
    const-class p6, Lׅ/t61;

    .line 35
    .line 36
    invoke-virtual {p1, p6, p2}, Lcom/maxmpz/widget/list/PowerList;->d0(Ljava/lang/Class;Z)Lׅ/ql0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    iget-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Landroid/graphics/PointF;

    .line 47
    .line 48
    invoke-virtual {p1, p5}, Landroid/graphics/PointF;->set(Landroid/graphics/PointF;)V

    .line 49
    .line 50
    .line 51
    return p4

    .line 52
    :cond_3
    :goto_1
    return p3
.end method

.method public I()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/res/TypedArray;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fs0;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/os/RemoteCallbackList;->kill()V

    .line 10
    .line 11
    .line 12
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v3, 0x1b

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "mCallback"

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Landroid/os/Handler;

    .line 38
    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception v2

    .line 46
    const-string v3, "MediaSessionCompat"

    .line 47
    .line 48
    const-string v5, "Exception happened while accessing MediaSession.mCallback."

    .line 49
    .line 50
    invoke-static {v3, v5, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    .line 52
    .line 53
    :cond_0
    :goto_0
    invoke-virtual {v1, v4}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, v0, Lׅ/fs0;->B:Landroid/support/v4/media/session/А;

    .line 57
    .line 58
    iget-object v0, v0, Landroid/support/v4/media/session/А;->A:Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/media/session/MediaSession;->release()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public K(FF)V
    .locals 2

    .line 1
    iget-object p2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lׅ/v61;

    .line 4
    .line 5
    instance-of v0, p2, Landroid/view/View;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    check-cast p2, Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    int-to-float p2, p2

    .line 17
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lׅ/ql0;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    neg-float p1, p1

    .line 24
    div-float p2, p1, p2

    .line 25
    .line 26
    iget-boolean v1, v0, Lׅ/ql0;->B:Z

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Lׅ/ql0;->у(FF)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v0}, Lׅ/ql0;->Х()V

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_0
    return-void
.end method

.method public L(Lׅ/ft0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lׅ/xs0;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object v0, p1, Lׅ/xs0;->В:Lׅ/tj0;

    .line 21
    .line 22
    iget-object v1, p1, Lׅ/xs0;->B:Lׅ/wj0;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lׅ/tj0;->B(Lׅ/yj0;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p1, Lׅ/xs0;->B:Lׅ/wj0;

    .line 29
    .line 30
    :cond_0
    iget-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, Lׅ/Н;

    .line 33
    .line 34
    invoke-virtual {p1}, Lׅ/Н;->run()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public M(Lׅ/ob;IZ)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, Lׅ/mb;

    .line 10
    .line 11
    new-instance v4, Landroid/content/ComponentName;

    .line 12
    .line 13
    iget-object v5, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v5, Landroid/content/Context;

    .line 16
    .line 17
    const-class v6, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;

    .line 18
    .line 19
    invoke-direct {v4, v5, v6}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    const-string v6, "jobscheduler"

    .line 23
    .line 24
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    check-cast v6, Landroid/app/job/JobScheduler;

    .line 29
    .line 30
    new-instance v7, Ljava/util/zip/Adler32;

    .line 31
    .line 32
    invoke-direct {v7}, Ljava/util/zip/Adler32;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const-string v8, "UTF-8"

    .line 40
    .line 41
    invoke-static {v8}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    invoke-virtual {v5, v9}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v7, v5}, Ljava/util/zip/Adler32;->update([B)V

    .line 50
    .line 51
    .line 52
    iget-object v5, v0, Lׅ/ob;->В:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v9, v0, Lׅ/ob;->В:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v8}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-virtual {v5, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v7, v5}, Ljava/util/zip/Adler32;->update([B)V

    .line 65
    .line 66
    .line 67
    const/4 v5, 0x4

    .line 68
    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    iget-object v10, v0, Lׅ/ob;->А:Lׅ/u71;

    .line 73
    .line 74
    invoke-static {v10}, Lׅ/v71;->В(Lׅ/u71;)I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    invoke-virtual {v8, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->array()[B

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v7, v8}, Ljava/util/zip/Adler32;->update([B)V

    .line 87
    .line 88
    .line 89
    iget-object v8, v0, Lׅ/ob;->B:[B

    .line 90
    .line 91
    if-eqz v8, :cond_0

    .line 92
    .line 93
    invoke-virtual {v7, v8}, Ljava/util/zip/Adler32;->update([B)V

    .line 94
    .line 95
    .line 96
    :cond_0
    invoke-virtual {v7}, Ljava/util/zip/Adler32;->getValue()J

    .line 97
    .line 98
    .line 99
    move-result-wide v11

    .line 100
    long-to-int v7, v11

    .line 101
    const-string v11, "JobInfoScheduler"

    .line 102
    .line 103
    const-string v12, "attemptNumber"

    .line 104
    .line 105
    if-nez p3, :cond_2

    .line 106
    .line 107
    invoke-virtual {v6}, Landroid/app/job/JobScheduler;->getAllPendingJobs()Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    invoke-interface {v13}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    :cond_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v14

    .line 119
    if-eqz v14, :cond_2

    .line 120
    .line 121
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    check-cast v14, Landroid/app/job/JobInfo;

    .line 126
    .line 127
    invoke-virtual {v14}, Landroid/app/job/JobInfo;->getExtras()Landroid/os/PersistableBundle;

    .line 128
    .line 129
    .line 130
    move-result-object v15

    .line 131
    invoke-virtual {v15, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 132
    .line 133
    .line 134
    move-result v15

    .line 135
    invoke-virtual {v14}, Landroid/app/job/JobInfo;->getId()I

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    if-ne v14, v7, :cond_1

    .line 140
    .line 141
    if-lt v15, v2, :cond_2

    .line 142
    .line 143
    const-string v2, "Upload for context %s is already scheduled. Returning..."

    .line 144
    .line 145
    invoke-static {v0, v11, v2}, Lׅ/mr;->O(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_2
    iget-object v13, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v13, Lׅ/r00;

    .line 152
    .line 153
    check-cast v13, Lׅ/nk1;

    .line 154
    .line 155
    invoke-virtual {v13}, Lׅ/nk1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    invoke-static {v10}, Lׅ/v71;->В(Lׅ/u71;)I

    .line 160
    .line 161
    .line 162
    move-result v14

    .line 163
    invoke-static {v14}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    filled-new-array {v9, v14}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v14

    .line 171
    const-string v15, "SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?"

    .line 172
    .line 173
    invoke-virtual {v13, v15, v14}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    :try_start_0
    invoke-interface {v13}, Landroid/database/Cursor;->moveToNext()Z

    .line 178
    .line 179
    .line 180
    move-result v14

    .line 181
    const/4 v15, 0x0

    .line 182
    if-eqz v14, :cond_3

    .line 183
    .line 184
    invoke-interface {v13, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 185
    .line 186
    .line 187
    move-result-wide v16

    .line 188
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 189
    .line 190
    .line 191
    move-result-object v14

    .line 192
    goto :goto_0

    .line 193
    :cond_3
    const-wide/16 v16, 0x0

    .line 194
    .line 195
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 196
    .line 197
    .line 198
    move-result-object v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 199
    :goto_0
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 200
    .line 201
    .line 202
    move-object/from16 v16, v6

    .line 203
    .line 204
    const/16 v17, 0x4

    .line 205
    .line 206
    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    .line 207
    .line 208
    .line 209
    move-result-wide v5

    .line 210
    new-instance v13, Landroid/app/job/JobInfo$Builder;

    .line 211
    .line 212
    invoke-direct {v13, v7, v4}, Landroid/app/job/JobInfo$Builder;-><init>(ILandroid/content/ComponentName;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3, v10, v5, v6, v2}, Lׅ/mb;->В(Lׅ/u71;JI)J

    .line 216
    .line 217
    .line 218
    move-result-wide v0

    .line 219
    invoke-virtual {v13, v0, v1}, Landroid/app/job/JobInfo$Builder;->setMinimumLatency(J)Landroid/app/job/JobInfo$Builder;

    .line 220
    .line 221
    .line 222
    iget-object v0, v3, Lׅ/mb;->B:Ljava/util/HashMap;

    .line 223
    .line 224
    invoke-virtual {v0, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Lׅ/nb;

    .line 229
    .line 230
    iget-object v0, v0, Lׅ/nb;->А:Ljava/util/Set;

    .line 231
    .line 232
    sget-object v1, Lׅ/tm1;->B:Lׅ/tm1;

    .line 233
    .line 234
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    const/4 v4, 0x2

    .line 239
    const/4 v15, 0x1

    .line 240
    if-eqz v1, :cond_4

    .line 241
    .line 242
    invoke-virtual {v13, v4}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_4
    invoke-virtual {v13, v15}, Landroid/app/job/JobInfo$Builder;->setRequiredNetworkType(I)Landroid/app/job/JobInfo$Builder;

    .line 247
    .line 248
    .line 249
    :goto_1
    sget-object v1, Lׅ/tm1;->X:Lׅ/tm1;

    .line 250
    .line 251
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-eqz v1, :cond_5

    .line 256
    .line 257
    invoke-virtual {v13, v15}, Landroid/app/job/JobInfo$Builder;->setRequiresCharging(Z)Landroid/app/job/JobInfo$Builder;

    .line 258
    .line 259
    .line 260
    :cond_5
    sget-object v1, Lׅ/tm1;->A:Lׅ/tm1;

    .line 261
    .line 262
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_6

    .line 267
    .line 268
    invoke-virtual {v13, v15}, Landroid/app/job/JobInfo$Builder;->setRequiresDeviceIdle(Z)Landroid/app/job/JobInfo$Builder;

    .line 269
    .line 270
    .line 271
    :cond_6
    new-instance v0, Landroid/os/PersistableBundle;

    .line 272
    .line 273
    invoke-direct {v0}, Landroid/os/PersistableBundle;-><init>()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v12, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 277
    .line 278
    .line 279
    const-string v1, "backendName"

    .line 280
    .line 281
    invoke-virtual {v0, v1, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    const-string v1, "priority"

    .line 285
    .line 286
    invoke-static {v10}, Lׅ/v71;->В(Lׅ/u71;)I

    .line 287
    .line 288
    .line 289
    move-result v9

    .line 290
    invoke-virtual {v0, v1, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 291
    .line 292
    .line 293
    if-eqz v8, :cond_7

    .line 294
    .line 295
    const-string v1, "extras"

    .line 296
    .line 297
    const/4 v9, 0x0

    .line 298
    invoke-static {v8, v9}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    invoke-virtual {v0, v1, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    goto :goto_2

    .line 306
    :cond_7
    const/4 v9, 0x0

    .line 307
    :goto_2
    invoke-virtual {v13, v0}, Landroid/app/job/JobInfo$Builder;->setExtras(Landroid/os/PersistableBundle;)Landroid/app/job/JobInfo$Builder;

    .line 308
    .line 309
    .line 310
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {v3, v10, v5, v6, v2}, Lׅ/mb;->В(Lׅ/u71;JI)J

    .line 315
    .line 316
    .line 317
    move-result-wide v5

    .line 318
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    const/4 v3, 0x5

    .line 327
    new-array v3, v3, [Ljava/lang/Object;

    .line 328
    .line 329
    aput-object p1, v3, v9

    .line 330
    .line 331
    aput-object v0, v3, v15

    .line 332
    .line 333
    aput-object v1, v3, v4

    .line 334
    .line 335
    const/4 v0, 0x3

    .line 336
    aput-object v14, v3, v0

    .line 337
    .line 338
    aput-object v2, v3, v17

    .line 339
    .line 340
    invoke-static {v11}, Lׅ/mr;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-eqz v0, :cond_8

    .line 349
    .line 350
    const-string v0, "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d"

    .line 351
    .line 352
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 357
    .line 358
    .line 359
    :cond_8
    invoke-virtual {v13}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    move-object/from16 v6, v16

    .line 364
    .line 365
    invoke-virtual {v6, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :catchall_0
    move-exception v0

    .line 370
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 371
    .line 372
    .line 373
    throw v0
.end method

.method public N(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fs0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance p1, Ljava/lang/ClassCastException;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1
.end method

.method public O()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ls0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/q80;

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/q80;->H:Lׅ/tb1;

    .line 12
    .line 13
    iget v1, v1, Lׅ/tb1;->A:I

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/fs0;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    new-instance v2, Landroid/media/AudioAttributes$Builder;

    .line 23
    .line 24
    invoke-direct {v2}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v1}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    .line 28
    .line 29
    .line 30
    iget-object v0, v0, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 31
    .line 32
    invoke-virtual {v2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public P()Lׅ/ob;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, " backendName"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    iget-object v1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lׅ/u71;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    const-string v1, " priority"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    new-instance v0, Lׅ/ob;

    .line 31
    .line 32
    iget-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    iget-object v2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, [B

    .line 39
    .line 40
    iget-object v3, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, Lׅ/u71;

    .line 43
    .line 44
    invoke-direct {v0, v1, v2, v3}, Lׅ/ob;-><init>(Ljava/lang/String;[BLׅ/u71;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v2, "Missing required properties:"

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v1
.end method

.method public Q(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string v0, "Null backendName"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public R(Lׅ/es0;Landroid/os/Handler;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fs0;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {v0, p1, p1}, Lׅ/fs0;->Х(Lׅ/es0;Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    if-eqz p2, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance p2, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-virtual {v0, p1, p2}, Lׅ/fs0;->Х(Lׅ/es0;Landroid/os/Handler;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public S(Landroid/support/v4/media/MediaMetadataCompat;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fs0;

    .line 4
    .line 5
    iput-object p1, v0, Lׅ/fs0;->x:Landroid/support/v4/media/MediaMetadataCompat;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto/16 :goto_2

    .line 13
    .line 14
    :cond_0
    iget-object v1, p1, Landroid/support/v4/media/MediaMetadataCompat;->B:Landroid/os/Bundle;

    .line 15
    .line 16
    iget-object v2, p1, Landroid/support/v4/media/MediaMetadataCompat;->A:Landroid/media/MediaMetadata;

    .line 17
    .line 18
    if-nez v2, :cond_c

    .line 19
    .line 20
    new-instance v2, Landroid/media/MediaMetadata$Builder;

    .line 21
    .line 22
    invoke-direct {v2}, Landroid/media/MediaMetadata$Builder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_b

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Ljava/lang/String;

    .line 44
    .line 45
    sget-object v5, Landroid/support/v4/media/MediaMetadataCompat;->X:Lׅ/h9;

    .line 46
    .line 47
    invoke-virtual {v5, v4}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Ljava/lang/Integer;

    .line 52
    .line 53
    if-nez v5, :cond_2

    .line 54
    .line 55
    const/4 v5, -0x1

    .line 56
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    :cond_2
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_a

    .line 65
    .line 66
    const/4 v6, 0x1

    .line 67
    if-eq v5, v6, :cond_9

    .line 68
    .line 69
    const/4 v6, 0x2

    .line 70
    if-eq v5, v6, :cond_8

    .line 71
    .line 72
    const/4 v6, 0x3

    .line 73
    if-eq v5, v6, :cond_7

    .line 74
    .line 75
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    if-eqz v5, :cond_6

    .line 80
    .line 81
    instance-of v6, v5, Ljava/lang/CharSequence;

    .line 82
    .line 83
    if-eqz v6, :cond_3

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    instance-of v6, v5, Ljava/lang/Long;

    .line 87
    .line 88
    if-eqz v6, :cond_4

    .line 89
    .line 90
    check-cast v5, Ljava/lang/Long;

    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 93
    .line 94
    .line 95
    move-result-wide v5

    .line 96
    invoke-virtual {v2, v4, v5, v6}, Landroid/media/MediaMetadata$Builder;->putLong(Ljava/lang/String;J)Landroid/media/MediaMetadata$Builder;

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_4
    instance-of v6, v5, Landroid/graphics/Bitmap;

    .line 101
    .line 102
    if-eqz v6, :cond_5

    .line 103
    .line 104
    check-cast v5, Landroid/graphics/Bitmap;

    .line 105
    .line 106
    invoke-virtual {v2, v4, v5}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    instance-of v6, v5, Landroid/media/Rating;

    .line 111
    .line 112
    if-eqz v6, :cond_1

    .line 113
    .line 114
    check-cast v5, Landroid/media/Rating;

    .line 115
    .line 116
    invoke-virtual {v2, v4, v5}, Landroid/media/MediaMetadata$Builder;->putRating(Ljava/lang/String;Landroid/media/Rating;)Landroid/media/MediaMetadata$Builder;

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_6
    :goto_1
    check-cast v5, Ljava/lang/CharSequence;

    .line 121
    .line 122
    invoke-virtual {v2, v4, v5}, Landroid/media/MediaMetadata$Builder;->putText(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/media/MediaMetadata$Builder;

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_7
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    check-cast v5, Landroid/media/Rating;

    .line 131
    .line 132
    invoke-virtual {v2, v4, v5}, Landroid/media/MediaMetadata$Builder;->putRating(Ljava/lang/String;Landroid/media/Rating;)Landroid/media/MediaMetadata$Builder;

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_8
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    check-cast v5, Landroid/graphics/Bitmap;

    .line 141
    .line 142
    invoke-virtual {v2, v4, v5}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_9
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v2, v4, v5}, Landroid/media/MediaMetadata$Builder;->putText(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/media/MediaMetadata$Builder;

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_a
    const-wide/16 v5, 0x0

    .line 155
    .line 156
    invoke-virtual {v1, v4, v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 157
    .line 158
    .line 159
    move-result-wide v5

    .line 160
    invoke-virtual {v2, v4, v5, v6}, Landroid/media/MediaMetadata$Builder;->putLong(Ljava/lang/String;J)Landroid/media/MediaMetadata$Builder;

    .line 161
    .line 162
    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_b
    invoke-virtual {v2}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    iput-object v1, p1, Landroid/support/v4/media/MediaMetadataCompat;->A:Landroid/media/MediaMetadata;

    .line 170
    .line 171
    :cond_c
    iget-object p1, p1, Landroid/support/v4/media/MediaMetadataCompat;->A:Landroid/media/MediaMetadata;

    .line 172
    .line 173
    :goto_2
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setMetadata(Landroid/media/MediaMetadata;)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public T(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fs0;

    .line 4
    .line 5
    iput-object p1, v0, Lׅ/fs0;->Х:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/fs0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-object v2, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/lit8 v2, v2, -0x1

    .line 17
    .line 18
    :goto_0
    if-ltz v2, :cond_0

    .line 19
    .line 20
    iget-object v3, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 21
    .line 22
    invoke-virtual {v3, v2}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lׅ/qd0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    :try_start_1
    invoke-interface {v3, p1}, Lׅ/qd0;->e0(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    goto :goto_3

    .line 35
    :catch_0
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    :try_start_2
    iget-object v2, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 41
    .line 42
    .line 43
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    iget-object v0, v0, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 45
    .line 46
    iget-object v1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->О:Landroid/media/session/PlaybackState;

    .line 47
    .line 48
    if-nez v1, :cond_3

    .line 49
    .line 50
    invoke-static {}, Lׅ/z31;->A()Landroid/media/session/PlaybackState$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget v3, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->B:I

    .line 55
    .line 56
    iget-wide v4, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->A:J

    .line 57
    .line 58
    iget v6, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->x:F

    .line 59
    .line 60
    iget-wide v7, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->Р:J

    .line 61
    .line 62
    invoke-static/range {v2 .. v8}, Lׅ/z31;->С(Landroid/media/session/PlaybackState$Builder;IJFJ)V

    .line 63
    .line 64
    .line 65
    iget-wide v3, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->X:J

    .line 66
    .line 67
    invoke-static {v2, v3, v4}, Lׅ/z31;->о(Landroid/media/session/PlaybackState$Builder;J)V

    .line 68
    .line 69
    .line 70
    iget-wide v3, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->y:J

    .line 71
    .line 72
    invoke-static {v2, v3, v4}, Lׅ/z31;->О(Landroid/media/session/PlaybackState$Builder;J)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->H:Ljava/lang/CharSequence;

    .line 76
    .line 77
    invoke-static {v2, v1}, Lׅ/z31;->o(Landroid/media/session/PlaybackState$Builder;Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->P:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const/4 v4, 0x0

    .line 87
    :goto_2
    if-ge v4, v3, :cond_1

    .line 88
    .line 89
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    add-int/lit8 v4, v4, 0x1

    .line 94
    .line 95
    check-cast v5, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 96
    .line 97
    iget-object v6, v5, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->B:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v7, v5, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->A:Ljava/lang/CharSequence;

    .line 100
    .line 101
    iget v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->X:I

    .line 102
    .line 103
    invoke-static {v6, v7, v8}, Lׅ/z31;->х(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/media/session/PlaybackState$CustomAction$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    iget-object v5, v5, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->x:Landroid/os/Bundle;

    .line 108
    .line 109
    invoke-static {v6, v5}, Lׅ/z31;->C(Landroid/media/session/PlaybackState$CustomAction$Builder;Landroid/os/Bundle;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v6}, Lׅ/z31;->B(Landroid/media/session/PlaybackState$CustomAction$Builder;)Landroid/media/session/PlaybackState$CustomAction;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-static {v2, v5}, Lׅ/z31;->В(Landroid/media/session/PlaybackState$Builder;Landroid/media/session/PlaybackState$CustomAction;)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_1
    iget-wide v3, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->р:J

    .line 121
    .line 122
    invoke-static {v2, v3, v4}, Lׅ/z31;->O(Landroid/media/session/PlaybackState$Builder;J)V

    .line 123
    .line 124
    .line 125
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 126
    .line 127
    const/16 v3, 0x16

    .line 128
    .line 129
    if-lt v1, v3, :cond_2

    .line 130
    .line 131
    iget-object v1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->p:Landroid/os/Bundle;

    .line 132
    .line 133
    invoke-static {v2, v1}, Lׅ/a41;->B(Landroid/media/session/PlaybackState$Builder;Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    invoke-static {v2}, Lׅ/z31;->А(Landroid/media/session/PlaybackState$Builder;)Landroid/media/session/PlaybackState;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    iput-object v1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->О:Landroid/media/session/PlaybackState;

    .line 141
    .line 142
    :cond_3
    iget-object p1, p1, Landroid/support/v4/media/session/PlaybackStateCompat;->О:Landroid/media/session/PlaybackState;

    .line 143
    .line 144
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :goto_3
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 149
    throw p1
.end method

.method public U(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fs0;

    .line 4
    .line 5
    iget v1, v0, Lׅ/fs0;->К:I

    .line 6
    .line 7
    if-eq v1, p1, :cond_1

    .line 8
    .line 9
    iput p1, v0, Lׅ/fs0;->К:I

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/fs0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    iget-object v2, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 15
    .line 16
    invoke-virtual {v2}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/lit8 v2, v2, -0x1

    .line 21
    .line 22
    :goto_0
    if-ltz v2, :cond_0

    .line 23
    .line 24
    iget-object v3, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Lׅ/qd0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    :try_start_1
    invoke-interface {v3, p1}, Lׅ/qd0;->h(I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :catch_0
    :goto_1
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    :try_start_2
    iget-object p1, v0, Lׅ/fs0;->х:Landroid/os/RemoteCallbackList;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 44
    .line 45
    .line 46
    monitor-exit v1

    .line 47
    goto :goto_3

    .line 48
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    throw p1

    .line 50
    :cond_1
    :goto_3
    return-void
.end method

.method public V(Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Landroid/preference/Preference;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setFragment(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    if-eqz p1, :cond_3

    .line 14
    .line 15
    const-string v0, "http:"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    const-string v0, "https://"

    .line 24
    .line 25
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v0, "/"

    .line 33
    .line 34
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const-string v0, ""

    .line 41
    .line 42
    :cond_1
    const-string v1, "settings"

    .line 43
    .line 44
    invoke-static {v1, v0, p1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    :goto_0
    iput-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 52
    .line 53
    :cond_3
    return-void
.end method

.method public X([Z)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/ContentResolver;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/net/Uri;

    .line 8
    .line 9
    const-string v2, "r"

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    :try_start_1
    new-instance v1, Lׅ/vg;

    .line 18
    .line 19
    iget-object v2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 22
    .line 23
    iget-object v2, v2, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/vg;

    .line 24
    .line 25
    invoke-direct {v1, v2}, Lׅ/vg;-><init>(Lׅ/vg;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {v2, v1}, Lׅ/s21;->s(ILׅ/vg;)Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v1, v1, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 37
    .line 38
    iget-object v1, v1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 39
    .line 40
    const-string v3, "image/png"

    .line 41
    .line 42
    invoke-static {v3, v1}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v3, 0x0

    .line 47
    aput-boolean v1, p1, v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    .line 49
    :try_start_2
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 50
    .line 51
    .line 52
    return-object v2

    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    :try_start_3
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    :try_start_4
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 65
    :goto_1
    const-string v0, "SelectAlbumArtActivity"

    .line 66
    .line 67
    const-string v1, ""

    .line 68
    .line 69
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 70
    .line 71
    .line 72
    :cond_0
    const/4 p1, 0x0

    .line 73
    return-object p1
.end method

.method public Y(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/ra1;

    .line 14
    .line 15
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    iget v1, p1, Lׅ/gb1;->H:I

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    iput v1, p1, Lׅ/gb1;->Р:I

    .line 32
    .line 33
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object v0, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 40
    .line 41
    sget-object v2, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 44
    .line 45
    .line 46
    :goto_0
    const/4 v0, 0x0

    .line 47
    iput v0, p1, Lׅ/gb1;->H:I

    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public a0(Ljava/lang/Throwable;Ljava/lang/String;Ljava/util/List;Lkotlin/collections/builders/ListBuilder;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const-string v2, "NON_FATAL"

    .line 6
    .line 7
    const-string v3, "e"

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "tags"

    .line 15
    .line 16
    move-object/from16 v5, p4

    .line 17
    .line 18
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v3, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v3, Lׅ/j22;

    .line 24
    .line 25
    iget-object v6, v3, Lׅ/j22;->B:Lׅ/h22;

    .line 26
    .line 27
    iget-object v6, v6, Lׅ/h22;->B:Lׅ/yu1;

    .line 28
    .line 29
    invoke-virtual {v3}, Lׅ/j22;->В()Lׅ/k22;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v11, 0x0

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    const-string v3, "iNjSl9NoCpds5VvvI4L2I8F2esuXEXwAXudeIvtvjWj6"
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move-object v3, v11

    .line 40
    :goto_0
    if-eqz v3, :cond_1e

    .line 41
    .line 42
    iget-object v6, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v6, Lׅ/j22;

    .line 45
    .line 46
    iget-object v6, v6, Lׅ/j22;->A:Landroid/content/Context;

    .line 47
    .line 48
    const-string v7, "context"

    .line 49
    .line 50
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    const-string v7, "ru.ok.tracer.Tracer"

    .line 54
    .line 55
    invoke-static {v7}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const-string v8, "INSTANCE"

    .line 60
    .line 61
    invoke-virtual {v7, v8}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    const-string v9, "getAppToken"

    .line 66
    .line 67
    invoke-virtual {v7, v9, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v8, v11}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-virtual {v7, v8, v11}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 80
    .line 81
    :goto_1
    move-object v12, v7

    .line 82
    goto :goto_3

    .line 83
    :catch_0
    nop

    .line 84
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-static {v7}, Lׅ/iy1;->х(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v7, "tracer_app_token"

    .line 92
    .line 93
    invoke-static {v6, v7}, Lׅ/yn1;->O(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    if-nez v6, :cond_1

    .line 98
    .line 99
    :goto_2
    move-object v7, v11

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    const-string v7, "0000000000000000000000000000000000000000000"

    .line 102
    .line 103
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    if-eqz v7, :cond_2

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_2
    move-object v7, v6

    .line 111
    goto :goto_1

    .line 112
    :goto_3
    iget-object v6, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v6, Lׅ/j22;

    .line 115
    .line 116
    iget-object v7, v6, Lׅ/j22;->A:Landroid/content/Context;

    .line 117
    .line 118
    iget-object v6, v6, Lׅ/j22;->Х:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-interface {v6}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    check-cast v6, Lׅ/g22;

    .line 125
    .line 126
    iget-object v8, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v8, Lׅ/j22;

    .line 129
    .line 130
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    sget-object v8, Lׅ/co1;->В:Ljava/lang/String;

    .line 134
    .line 135
    new-instance v9, Ljava/util/Date;

    .line 136
    .line 137
    invoke-direct {v9}, Ljava/util/Date;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v5}, Lkotlin/collections/builders/ListBuilder;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    if-nez v10, :cond_3

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_3
    move-object v5, v11

    .line 148
    :goto_4
    const-string v10, "context"

    .line 149
    .line 150
    invoke-static {v7, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string v10, "libraryInfo"

    .line 154
    .line 155
    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-string v10, "sessionUuid"

    .line 159
    .line 160
    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v7}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    invoke-static {v10, v13}, Lׅ/o1;->B(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v13

    .line 179
    invoke-static {v13}, Lׅ/iy1;->х(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const-string v13, "tracer_mapping_uuid"

    .line 183
    .line 184
    invoke-static {v7, v13}, Lׅ/yn1;->O(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v13

    .line 188
    if-nez v13, :cond_4

    .line 189
    .line 190
    :goto_5
    move-object v13, v11

    .line 191
    goto :goto_6

    .line 192
    :cond_4
    const-string v14, "00000000-0000-0000-0000-000000000000"

    .line 193
    .line 194
    invoke-virtual {v13, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v14

    .line 198
    if-eqz v14, :cond_5

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_5
    :goto_6
    new-instance v14, Lorg/json/JSONObject;

    .line 202
    .line 203
    invoke-direct {v14}, Lorg/json/JSONObject;-><init>()V

    .line 204
    .line 205
    .line 206
    const-string v15, "packageName"

    .line 207
    .line 208
    iget-object v11, v10, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {v14, v15, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 211
    .line 212
    .line 213
    const-string v11, "versionName"

    .line 214
    .line 215
    iget-object v15, v10, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v14, v11, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 218
    .line 219
    .line 220
    const-string v11, "versionCode"

    .line 221
    .line 222
    move-object v15, v2

    .line 223
    move-object/from16 v16, v3

    .line 224
    .line 225
    invoke-static {v10}, Lׅ/jv1;->х(Landroid/content/pm/PackageInfo;)J

    .line 226
    .line 227
    .line 228
    move-result-wide v2

    .line 229
    invoke-virtual {v14, v11, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 230
    .line 231
    .line 232
    const-string v2, "buildUuid"

    .line 233
    .line 234
    invoke-virtual {v14, v2, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 235
    .line 236
    .line 237
    const-string v2, "sessionUuid"

    .line 238
    .line 239
    invoke-virtual {v14, v2, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 240
    .line 241
    .line 242
    const-string v2, "device"

    .line 243
    .line 244
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 247
    .line 248
    .line 249
    const-string v2, "deviceId"

    .line 250
    .line 251
    sget-object v3, Lׅ/mr;->O:Ljava/lang/String;

    .line 252
    .line 253
    if-eqz v3, :cond_6

    .line 254
    .line 255
    goto :goto_8

    .line 256
    :cond_6
    sget-object v3, Lׅ/mr;->О:Ljava/lang/Object;

    .line 257
    .line 258
    monitor-enter v3

    .line 259
    :try_start_2
    sget-object v8, Lׅ/mr;->O:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 260
    .line 261
    if-eqz v8, :cond_7

    .line 262
    .line 263
    monitor-exit v3

    .line 264
    :goto_7
    move-object v3, v8

    .line 265
    goto :goto_8

    .line 266
    :cond_7
    :try_start_3
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    invoke-static {v8}, Lׅ/mr;->r(Landroid/content/Context;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    sput-object v8, Lׅ/mr;->O:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 275
    .line 276
    monitor-exit v3

    .line 277
    goto :goto_7

    .line 278
    :goto_8
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 279
    .line 280
    .line 281
    const-string v2, "vendor"

    .line 282
    .line 283
    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 286
    .line 287
    .line 288
    const-string v2, "osVersion"

    .line 289
    .line 290
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 291
    .line 292
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 297
    .line 298
    .line 299
    const-string v2, "inBackground"

    .line 300
    .line 301
    new-instance v3, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 302
    .line 303
    invoke-direct {v3}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-static {v3}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 307
    .line 308
    .line 309
    iget v3, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 310
    .line 311
    const/16 v8, 0x64

    .line 312
    .line 313
    const/16 v13, 0xc8

    .line 314
    .line 315
    const/4 v10, 0x1

    .line 316
    if-eq v3, v8, :cond_9

    .line 317
    .line 318
    if-ne v3, v13, :cond_8

    .line 319
    .line 320
    goto :goto_9

    .line 321
    :cond_8
    const/4 v3, 0x0

    .line 322
    goto :goto_a

    .line 323
    :cond_9
    :goto_9
    const/4 v3, 0x1

    .line 324
    :goto_a
    xor-int/2addr v3, v10

    .line 325
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 326
    .line 327
    .line 328
    const-string v2, "connection"

    .line 329
    .line 330
    :try_start_4
    invoke-static {v7}, Lׅ/kg;->y(Landroid/content/Context;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 334
    goto :goto_b

    .line 335
    :catch_1
    const-string v3, "UNKNOWN"

    .line 336
    .line 337
    :goto_b
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 338
    .line 339
    .line 340
    const-string v2, "isRooted"

    .line 341
    .line 342
    invoke-virtual {v7}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    const-string v7, "android_id"

    .line 347
    .line 348
    invoke-static {v3, v7}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    const-string v7, "sdk"

    .line 353
    .line 354
    sget-object v8, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 355
    .line 356
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    if-nez v7, :cond_b

    .line 361
    .line 362
    const-string v7, "google_sdk"

    .line 363
    .line 364
    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v7

    .line 368
    if-nez v7, :cond_b

    .line 369
    .line 370
    if-nez v3, :cond_a

    .line 371
    .line 372
    goto :goto_c

    .line 373
    :cond_a
    const/4 v3, 0x0

    .line 374
    goto :goto_d

    .line 375
    :cond_b
    :goto_c
    const/4 v3, 0x1

    .line 376
    :goto_d
    sget-object v7, Landroid/os/Build;->TAGS:Ljava/lang/String;

    .line 377
    .line 378
    if-nez v3, :cond_c

    .line 379
    .line 380
    if-eqz v7, :cond_c

    .line 381
    .line 382
    const-string v8, "test-keys"

    .line 383
    .line 384
    invoke-static {v8, v7}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 385
    .line 386
    .line 387
    move-result v7

    .line 388
    if-eqz v7, :cond_c

    .line 389
    .line 390
    :goto_e
    const/4 v3, 0x1

    .line 391
    goto :goto_f

    .line 392
    :cond_c
    new-instance v7, Ljava/io/File;

    .line 393
    .line 394
    const-string v8, "/system/app/Superuser.apk"

    .line 395
    .line 396
    invoke-direct {v7, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 400
    .line 401
    .line 402
    move-result v7

    .line 403
    if-eqz v7, :cond_d

    .line 404
    .line 405
    goto :goto_e

    .line 406
    :cond_d
    new-instance v7, Ljava/io/File;

    .line 407
    .line 408
    const-string v8, "/system/xbin/su"

    .line 409
    .line 410
    invoke-direct {v7, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    if-nez v3, :cond_e

    .line 414
    .line 415
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 416
    .line 417
    .line 418
    move-result v3

    .line 419
    if-eqz v3, :cond_e

    .line 420
    .line 421
    goto :goto_e

    .line 422
    :cond_e
    const/4 v3, 0x0

    .line 423
    :goto_f
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 424
    .line 425
    .line 426
    const-string v2, "properties"

    .line 427
    .line 428
    new-instance v3, Lorg/json/JSONObject;

    .line 429
    .line 430
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 431
    .line 432
    .line 433
    const-string v7, "date"

    .line 434
    .line 435
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 436
    .line 437
    const/16 v10, 0x18

    .line 438
    .line 439
    if-lt v8, v10, :cond_f

    .line 440
    .line 441
    new-instance v10, Ljava/text/SimpleDateFormat;

    .line 442
    .line 443
    const-string v13, "yyyy-MM-dd\'T\'HH:mm:ssXXX"

    .line 444
    .line 445
    sget-object v11, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 446
    .line 447
    invoke-direct {v10, v13, v11}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v10, v9}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v9

    .line 454
    goto :goto_10

    .line 455
    :cond_f
    new-instance v10, Ljava/text/SimpleDateFormat;

    .line 456
    .line 457
    const-string v11, "yyyy-MM-dd\'T\'HH:mm:ssZ"

    .line 458
    .line 459
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 460
    .line 461
    invoke-direct {v10, v11, v13}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v10, v9}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v9

    .line 468
    new-instance v10, Ljava/lang/StringBuilder;

    .line 469
    .line 470
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->length()I

    .line 474
    .line 475
    .line 476
    move-result v9

    .line 477
    add-int/lit8 v9, v9, -0x2

    .line 478
    .line 479
    const/16 v11, 0x3a

    .line 480
    .line 481
    invoke-virtual {v10, v9, v11}, Ljava/lang/StringBuilder;->insert(IC)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v9

    .line 488
    :goto_10
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 489
    .line 490
    .line 491
    const-string v7, "board"

    .line 492
    .line 493
    sget-object v9, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 494
    .line 495
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 496
    .line 497
    .line 498
    const-string v7, "brand"

    .line 499
    .line 500
    sget-object v9, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 501
    .line 502
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 503
    .line 504
    .line 505
    const-string v7, "cpuABI"

    .line 506
    .line 507
    const-string v9, ", "

    .line 508
    .line 509
    sget-object v10, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 510
    .line 511
    invoke-static {v9, v10}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v9

    .line 515
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 516
    .line 517
    .line 518
    const-string v7, "device"

    .line 519
    .line 520
    sget-object v9, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 521
    .line 522
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 523
    .line 524
    .line 525
    const-string v7, "manufacturer"

    .line 526
    .line 527
    sget-object v9, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 528
    .line 529
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 530
    .line 531
    .line 532
    const-string v7, "model"

    .line 533
    .line 534
    sget-object v9, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 535
    .line 536
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 537
    .line 538
    .line 539
    const-string v7, "cpuCount"

    .line 540
    .line 541
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 542
    .line 543
    .line 544
    move-result-object v9

    .line 545
    invoke-virtual {v9}, Ljava/lang/Runtime;->availableProcessors()I

    .line 546
    .line 547
    .line 548
    move-result v9

    .line 549
    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v9

    .line 553
    invoke-virtual {v3, v7, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 554
    .line 555
    .line 556
    const-string v7, "osVersionSdkInt"

    .line 557
    .line 558
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v8

    .line 562
    invoke-virtual {v3, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 563
    .line 564
    .line 565
    const-string v7, "osVersionRelease"

    .line 566
    .line 567
    sget-object v8, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 568
    .line 569
    invoke-virtual {v3, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 570
    .line 571
    .line 572
    if-eqz v0, :cond_10

    .line 573
    .line 574
    const-string v7, "issueKey"

    .line 575
    .line 576
    invoke-virtual {v3, v7, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 577
    .line 578
    .line 579
    :cond_10
    invoke-virtual {v14, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 580
    .line 581
    .line 582
    const-string v0, "tags"

    .line 583
    .line 584
    if-eqz v5, :cond_11

    .line 585
    .line 586
    new-instance v2, Lorg/json/JSONArray;

    .line 587
    .line 588
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 589
    .line 590
    .line 591
    const/4 v3, 0x0

    .line 592
    invoke-virtual {v5, v3}, Lkotlin/collections/builders/ListBuilder;->listIterator(I)Ljava/util/ListIterator;

    .line 593
    .line 594
    .line 595
    move-result-object v5

    .line 596
    :goto_11
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 597
    .line 598
    .line 599
    move-result v3

    .line 600
    if-eqz v3, :cond_12

    .line 601
    .line 602
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v3

    .line 606
    check-cast v3, Ljava/lang/String;

    .line 607
    .line 608
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 609
    .line 610
    .line 611
    goto :goto_11

    .line 612
    :cond_11
    const/4 v2, 0x0

    .line 613
    :cond_12
    invoke-virtual {v14, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 614
    .line 615
    .line 616
    const-string v0, "libraryInfo"

    .line 617
    .line 618
    new-instance v2, Lorg/json/JSONObject;

    .line 619
    .line 620
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 621
    .line 622
    .line 623
    const-string v3, "packageName"

    .line 624
    .line 625
    iget-object v5, v6, Lׅ/g22;->В:Ljava/lang/String;

    .line 626
    .line 627
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 628
    .line 629
    .line 630
    const-string v3, "versionName"

    .line 631
    .line 632
    iget-object v5, v6, Lׅ/g22;->B:Ljava/lang/String;

    .line 633
    .line 634
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 635
    .line 636
    .line 637
    const-string v3, "buildUuid"

    .line 638
    .line 639
    iget-object v5, v6, Lׅ/g22;->А:Ljava/lang/String;

    .line 640
    .line 641
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 642
    .line 643
    .line 644
    const-string v3, "environment"

    .line 645
    .line 646
    iget-object v5, v6, Lׅ/g22;->A:Ljava/lang/String;

    .line 647
    .line 648
    invoke-virtual {v2, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 649
    .line 650
    .line 651
    invoke-virtual {v14, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 652
    .line 653
    .line 654
    invoke-virtual {v14}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    new-instance v5, Ljava/lang/StringBuilder;

    .line 659
    .line 660
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 661
    .line 662
    .line 663
    invoke-virtual {v4}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 664
    .line 665
    .line 666
    move-result-object v8

    .line 667
    new-instance v10, Ljava/util/IdentityHashMap;

    .line 668
    .line 669
    invoke-direct {v10}, Ljava/util/IdentityHashMap;-><init>()V

    .line 670
    .line 671
    .line 672
    const-string v7, ""

    .line 673
    .line 674
    const/4 v9, 0x0

    .line 675
    const/4 v6, 0x0

    .line 676
    const/4 v2, 0x1

    .line 677
    invoke-static/range {v4 .. v10}, Lׅ/uy1;->B(Ljava/lang/Throwable;Ljava/lang/StringBuilder;ILjava/lang/String;[Ljava/lang/StackTraceElement;ILjava/util/IdentityHashMap;)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    invoke-static {v3}, Lׅ/tt0;->i(Ljava/lang/String;)[B

    .line 685
    .line 686
    .line 687
    move-result-object v3

    .line 688
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    .line 689
    .line 690
    .line 691
    move-result v4

    .line 692
    if-eqz v4, :cond_13

    .line 693
    .line 694
    const/4 v4, 0x0

    .line 695
    goto :goto_12

    .line 696
    :cond_13
    new-instance v4, Ljava/lang/StringBuilder;

    .line 697
    .line 698
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 699
    .line 700
    .line 701
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 702
    .line 703
    .line 704
    move-result-object v5

    .line 705
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 706
    .line 707
    .line 708
    move-result v6

    .line 709
    if-nez v6, :cond_1d

    .line 710
    .line 711
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    :goto_12
    if-eqz v4, :cond_14

    .line 716
    .line 717
    invoke-static {v4}, Lׅ/tt0;->i(Ljava/lang/String;)[B

    .line 718
    .line 719
    .line 720
    move-result-object v4

    .line 721
    goto :goto_13

    .line 722
    :cond_14
    const/4 v4, 0x0

    .line 723
    :goto_13
    iget-object v5, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 724
    .line 725
    check-cast v5, Lׅ/j22;

    .line 726
    .line 727
    const-string v6, "tracerLite"

    .line 728
    .line 729
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    iget-object v5, v5, Lׅ/j22;->x:Lׅ/xz1;

    .line 733
    .line 734
    iget-object v5, v5, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 735
    .line 736
    check-cast v5, Lkotlin/Lazy;

    .line 737
    .line 738
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v5

    .line 742
    check-cast v5, Lׅ/pw;

    .line 743
    .line 744
    invoke-virtual {v5}, Lׅ/pw;->A()Ljava/util/List;

    .line 745
    .line 746
    .line 747
    move-result-object v5

    .line 748
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 749
    .line 750
    .line 751
    move-result v6

    .line 752
    if-nez v6, :cond_15

    .line 753
    .line 754
    move-object v6, v5

    .line 755
    goto :goto_14

    .line 756
    :cond_15
    const/4 v6, 0x0

    .line 757
    :goto_14
    if-eqz v6, :cond_17

    .line 758
    .line 759
    new-instance v7, Lorg/json/JSONArray;

    .line 760
    .line 761
    invoke-direct {v7}, Lorg/json/JSONArray;-><init>()V

    .line 762
    .line 763
    .line 764
    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 765
    .line 766
    .line 767
    move-result-object v6

    .line 768
    :goto_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 769
    .line 770
    .line 771
    move-result v8

    .line 772
    if-eqz v8, :cond_16

    .line 773
    .line 774
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v8

    .line 778
    check-cast v8, Lׅ/qw;

    .line 779
    .line 780
    new-instance v9, Lorg/json/JSONObject;

    .line 781
    .line 782
    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    .line 783
    .line 784
    .line 785
    const-string v10, "event"

    .line 786
    .line 787
    iget-object v11, v8, Lׅ/qw;->В:Ljava/lang/String;

    .line 788
    .line 789
    invoke-virtual {v9, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 790
    .line 791
    .line 792
    const-string v10, "reason"

    .line 793
    .line 794
    iget-object v11, v8, Lׅ/qw;->B:Ljava/lang/String;

    .line 795
    .line 796
    invoke-virtual {v9, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 797
    .line 798
    .line 799
    const-string v10, "count"

    .line 800
    .line 801
    iget v8, v8, Lׅ/qw;->А:I

    .line 802
    .line 803
    invoke-virtual {v9, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 804
    .line 805
    .line 806
    invoke-virtual {v7, v9}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 807
    .line 808
    .line 809
    goto :goto_15

    .line 810
    :cond_16
    invoke-virtual {v7}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v6

    .line 814
    goto :goto_16

    .line 815
    :cond_17
    const/4 v6, 0x0

    .line 816
    :goto_16
    iget-object v7, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 817
    .line 818
    check-cast v7, Lׅ/j22;

    .line 819
    .line 820
    iget-object v7, v7, Lׅ/j22;->B:Lׅ/h22;

    .line 821
    .line 822
    iget-object v7, v7, Lׅ/h22;->В:Lׅ/X;

    .line 823
    .line 824
    invoke-virtual {v7}, Lׅ/X;->get()Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    const-string v7, "https://sdk-api.apptracer.ru"

    .line 828
    .line 829
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 830
    .line 831
    .line 832
    move-result-object v7

    .line 833
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 834
    .line 835
    .line 836
    move-result-object v7

    .line 837
    const-string v8, "api/crash/upload"

    .line 838
    .line 839
    invoke-virtual {v7, v8}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 840
    .line 841
    .line 842
    move-result-object v7

    .line 843
    const-string v8, "crashToken"

    .line 844
    .line 845
    move-object/from16 v11, v16

    .line 846
    .line 847
    invoke-virtual {v7, v8, v11}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 848
    .line 849
    .line 850
    move-result-object v7

    .line 851
    if-eqz v12, :cond_18

    .line 852
    .line 853
    const-string v8, "crashHostAppToken"

    .line 854
    .line 855
    invoke-virtual {v7, v8, v12}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 856
    .line 857
    .line 858
    :cond_18
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->toString()Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    move-result-object v7

    .line 862
    new-instance v8, Lׅ/vs;

    .line 863
    .line 864
    invoke-direct {v8, v2}, Lׅ/vs;-><init>(I)V

    .line 865
    .line 866
    .line 867
    const-string v9, "type"

    .line 868
    .line 869
    const-string v10, "NON_FATAL"

    .line 870
    .line 871
    invoke-virtual {v8, v9, v10}, Lׅ/vs;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 872
    .line 873
    .line 874
    const-string v9, "format"

    .line 875
    .line 876
    const-string v10, "JVM_STACKTRACE"

    .line 877
    .line 878
    invoke-virtual {v8, v9, v10}, Lׅ/vs;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 879
    .line 880
    .line 881
    const-string v9, "severity"

    .line 882
    .line 883
    invoke-virtual {v8, v9, v15}, Lׅ/vs;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 884
    .line 885
    .line 886
    const-string v9, "stackTrace"

    .line 887
    .line 888
    const-string v10, "stack.gzip"

    .line 889
    .line 890
    const-string v11, "application/octet-stream"

    .line 891
    .line 892
    new-instance v12, Lׅ/jc0;

    .line 893
    .line 894
    invoke-direct {v12, v11, v3}, Lׅ/jc0;-><init>(Ljava/lang/String;[B)V

    .line 895
    .line 896
    .line 897
    invoke-virtual {v8, v9, v10, v12}, Lׅ/vs;->В(Ljava/lang/String;Ljava/lang/String;Lׅ/jc0;)V

    .line 898
    .line 899
    .line 900
    const-string v3, "uploadBean"

    .line 901
    .line 902
    const-string v9, "application/json; charset=utf-8"

    .line 903
    .line 904
    invoke-static {v9, v0}, Lׅ/sa0;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/jc0;

    .line 905
    .line 906
    .line 907
    move-result-object v0

    .line 908
    const/4 v9, 0x0

    .line 909
    invoke-virtual {v8, v3, v9, v0}, Lׅ/vs;->В(Ljava/lang/String;Ljava/lang/String;Lׅ/jc0;)V

    .line 910
    .line 911
    .line 912
    if-eqz v4, :cond_19

    .line 913
    .line 914
    const-string v0, "logs"

    .line 915
    .line 916
    const-string v3, "logs.gzip"

    .line 917
    .line 918
    const-string v10, "application/octet-stream"

    .line 919
    .line 920
    new-instance v11, Lׅ/jc0;

    .line 921
    .line 922
    invoke-direct {v11, v10, v4}, Lׅ/jc0;-><init>(Ljava/lang/String;[B)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v8, v0, v3, v11}, Lׅ/vs;->В(Ljava/lang/String;Ljava/lang/String;Lׅ/jc0;)V

    .line 926
    .line 927
    .line 928
    :cond_19
    if-eqz v6, :cond_1a

    .line 929
    .line 930
    const-string v0, "drops"

    .line 931
    .line 932
    const-string v3, "drops.json"

    .line 933
    .line 934
    const-string v4, "application/json"

    .line 935
    .line 936
    invoke-static {v4, v6}, Lׅ/sa0;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/jc0;

    .line 937
    .line 938
    .line 939
    move-result-object v4

    .line 940
    invoke-virtual {v8, v0, v3, v4}, Lׅ/vs;->В(Ljava/lang/String;Ljava/lang/String;Lׅ/jc0;)V

    .line 941
    .line 942
    .line 943
    :cond_1a
    new-instance v0, Lׅ/lc0;

    .line 944
    .line 945
    const-string v3, "------------%016x"

    .line 946
    .line 947
    sget-object v4, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    .line 948
    .line 949
    invoke-virtual {v4}, Lkotlin/random/Random$Default;->nextLong()J

    .line 950
    .line 951
    .line 952
    move-result-wide v10

    .line 953
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 954
    .line 955
    .line 956
    move-result-object v4

    .line 957
    new-array v6, v2, [Ljava/lang/Object;

    .line 958
    .line 959
    const/16 v17, 0x0

    .line 960
    .line 961
    aput-object v4, v6, v17

    .line 962
    .line 963
    invoke-static {v6, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v2

    .line 967
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v2

    .line 971
    iget-object v3, v8, Lׅ/vs;->B:Ljava/util/ArrayList;

    .line 972
    .line 973
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    invoke-direct {v0, v2, v3}, Lׅ/lc0;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 978
    .line 979
    .line 980
    new-instance v2, Lׅ/ls0;

    .line 981
    .line 982
    invoke-direct {v2, v7, v0}, Lׅ/ls0;-><init>(Ljava/lang/String;Lׅ/lc0;)V

    .line 983
    .line 984
    .line 985
    :try_start_5
    iget-object v0, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 986
    .line 987
    check-cast v0, Lׅ/ka1;

    .line 988
    .line 989
    iget-object v0, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 990
    .line 991
    check-cast v0, Lkotlin/Lazy;

    .line 992
    .line 993
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 994
    .line 995
    .line 996
    move-result-object v0

    .line 997
    check-cast v0, Lׅ/pc0;

    .line 998
    .line 999
    invoke-virtual {v0, v2}, Lׅ/pc0;->B(Lׅ/ls0;)Lׅ/oc0;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v2
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    .line 1003
    :try_start_6
    iget v0, v2, Lׅ/oc0;->B:I

    .line 1004
    .line 1005
    iget-object v3, v2, Lׅ/oc0;->A:Ljava/lang/String;

    .line 1006
    .line 1007
    iget-object v4, v2, Lׅ/oc0;->X:Lׅ/jc0;

    .line 1008
    .line 1009
    iget-object v6, v4, Lׅ/jc0;->B:Ljava/lang/String;

    .line 1010
    .line 1011
    iget-object v4, v4, Lׅ/jc0;->A:[B

    .line 1012
    .line 1013
    if-eqz v4, :cond_1b

    .line 1014
    .line 1015
    invoke-static {v4}, Lkotlin/text/StringsKt;->decodeToString([B)Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v11

    .line 1019
    goto :goto_17

    .line 1020
    :catchall_0
    move-exception v0

    .line 1021
    move-object v3, v0

    .line 1022
    goto :goto_18

    .line 1023
    :cond_1b
    move-object v11, v9

    .line 1024
    :goto_17
    iget-object v4, v1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 1025
    .line 1026
    check-cast v4, Lׅ/um;

    .line 1027
    .line 1028
    invoke-virtual {v4, v6, v11}, Lׅ/um;->В(Ljava/lang/String;Ljava/lang/String;)V

    .line 1029
    .line 1030
    .line 1031
    const/16 v4, 0xc8

    .line 1032
    .line 1033
    if-ne v0, v4, :cond_1c

    .line 1034
    .line 1035
    goto :goto_19

    .line 1036
    :cond_1c
    new-instance v4, Ljava/io/IOException;

    .line 1037
    .line 1038
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1039
    .line 1040
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1041
    .line 1042
    .line 1043
    const-string v7, "HTTP "

    .line 1044
    .line 1045
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1046
    .line 1047
    .line 1048
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1049
    .line 1050
    .line 1051
    const-string v0, " "

    .line 1052
    .line 1053
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1054
    .line 1055
    .line 1056
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1057
    .line 1058
    .line 1059
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    invoke-direct {v4, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 1067
    :goto_18
    :try_start_7
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 1068
    :catchall_1
    move-exception v0

    .line 1069
    :try_start_8
    invoke-static {v2, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1070
    .line 1071
    .line 1072
    throw v0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2

    .line 1073
    :catch_2
    move-exception v0

    .line 1074
    const-string v2, "ru.ok.tracer"

    .line 1075
    .line 1076
    const-string v3, "Tracer crash report failed"

    .line 1077
    .line 1078
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1079
    .line 1080
    .line 1081
    iget-object v0, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 1082
    .line 1083
    check-cast v0, Lׅ/j22;

    .line 1084
    .line 1085
    const-string v2, "tracerLite"

    .line 1086
    .line 1087
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1088
    .line 1089
    .line 1090
    iget-object v0, v0, Lׅ/j22;->x:Lׅ/xz1;

    .line 1091
    .line 1092
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 1093
    .line 1094
    check-cast v0, Lkotlin/Lazy;

    .line 1095
    .line 1096
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v0

    .line 1100
    check-cast v0, Lׅ/pw;

    .line 1101
    .line 1102
    invoke-virtual {v0, v5}, Lׅ/pw;->В(Ljava/util/List;)V

    .line 1103
    .line 1104
    .line 1105
    :goto_19
    return-void

    .line 1106
    :cond_1d
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v0

    .line 1110
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1111
    .line 1112
    .line 1113
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1114
    .line 1115
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1116
    .line 1117
    .line 1118
    throw v0

    .line 1119
    :catchall_2
    move-exception v0

    .line 1120
    monitor-exit v3

    .line 1121
    throw v0

    .line 1122
    :cond_1e
    :try_start_9
    const-string v0, "No lib token"

    .line 1123
    .line 1124
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 1125
    .line 1126
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1127
    .line 1128
    .line 1129
    throw v2
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3

    .line 1130
    :catch_3
    const-string v0, "Tracer"

    .line 1131
    .line 1132
    const-string v2, "No lib token"

    .line 1133
    .line 1134
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1135
    .line 1136
    .line 1137
    return-void
.end method

.method public b(I)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lׅ/ls0;->r(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/j41;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/j41;->x(I)Z

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/ra1;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/gb1;->x()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Lׅ/gb1;->K()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v3, "called detach on an already detached child "

    .line 48
    .line 49
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_1
    :goto_0
    const/16 v2, 0x100

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Lׅ/gb1;->В(I)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-static {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->B(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public cancel()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ls0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/v00;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/v00;->A:Lׅ/x00;

    .line 11
    .line 12
    invoke-interface {v0}, Lׅ/x00;->cancel()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lokio/Socket;

    .line 19
    .line 20
    invoke-interface {v0}, Lokio/Socket;->cancel()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/content/Context;

    .line 8
    .line 9
    const v2, 0x7f0800c6

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    :try_start_0
    new-instance v2, Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Ljava/lang/String;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-virtual {p1, v4, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_0

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const-class v5, Lׅ/ef0;

    .line 59
    .line 60
    invoke-virtual {v5, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_0

    .line 65
    .line 66
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_0
    move-exception p1

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Ljava/lang/Class;

    .line 87
    .line 88
    invoke-virtual {p0, v0, v2}, Lׅ/ls0;->e(Ljava/lang/Class;Ljava/util/HashSet;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :goto_2
    new-instance v0, Lׅ/zm;

    .line 93
    .line 94
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw v0

    .line 98
    :cond_2
    return-void
.end method

.method public e(Ljava/lang/Class;Ljava/util/HashSet;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashMap;

    .line 4
    .line 5
    const-string v1, "Cannot initialize "

    .line 6
    .line 7
    invoke-static {}, Lׅ/oz1;->А()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v2}, Lׅ/oz1;->В(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_0
    :goto_0
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_4

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    :try_start_1
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lׅ/ef0;

    .line 49
    .line 50
    invoke-interface {v1}, Lׅ/ef0;->В()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_2

    .line 59
    .line 60
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_2

    .line 69
    .line 70
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Ljava/lang/Class;

    .line 75
    .line 76
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_1

    .line 81
    .line 82
    invoke-virtual {p0, v3, p2}, Lׅ/ls0;->e(Ljava/lang/Class;Ljava/util/HashSet;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catchall_1
    move-exception p1

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    iget-object v2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v2, Landroid/content/Context;

    .line 91
    .line 92
    invoke-interface {v1, v2}, Lׅ/ef0;->B(Landroid/content/Context;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :goto_2
    :try_start_2
    new-instance p2, Lׅ/zm;

    .line 104
    .line 105
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    throw p2

    .line 109
    :cond_3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 113
    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 114
    .line 115
    .line 116
    return-object v1

    .line 117
    :cond_4
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    new-instance p2, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string p1, ". Cycle detected."

    .line 130
    .line 131
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 139
    .line 140
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 144
    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 145
    .line 146
    .line 147
    throw p1
.end method

.method public f(Lׅ/yl;Ljava/io/ByteArrayOutputStream;)V
    .locals 4

    .line 1
    new-instance v0, Lׅ/g81;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/util/HashMap;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/util/HashMap;

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lׅ/xx0;

    .line 14
    .line 15
    invoke-direct {v0, p2, v1, v2, v3}, Lׅ/g81;-><init>(Ljava/io/ByteArrayOutputStream;Ljava/util/HashMap;Ljava/util/HashMap;Lׅ/xx0;)V

    .line 16
    .line 17
    .line 18
    const-class p2, Lׅ/yl;

    .line 19
    .line 20
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lׅ/xx0;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1, p1, v0}, Lׅ/hz;->В(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p1, Lׅ/kz;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v1, "No encoder for "

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public get()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/j81;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/content/Context;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Lׅ/j81;

    .line 14
    .line 15
    invoke-interface {v1}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lׅ/r00;

    .line 20
    .line 21
    iget-object v2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Lׅ/es2;

    .line 24
    .line 25
    invoke-virtual {v2}, Lׅ/es2;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lׅ/mb;

    .line 30
    .line 31
    new-instance v3, Lׅ/ls0;

    .line 32
    .line 33
    const/16 v4, 0x12

    .line 34
    .line 35
    invoke-direct {v3, v0, v1, v2, v4}, Lׅ/ls0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    return-object v3
.end method

.method public getDescription()Landroid/content/ClipDescription;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/ClipDescription;

    .line 4
    .line 5
    return-object v0
.end method

.method public getSink()Lokio/Sink;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ls0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/t00;

    .line 9
    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lokio/BufferedSink;

    .line 14
    .line 15
    return-object v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public getSource()Lokio/Source;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ls0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/u00;

    .line 9
    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lokio/BufferedSource;

    .line 14
    .line 15
    return-object v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public i(I)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lׅ/ls0;->r(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lׅ/ra1;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public j()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ra1;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sub-int/2addr v0, v1

    .line 20
    return v0
.end method

.method public k(I)Landroid/content/res/ColorStateList;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/res/TypedArray;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Landroid/content/Context;

    .line 21
    .line 22
    invoke-static {v2, v1}, Lׅ/t8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_0
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public l(I)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/res/TypedArray;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Landroid/content/Context;

    .line 21
    .line 22
    invoke-static {p1, v1}, Lׅ/s21;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public m(I)Landroid/graphics/drawable/Drawable;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/res/TypedArray;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroid/content/res/TypedArray;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lׅ/z6;->В()Lׅ/z6;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Landroid/content/Context;

    .line 29
    .line 30
    monitor-enter v0

    .line 31
    :try_start_0
    iget-object v2, v0, Lׅ/z6;->В:Lׅ/rc1;

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    invoke-virtual {v2, v1, p1, v3}, Lׅ/rc1;->X(Landroid/content/Context;IZ)Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    monitor-exit v0

    .line 39
    return-object p1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    return-object p1
.end method

.method public n(IILׅ/w7;)Landroid/graphics/Typeface;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/res/TypedArray;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Landroid/util/TypedValue;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    new-instance p1, Landroid/util/TypedValue;

    .line 20
    .line 21
    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_1
    iget-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 27
    .line 28
    move-object v2, p1

    .line 29
    check-cast v2, Landroid/content/Context;

    .line 30
    .line 31
    iget-object p1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 32
    .line 33
    move-object v4, p1

    .line 34
    check-cast v4, Landroid/util/TypedValue;

    .line 35
    .line 36
    sget-object p1, Lׅ/uc1;->В:Ljava/lang/ThreadLocal;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/content/Context;->isRestricted()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    :goto_0
    const/4 p1, 0x0

    .line 45
    return-object p1

    .line 46
    :cond_2
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    move v5, p2

    .line 49
    move-object v6, p3

    .line 50
    invoke-static/range {v2 .. v8}, Lׅ/uc1;->B(Landroid/content/Context;ILandroid/util/TypedValue;ILׅ/pl2;ZZ)Landroid/graphics/Typeface;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1
.end method

.method public o(Landroid/preference/PreferenceGroup;ZZLjava/lang/String;)Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;
    .locals 14

    .line 1
    move-object/from16 v7, p4

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Landroid/content/Context;

    .line 6
    .line 7
    const-string v1, "SkinPrefOptionsHelper"

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v8, v2

    .line 12
    check-cast v8, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    :try_start_0
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_4

    .line 20
    .line 21
    const-string v3, "/"

    .line 22
    .line 23
    invoke-virtual {v7, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    array-length v5, v3

    .line 28
    const/4 v6, 0x0

    .line 29
    move-object v10, v8

    .line 30
    const/4 v9, 0x0

    .line 31
    :goto_0
    if-ge v9, v5, :cond_2

    .line 32
    .line 33
    aget-object v11, v3, v9

    .line 34
    .line 35
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v11

    .line 39
    if-gez v11, :cond_0

    .line 40
    .line 41
    new-instance v3, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v5, "createOptions bad basePagePath="

    .line 47
    .line 48
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-static {v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :cond_0
    iget-object v10, v10, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 66
    .line 67
    iget-object v12, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v12, [I

    .line 70
    .line 71
    const/4 v13, -0x1

    .line 72
    aput v13, v12, v6

    .line 73
    .line 74
    invoke-static {v10, v11, v12}, Lׅ/ls0;->h(Ljava/util/List;I[I)Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    if-nez v10, :cond_1

    .line 79
    .line 80
    new-instance v0, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v3, "createOptions failed to find sub page for basePagePath="

    .line 86
    .line 87
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v3, " indexFromPath="

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    return-object v2

    .line 109
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    :goto_1
    if-eq v10, v8, :cond_3

    .line 113
    .line 114
    iget-object v3, v10, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    :cond_3
    move-object v3, v10

    .line 120
    goto :goto_2

    .line 121
    :cond_4
    move-object v3, v8

    .line 122
    :goto_2
    sget-object v1, Lׅ/zu1;->B:Lׅ/zu1;

    .line 123
    .line 124
    invoke-virtual {v1, v8}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    move-object v1, p0

    .line 129
    move-object v4, p1

    .line 130
    move/from16 v5, p2

    .line 131
    .line 132
    move/from16 v6, p3

    .line 133
    .line 134
    invoke-virtual/range {v1 .. v7}, Lׅ/ls0;->C(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/preference/PreferenceGroup;ZZLjava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iget-object v1, v3, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-lez v1, :cond_6

    .line 144
    .line 145
    if-ne v3, v8, :cond_5

    .line 146
    .line 147
    iget-boolean v1, v8, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 148
    .line 149
    if-nez v1, :cond_5

    .line 150
    .line 151
    invoke-virtual {v8}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-nez v1, :cond_5

    .line 156
    .line 157
    new-instance v1, Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;

    .line 158
    .line 159
    invoke-direct {v1, v0}, Lcom/maxmpz/audioplayer/preference/SkinExportSettingsPreference;-><init>(Landroid/content/Context;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1, v8}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1, v5}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setIndent(Z)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, v6}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setShowOwnDivider(Z)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 172
    .line 173
    .line 174
    new-instance v1, Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;

    .line 175
    .line 176
    invoke-direct {v1, v0}, Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;-><init>(Landroid/content/Context;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v8}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1, v5}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setIndent(Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v6}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setShowOwnDivider(Z)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 189
    .line 190
    .line 191
    :cond_5
    new-instance v1, Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;

    .line 192
    .line 193
    invoke-direct {v1, v0}, Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;-><init>(Landroid/content/Context;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1, v8, v3}, Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;->setSkinOptions(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, v5}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setIndent(Z)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v6}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setShowOwnDivider(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 206
    .line 207
    .line 208
    :cond_6
    return-object v3

    .line 209
    :goto_3
    const-string v3, ""

    .line 210
    .line 211
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 212
    .line 213
    .line 214
    return-object v2
.end method

.method public p(FFFFLandroid/graphics/PointF;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/v61;

    .line 4
    .line 5
    instance-of p2, p1, Landroid/view/View;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, Lׅ/ql0;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    check-cast p1, Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-float p1, p1

    .line 23
    iget p4, p5, Landroid/graphics/PointF;->x:F

    .line 24
    .line 25
    sub-float p4, p3, p4

    .line 26
    .line 27
    iget-object p5, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p5, Landroid/graphics/PointF;

    .line 30
    .line 31
    iget p5, p5, Landroid/graphics/PointF;->x:F

    .line 32
    .line 33
    sub-float/2addr p3, p5

    .line 34
    div-float/2addr p4, p1

    .line 35
    div-float/2addr p3, p1

    .line 36
    iget-boolean p1, p2, Lׅ/ql0;->B:Z

    .line 37
    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2, p4}, Lׅ/ql0;->О(F)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p2, p4, p3}, Lׅ/ql0;->p(FF)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public r(I)I
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/j41;

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lׅ/ra1;

    .line 12
    .line 13
    iget-object v2, v2, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    move v3, p1

    .line 20
    :goto_0
    if-ge v3, v2, :cond_3

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Lׅ/j41;->А(I)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    sub-int v4, v3, v4

    .line 27
    .line 28
    sub-int v4, p1, v4

    .line 29
    .line 30
    if-nez v4, :cond_2

    .line 31
    .line 32
    :goto_1
    invoke-virtual {v0, v3}, Lׅ/j41;->Х(I)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    return v3

    .line 42
    :cond_2
    add-int/2addr v3, v4

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    return v1
.end method

.method public resolvePathAndMayBeHandleIt(Ljava/lang/String;Z)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ar;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ar;->x:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const-string v0, ""

    .line 19
    .line 20
    invoke-static {p1}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_3

    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance p2, Ljava/io/File;

    .line 30
    .line 31
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :try_start_0
    invoke-virtual {p2}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 35
    .line 36
    .line 37
    move-result-object p2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception p1

    .line 40
    const-string v2, "RestPlaylists"

    .line 41
    .line 42
    invoke-static {v2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-virtual {p2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    move-object p1, v0

    .line 52
    :cond_1
    invoke-static {p1}, Lׅ/vp0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    if-nez p2, :cond_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move-object v0, p2

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    :goto_1
    invoke-static {p1}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-static {p2}, Lׅ/vp0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-static {p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    move-object p1, p2

    .line 78
    :goto_2
    invoke-static {p1}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {v0}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    const-string v0, "%"

    .line 87
    .line 88
    const-string v2, "/"

    .line 89
    .line 90
    invoke-static {v0, p1, v2, p2}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const-string p2, "SELECT _id FROM playlists WHERE playlist_path LIKE ? ESCAPE \'\\\'"

    .line 95
    .line 96
    filled-new-array {p1}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v1, p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const/4 p2, 0x0

    .line 105
    const-wide/16 v0, 0x0

    .line 106
    .line 107
    if-eqz p1, :cond_5

    .line 108
    .line 109
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_4

    .line 114
    .line 115
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 116
    .line 117
    .line 118
    move-result-wide v2

    .line 119
    goto :goto_3

    .line 120
    :cond_4
    move-wide v2, v0

    .line 121
    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 122
    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_5
    move-wide v2, v0

    .line 126
    :goto_4
    iget-object p1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p1, [J

    .line 129
    .line 130
    aput-wide v2, p1, p2

    .line 131
    .line 132
    cmp-long p1, v2, v0

    .line 133
    .line 134
    if-eqz p1, :cond_6

    .line 135
    .line 136
    const/4 p1, 0x1

    .line 137
    goto :goto_5

    .line 138
    :cond_6
    const/4 p1, -0x1

    .line 139
    :goto_5
    return p1
.end method

.method public s(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ra1;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public t()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ra1;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ls0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lׅ/j41;

    .line 19
    .line 20
    invoke-virtual {v1}, Lׅ/j41;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", hidden list:"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public u(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;)Ljava/io/File;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ta0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Lׅ/ta0;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    new-instance v0, Ljava/io/File;

    .line 13
    .line 14
    const-string v1, "lib"

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p1, v1, v2}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {v0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public v(Ljava/lang/CharSequence;IILׅ/i42;)Z
    .locals 9

    .line 1
    iget v0, p4, Lׅ/i42;->А:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v0, :cond_d

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/gy;

    .line 13
    .line 14
    invoke-virtual {p4}, Lׅ/i42;->B()Lׅ/lt0;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    const/16 v5, 0x8

    .line 19
    .line 20
    invoke-virtual {v4, v5}, Lׅ/dz1;->В(I)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    iget-object v6, v4, Lׅ/dz1;->A:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v6, Ljava/nio/ByteBuffer;

    .line 29
    .line 30
    iget v4, v4, Lׅ/dz1;->В:I

    .line 31
    .line 32
    add-int/2addr v5, v4

    .line 33
    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v4, 0x0

    .line 39
    :goto_0
    check-cast v0, Lׅ/rr;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v6, 0x17

    .line 47
    .line 48
    if-ge v5, v6, :cond_1

    .line 49
    .line 50
    if-le v4, v5, :cond_1

    .line 51
    .line 52
    :goto_1
    const/4 p1, 0x0

    .line 53
    goto/16 :goto_7

    .line 54
    .line 55
    :cond_1
    sget-object v4, Lׅ/rr;->B:Ljava/lang/ThreadLocal;

    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-nez v5, :cond_2

    .line 62
    .line 63
    new-instance v5, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    check-cast v4, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 78
    .line 79
    .line 80
    :goto_2
    if-ge p2, p3, :cond_3

    .line 81
    .line 82
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    add-int/lit8 p2, p2, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    iget-object p1, v0, Lׅ/rr;->В:Landroid/text/TextPaint;

    .line 93
    .line 94
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    sget-object p3, Lׅ/o21;->В:Ljava/lang/ThreadLocal;

    .line 99
    .line 100
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 101
    .line 102
    if-lt p3, v6, :cond_4

    .line 103
    .line 104
    invoke-static {p1, p2}, Lׅ/i2;->o(Landroid/text/TextPaint;Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    goto/16 :goto_7

    .line 109
    .line 110
    :cond_4
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    if-ne p3, v2, :cond_5

    .line 115
    .line 116
    invoke-virtual {p2, v3}, Ljava/lang/String;->charAt(I)C

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_5
    const-string v0, "\udb3f\udffd"

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    const-string v5, "m"

    .line 134
    .line 135
    invoke-virtual {p1, v5}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    const/4 v7, 0x0

    .line 144
    cmpl-float v8, v6, v7

    .line 145
    .line 146
    if-nez v8, :cond_6

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    invoke-virtual {p2, v3, v8}, Ljava/lang/String;->codePointCount(II)I

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-le v8, v2, :cond_9

    .line 158
    .line 159
    const/high16 v8, 0x40000000    # 2.0f

    .line 160
    .line 161
    mul-float v5, v5, v8

    .line 162
    .line 163
    cmpl-float v5, v6, v5

    .line 164
    .line 165
    if-lez v5, :cond_7

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_7
    const/4 v5, 0x0

    .line 169
    :goto_3
    if-ge v5, p3, :cond_8

    .line 170
    .line 171
    invoke-virtual {p2, v5}, Ljava/lang/String;->codePointAt(I)I

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    invoke-static {v8}, Ljava/lang/Character;->charCount(I)I

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    add-int/2addr v8, v5

    .line 180
    invoke-virtual {p1, p2, v5, v8}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;II)F

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    add-float/2addr v7, v5

    .line 185
    move v5, v8

    .line 186
    goto :goto_3

    .line 187
    :cond_8
    cmpl-float v5, v6, v7

    .line 188
    .line 189
    if-ltz v5, :cond_9

    .line 190
    .line 191
    :goto_4
    goto/16 :goto_1

    .line 192
    .line 193
    :cond_9
    cmpl-float v4, v6, v4

    .line 194
    .line 195
    if-eqz v4, :cond_a

    .line 196
    .line 197
    :goto_5
    const/4 p1, 0x1

    .line 198
    goto :goto_7

    .line 199
    :cond_a
    sget-object v4, Lׅ/o21;->В:Ljava/lang/ThreadLocal;

    .line 200
    .line 201
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    check-cast v5, Lׅ/p21;

    .line 206
    .line 207
    if-nez v5, :cond_b

    .line 208
    .line 209
    new-instance v5, Lׅ/p21;

    .line 210
    .line 211
    new-instance v6, Landroid/graphics/Rect;

    .line 212
    .line 213
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 214
    .line 215
    .line 216
    new-instance v7, Landroid/graphics/Rect;

    .line 217
    .line 218
    invoke-direct {v7}, Landroid/graphics/Rect;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-direct {v5, v6, v7}, Lׅ/p21;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_b
    iget-object v4, v5, Lׅ/p21;->В:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v4, Landroid/graphics/Rect;

    .line 231
    .line 232
    invoke-virtual {v4}, Landroid/graphics/Rect;->setEmpty()V

    .line 233
    .line 234
    .line 235
    iget-object v4, v5, Lׅ/p21;->B:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v4, Landroid/graphics/Rect;

    .line 238
    .line 239
    invoke-virtual {v4}, Landroid/graphics/Rect;->setEmpty()V

    .line 240
    .line 241
    .line 242
    :goto_6
    iget-object v4, v5, Lׅ/p21;->B:Ljava/lang/Object;

    .line 243
    .line 244
    iget-object v5, v5, Lׅ/p21;->В:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v5, Landroid/graphics/Rect;

    .line 247
    .line 248
    invoke-virtual {p1, v0, v3, v1, v5}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 249
    .line 250
    .line 251
    move-object v0, v4

    .line 252
    check-cast v0, Landroid/graphics/Rect;

    .line 253
    .line 254
    invoke-virtual {p1, p2, v3, p3, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v5, v4}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result p1

    .line 261
    xor-int/2addr p1, v2

    .line 262
    :goto_7
    iget p2, p4, Lׅ/i42;->А:I

    .line 263
    .line 264
    and-int/lit8 p2, p2, 0x4

    .line 265
    .line 266
    if-eqz p1, :cond_c

    .line 267
    .line 268
    or-int/lit8 p1, p2, 0x2

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_c
    or-int/lit8 p1, p2, 0x1

    .line 272
    .line 273
    :goto_8
    iput p1, p4, Lׅ/i42;->А:I

    .line 274
    .line 275
    :cond_d
    iget p1, p4, Lׅ/i42;->А:I

    .line 276
    .line 277
    and-int/lit8 p1, p1, 0x3

    .line 278
    .line 279
    if-ne p1, v1, :cond_e

    .line 280
    .line 281
    return v2

    .line 282
    :cond_e
    return v3
.end method

.method public w(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/ra1;

    .line 11
    .line 12
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    iget v1, p1, Lׅ/gb1;->Р:I

    .line 21
    .line 22
    const/4 v2, -0x1

    .line 23
    if-eq v1, v2, :cond_0

    .line 24
    .line 25
    iput v1, p1, Lׅ/gb1;->H:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v1, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 29
    .line 30
    sget-object v2, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getImportantForAccessibility()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, p1, Lׅ/gb1;->H:I

    .line 37
    .line 38
    :goto_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x4

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iput v2, p1, Lׅ/gb1;->Р:I

    .line 46
    .line 47
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    iget-object p1, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 54
    .line 55
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 56
    .line 57
    invoke-virtual {p1, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public x()V
    .locals 0

    .line 1
    return-void
.end method

.method public y()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/net/Uri;

    .line 4
    .line 5
    return-object v0
.end method

.method public z(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_e

    .line 12
    .line 13
    iget-object v0, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 14
    .line 15
    move-object v4, v0

    .line 16
    check-cast v4, Lׅ/ta0;

    .line 17
    .line 18
    iget-object v0, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v5, v0

    .line 21
    check-cast v5, Ljava/util/HashSet;

    .line 22
    .line 23
    invoke-virtual {v5, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto/16 :goto_f

    .line 30
    .line 31
    :cond_0
    :try_start_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {v3}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto/16 :goto_f

    .line 41
    .line 42
    :catch_0
    move-exception v0

    .line 43
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-virtual/range {p0 .. p2}, Lׅ/ls0;->u(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;)Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_1

    .line 55
    .line 56
    goto/16 :goto_e

    .line 57
    .line 58
    :cond_1
    const-string v6, "lib"

    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    invoke-virtual {v2, v6, v7}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual/range {p0 .. p2}, Lׅ/ls0;->u(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;)Ljava/io/File;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {v3}, Lׅ/ta0;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    new-instance v10, Lׅ/x91;

    .line 77
    .line 78
    invoke-direct {v10, v9}, Lׅ/x91;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6, v10}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    if-nez v6, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    array-length v9, v6

    .line 89
    const/4 v10, 0x0

    .line 90
    :goto_0
    if-ge v10, v9, :cond_4

    .line 91
    .line 92
    aget-object v11, v6, v10

    .line 93
    .line 94
    invoke-virtual {v11}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v12

    .line 98
    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v13

    .line 102
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    if-nez v12, :cond_3

    .line 107
    .line 108
    invoke-virtual {v11}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v11}, Ljava/io/File;->delete()Z

    .line 112
    .line 113
    .line 114
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_4
    :goto_1
    iget-object v6, v1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v6, Lׅ/ra0;

    .line 120
    .line 121
    sget-object v8, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 122
    .line 123
    array-length v9, v8

    .line 124
    if-lez v9, :cond_5

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_5
    sget-object v8, Landroid/os/Build;->CPU_ABI2:Ljava/lang/String;

    .line 128
    .line 129
    if-eqz v8, :cond_7

    .line 130
    .line 131
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 132
    .line 133
    .line 134
    move-result v9

    .line 135
    if-nez v9, :cond_6

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_6
    sget-object v9, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 139
    .line 140
    filled-new-array {v9, v8}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    goto :goto_3

    .line 145
    :cond_7
    :goto_2
    sget-object v8, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 146
    .line 147
    filled-new-array {v8}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    :goto_3
    invoke-static {v3}, Lׅ/ta0;->х(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    :try_start_1
    invoke-static {v2, v8, v9, v1}, Lׅ/ra0;->Н(Lcom/maxmpz/app/base/BaseApplication;[Ljava/lang/String;Ljava/lang/String;Lׅ/ls0;)Lׅ/g7;

    .line 159
    .line 160
    .line 161
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 162
    if-eqz v2, :cond_c

    .line 163
    .line 164
    iget-object v8, v2, Lׅ/g7;->A:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v8, Ljava/util/zip/ZipFile;

    .line 167
    .line 168
    const/4 v9, 0x0

    .line 169
    :goto_4
    add-int/lit8 v10, v9, 0x1

    .line 170
    .line 171
    const/4 v11, 0x5

    .line 172
    if-ge v9, v11, :cond_b

    .line 173
    .line 174
    :try_start_2
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 175
    .line 176
    .line 177
    move-result v9
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_8
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 178
    if-nez v9, :cond_8

    .line 179
    .line 180
    :try_start_3
    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z

    .line 181
    .line 182
    .line 183
    move-result v9
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 184
    if-nez v9, :cond_8

    .line 185
    .line 186
    :goto_5
    move-object/from16 p1, v8

    .line 187
    .line 188
    goto/16 :goto_d

    .line 189
    .line 190
    :catchall_0
    move-exception v0

    .line 191
    move-object v6, v2

    .line 192
    goto/16 :goto_10

    .line 193
    .line 194
    :catch_1
    nop

    .line 195
    goto :goto_5

    .line 196
    :cond_8
    :try_start_4
    iget-object v9, v2, Lׅ/g7;->X:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v9, Ljava/util/zip/ZipEntry;

    .line 199
    .line 200
    invoke-virtual {v8, v9}, Ljava/util/zip/ZipFile;->getInputStream(Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;

    .line 201
    .line 202
    .line 203
    move-result-object v9
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_6
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 204
    :try_start_5
    new-instance v11, Ljava/io/FileOutputStream;

    .line 205
    .line 206
    invoke-direct {v11, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_5
    .catch Ljava/io/FileNotFoundException; {:try_start_5 .. :try_end_5} :catch_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 207
    .line 208
    .line 209
    const/high16 v12, 0x10000

    .line 210
    .line 211
    :try_start_6
    new-array v12, v12, [B

    .line 212
    .line 213
    const-wide/16 v13, 0x0

    .line 214
    .line 215
    :goto_6
    invoke-virtual {v9, v12}, Ljava/io/InputStream;->read([B)I

    .line 216
    .line 217
    .line 218
    move-result v15

    .line 219
    const/4 v6, -0x1

    .line 220
    if-ne v15, v6, :cond_a

    .line 221
    .line 222
    invoke-virtual {v11}, Ljava/io/OutputStream;->flush()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v11}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    invoke-virtual {v6}, Ljava/io/FileDescriptor;->sync()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 233
    .line 234
    .line 235
    move-result-wide v17
    :try_end_6
    .catch Ljava/io/FileNotFoundException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 236
    cmp-long v6, v13, v17

    .line 237
    .line 238
    if-eqz v6, :cond_9

    .line 239
    .line 240
    :try_start_7
    invoke-static {v9}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 241
    .line 242
    .line 243
    invoke-static {v11}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 244
    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_9
    invoke-static {v9}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 248
    .line 249
    .line 250
    invoke-static {v11}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 251
    .line 252
    .line 253
    const/4 v6, 0x1

    .line 254
    invoke-virtual {v0, v6, v7}, Ljava/io/File;->setReadable(ZZ)Z

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v6, v7}, Ljava/io/File;->setExecutable(ZZ)Z

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0, v6}, Ljava/io/File;->setWritable(Z)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 261
    .line 262
    .line 263
    :try_start_8
    invoke-virtual {v8}, Ljava/util/zip/ZipFile;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_9

    .line 264
    .line 265
    .line 266
    goto :goto_e

    .line 267
    :catchall_1
    move-exception v0

    .line 268
    move-object v6, v9

    .line 269
    move-object/from16 v16, v11

    .line 270
    .line 271
    goto :goto_a

    .line 272
    :catch_2
    move-object/from16 p1, v8

    .line 273
    .line 274
    goto :goto_c

    .line 275
    :catch_3
    move-object/from16 p1, v8

    .line 276
    .line 277
    goto :goto_c

    .line 278
    :cond_a
    :try_start_9
    invoke-virtual {v11, v12, v7, v15}, Ljava/io/OutputStream;->write([BII)V
    :try_end_9
    .catch Ljava/io/FileNotFoundException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 279
    .line 280
    .line 281
    move-object/from16 p1, v8

    .line 282
    .line 283
    int-to-long v7, v15

    .line 284
    add-long/2addr v13, v7

    .line 285
    move-object/from16 v8, p1

    .line 286
    .line 287
    const/4 v7, 0x0

    .line 288
    goto :goto_6

    .line 289
    :catchall_2
    move-exception v0

    .line 290
    move-object v6, v9

    .line 291
    :goto_7
    const/16 v16, 0x0

    .line 292
    .line 293
    goto :goto_a

    .line 294
    :catch_4
    move-object/from16 p1, v8

    .line 295
    .line 296
    :goto_8
    const/4 v11, 0x0

    .line 297
    goto :goto_c

    .line 298
    :catch_5
    move-object/from16 p1, v8

    .line 299
    .line 300
    :goto_9
    const/4 v11, 0x0

    .line 301
    goto :goto_c

    .line 302
    :catchall_3
    move-exception v0

    .line 303
    const/4 v6, 0x0

    .line 304
    goto :goto_7

    .line 305
    :catch_6
    move-object/from16 p1, v8

    .line 306
    .line 307
    const/4 v9, 0x0

    .line 308
    goto :goto_8

    .line 309
    :catch_7
    move-object/from16 p1, v8

    .line 310
    .line 311
    const/4 v9, 0x0

    .line 312
    goto :goto_9

    .line 313
    :goto_a
    :try_start_a
    invoke-static {v6}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 314
    .line 315
    .line 316
    invoke-static/range {v16 .. v16}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 317
    .line 318
    .line 319
    throw v0

    .line 320
    :goto_b
    invoke-static {v11}, Lׅ/ra0;->K(Ljava/io/Closeable;)V

    .line 321
    .line 322
    .line 323
    goto :goto_d

    .line 324
    :goto_c
    invoke-static {v9}, Lׅ/ra0;->K(Ljava/io/Closeable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 325
    .line 326
    .line 327
    goto :goto_b

    .line 328
    :catch_8
    move-object/from16 p1, v8

    .line 329
    .line 330
    nop

    .line 331
    :goto_d
    move-object/from16 v8, p1

    .line 332
    .line 333
    move v9, v10

    .line 334
    const/4 v7, 0x0

    .line 335
    goto/16 :goto_4

    .line 336
    .line 337
    :cond_b
    move-object/from16 p1, v8

    .line 338
    .line 339
    :try_start_b
    invoke-virtual/range {p1 .. p1}, Ljava/util/zip/ZipFile;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_9

    .line 340
    .line 341
    .line 342
    :catch_9
    :goto_e
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    invoke-static {v0}, Ljava/lang/System;->load(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v5, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    :goto_f
    return-void

    .line 356
    :cond_c
    :try_start_c
    new-instance v0, Lcom/getkeepsafe/relinker/MissingLibraryException;

    .line 357
    .line 358
    invoke-direct {v0, v9}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 362
    :catchall_4
    move-exception v0

    .line 363
    const/4 v6, 0x0

    .line 364
    :goto_10
    if-eqz v6, :cond_d

    .line 365
    .line 366
    :try_start_d
    iget-object v2, v6, Lׅ/g7;->A:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast v2, Ljava/util/zip/ZipFile;

    .line 369
    .line 370
    invoke-virtual {v2}, Ljava/util/zip/ZipFile;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_a

    .line 371
    .line 372
    .line 373
    :catch_a
    :cond_d
    throw v0

    .line 374
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 375
    .line 376
    const-string v2, "Given library is either null or empty"

    .line 377
    .line 378
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    throw v0
.end method

.method public В()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public К(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Н(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    const-string v1, " AND "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    :cond_0
    const/16 v1, 0x28

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 p1, 0x29

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public Р(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ra1;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    if-gez p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, p2}, Lׅ/ls0;->r(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    :goto_0
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Lׅ/j41;

    .line 21
    .line 22
    invoke-virtual {v1, p2, p4}, Lׅ/j41;->X(IZ)V

    .line 23
    .line 24
    .line 25
    if-eqz p4, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lׅ/ls0;->w(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 31
    .line 32
    .line 33
    move-result-object p4

    .line 34
    if-eqz p4, :cond_4

    .line 35
    .line 36
    invoke-virtual {p4}, Lׅ/gb1;->x()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p4}, Lׅ/gb1;->K()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    new-instance p2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string p3, "Called attach on a child which is not detached: "

    .line 54
    .line 55
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :cond_3
    :goto_1
    iget v1, p4, Lׅ/gb1;->x:I

    .line 77
    .line 78
    and-int/lit16 v1, v1, -0x101

    .line 79
    .line 80
    iput v1, p4, Lׅ/gb1;->x:I

    .line 81
    .line 82
    :cond_4
    invoke-static {v0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->В(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public С()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/preference/Preference;

    .line 4
    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-le v1, v2, :cond_0

    .line 10
    .line 11
    sget-boolean v1, Lׅ/p31;->А:Z

    .line 12
    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    sget-wide v3, Lׅ/ls0;->Р:J

    .line 20
    .line 21
    sub-long/2addr v1, v3

    .line 22
    const-wide/16 v3, 0x1f4

    .line 23
    .line 24
    cmp-long v5, v1, v3

    .line 25
    .line 26
    if-gez v5, :cond_1

    .line 27
    .line 28
    sget-object v1, Lׅ/ls0;->P:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    sget-wide v3, Lׅ/ls0;->Р:J

    .line 45
    .line 46
    sub-long/2addr v1, v3

    .line 47
    const-wide/16 v3, 0x12c

    .line 48
    .line 49
    cmp-long v5, v1, v3

    .line 50
    .line 51
    if-gez v5, :cond_3

    .line 52
    .line 53
    :cond_2
    const/4 v0, 0x1

    .line 54
    return v0

    .line 55
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 56
    .line 57
    .line 58
    move-result-wide v1

    .line 59
    sput-wide v1, Lׅ/ls0;->Р:J

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lׅ/ls0;->P:Ljava/lang/String;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    return v0
.end method

.method public о()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ql0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/ql0;->А()V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method

.method public р([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    :cond_0
    move-object p1, v0

    .line 8
    :cond_1
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    if-nez v2, :cond_2

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-eqz p2, :cond_4

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v5, :cond_3

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_3
    const/4 v3, 0x0

    .line 33
    :cond_4
    :goto_1
    if-eqz v2, :cond_5

    .line 34
    .line 35
    if-nez v3, :cond_9

    .line 36
    .line 37
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const/16 v5, 0x29

    .line 43
    .line 44
    const/16 v6, 0x28

    .line 45
    .line 46
    if-nez v2, :cond_6

    .line 47
    .line 48
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    :cond_6
    if-nez v2, :cond_7

    .line 58
    .line 59
    if-nez v3, :cond_7

    .line 60
    .line 61
    const-string v1, " AND "

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    :cond_7
    if-nez v3, :cond_8

    .line 67
    .line 68
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    :cond_9
    iget-object p2, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p2, Ljava/lang/String;

    .line 84
    .line 85
    if-eqz p3, :cond_a

    .line 86
    .line 87
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    :cond_a
    new-instance v1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const/16 v2, 0x78

    .line 94
    .line 95
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 96
    .line 97
    .line 98
    const-string v2, "SELECT "

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    if-eqz p1, :cond_f

    .line 104
    .line 105
    array-length v2, p1

    .line 106
    if-nez v2, :cond_b

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_b
    array-length v2, p1

    .line 110
    :goto_2
    if-ge v4, v2, :cond_e

    .line 111
    .line 112
    aget-object v3, p1, v4

    .line 113
    .line 114
    if-eqz v3, :cond_d

    .line 115
    .line 116
    if-lez v4, :cond_c

    .line 117
    .line 118
    const-string v5, ", "

    .line 119
    .line 120
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    :cond_c
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    :cond_d
    add-int/lit8 v4, v4, 0x1

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_e
    const/16 p1, 0x20

    .line 130
    .line 131
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_f
    :goto_3
    const-string p1, "* "

    .line 136
    .line 137
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    :goto_4
    const-string p1, "FROM "

    .line 141
    .line 142
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string p1, " WHERE "

    .line 149
    .line 150
    invoke-static {v1, p1, v0}, Lׅ/pl2;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string p1, " GROUP BY "

    .line 154
    .line 155
    invoke-static {v1, p1, p3}, Lׅ/pl2;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-string p1, " ORDER BY "

    .line 159
    .line 160
    invoke-static {v1, p1, p4}, Lׅ/pl2;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    const-string p1, " LIMIT "

    .line 164
    .line 165
    invoke-static {v1, p1, p5}, Lׅ/pl2;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    return-object p1
.end method

.method public у(ILandroid/view/View;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ra1;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    if-gez p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/ls0;->r(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    :goto_0
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Lׅ/j41;

    .line 21
    .line 22
    invoke-virtual {v1, p1, p3}, Lׅ/j41;->X(IZ)V

    .line 23
    .line 24
    .line 25
    if-eqz p3, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p2}, Lׅ/ls0;->w(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {v0, p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 34
    .line 35
    .line 36
    return-void
.end method
