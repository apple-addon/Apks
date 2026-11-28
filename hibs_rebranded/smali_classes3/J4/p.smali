.class public LJ4/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static A:I = 0x0

.field public static B:I = 0x0

.field public static final C:I = 0x0

.field public static final D:I = 0x1

.field public static final E:I = 0x2

.field public static final F:I = 0x3

.field public static final G:I = 0x1

.field public static final H:I = 0x2

.field public static final I:I = 0x3

.field public static final J:I = 0x4

.field public static final K:I = 0x5

.field public static L:Ljava/lang/String; = null

.field public static final M:Ljava/lang/String; = "buttonId"

.field public static N:Z = false

.field public static O:Z = false

.field public static final u:Lorg/apache/log4j/Logger;

.field public static v:Landroid/app/Notification$Builder; = null

.field public static w:Landroid/app/Notification$Builder; = null

.field public static x:LJ4/p; = null

.field public static final y:Ljava/lang/String; = "HiByMusicPlayBar"

.field public static z:I


# instance fields
.field public a:[I

.field public b:[I

.field public c:Landroid/content/Context;

.field public d:Z

.field public e:Z

.field public f:Landroid/os/Handler;

.field public final g:LR4/g;

.field public final h:LJ4/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ4/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public i:I

.field public j:Landroid/widget/RemoteViews;

.field public k:Landroid/widget/RemoteViews;

.field public l:Z

.field public m:Z

.field public n:I

.field public o:I

.field public p:Z

.field public q:Landroid/content/Intent;

.field public r:Lcom/auraudio/music/service/HibyService;

.field public s:Landroid/app/Notification$Builder;

.field public t:Landroid/app/Notification$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LJ4/p;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LJ4/p;->u:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/16 v0, 0x37

    .line 10
    .line 11
    sput v0, LJ4/p;->z:I

    .line 12
    .line 13
    const/16 v0, 0x3fb

    .line 14
    .line 15
    sput v0, LJ4/p;->A:I

    .line 16
    .line 17
    const/16 v0, 0x3f1

    .line 18
    .line 19
    sput v0, LJ4/p;->B:I

    .line 20
    .line 21
    const-string v0, "ACTION_MEDIA_BUTTON"

    .line 22
    .line 23
    sput-object v0, LJ4/p;->L:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    sput-boolean v0, LJ4/p;->N:Z

    .line 27
    .line 28
    sput-boolean v0, LJ4/p;->O:Z

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LJ4/p;->d:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, LJ4/p;->e:Z

    .line 9
    .line 10
    new-instance v1, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, LJ4/p;->f:Landroid/os/Handler;

    .line 20
    .line 21
    new-instance v1, LR4/g;

    .line 22
    .line 23
    invoke-direct {v1}, LR4/g;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, LJ4/p;->g:LR4/g;

    .line 27
    .line 28
    new-instance v1, LJ4/q;

    .line 29
    .line 30
    new-instance v2, LJ4/n;

    .line 31
    .line 32
    invoke-direct {v2}, LJ4/n;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, v2}, LJ4/q;-><init>(LJ4/q$b;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, LJ4/p;->h:LJ4/q;

    .line 39
    .line 40
    const/4 v1, -0x1

    .line 41
    iput v1, p0, LJ4/p;->i:I

    .line 42
    .line 43
    iput-boolean v0, p0, LJ4/p;->l:Z

    .line 44
    .line 45
    iput-boolean v0, p0, LJ4/p;->m:Z

    .line 46
    .line 47
    iput v0, p0, LJ4/p;->n:I

    .line 48
    .line 49
    iput v0, p0, LJ4/p;->o:I

    .line 50
    .line 51
    iput-boolean v0, p0, LJ4/p;->p:Z

    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 58
    .line 59
    return-void
.end method

.method public static H(Landroid/content/Context;)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    :try_start_0
    const-string v3, "notification"

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroid/app/NotificationManager;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const-string v4, "getService"

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    new-array v6, v5, [Ljava/lang/Class;

    .line 32
    .line 33
    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 38
    .line 39
    .line 40
    new-array v4, v5, [Ljava/lang/Object;

    .line 41
    .line 42
    invoke-virtual {v3, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const/4 v3, 0x2

    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const-string v6, "areNotificationsEnabledForPackage"

    .line 54
    .line 55
    new-array v7, v3, [Ljava/lang/Class;

    .line 56
    .line 57
    const-class v8, Ljava/lang/String;

    .line 58
    .line 59
    aput-object v8, v7, v5

    .line 60
    .line 61
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 62
    .line 63
    aput-object v8, v7, v2

    .line 64
    .line 65
    invoke-virtual {v4, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const/4 v4, 0x0

    .line 74
    :goto_0
    new-array v3, v3, [Ljava/lang/Object;

    .line 75
    .line 76
    aput-object v1, v3, v5

    .line 77
    .line 78
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    aput-object v0, v3, v2

    .line 83
    .line 84
    invoke-virtual {v4, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    .line 92
    .line 93
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    return p0

    .line 95
    :catch_0
    return v2
.end method

.method public static I(Landroid/content/Context;)Z
    .locals 10

    .line 1
    const-string v0, "appops"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/AppOpsManager;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget v1, v1, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    :try_start_0
    const-class v3, Landroid/app/AppOpsManager;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "checkOpNoThrow"

    .line 35
    .line 36
    const/4 v5, 0x3

    .line 37
    new-array v6, v5, [Ljava/lang/Class;

    .line 38
    .line 39
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    aput-object v7, v6, v8

    .line 43
    .line 44
    aput-object v7, v6, v2

    .line 45
    .line 46
    const-class v7, Ljava/lang/String;

    .line 47
    .line 48
    const/4 v9, 0x2

    .line 49
    aput-object v7, v6, v9

    .line 50
    .line 51
    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const-string v6, "OP_POST_NOTIFICATION"

    .line 56
    .line 57
    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const-class v6, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v3, v6}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    new-array v5, v5, [Ljava/lang/Object;

    .line 73
    .line 74
    aput-object v3, v5, v8

    .line 75
    .line 76
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    aput-object v1, v5, v2

    .line 81
    .line 82
    aput-object p0, v5, v9

    .line 83
    .line 84
    invoke-virtual {v4, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    if-nez p0, :cond_0

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    const/4 v2, 0x0

    .line 98
    :goto_0
    return v2

    .line 99
    :catch_0
    move-exception p0

    .line 100
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    return v2
.end method

.method public static K(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, LJ4/p;->H(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-static {p0}, LJ4/p;->I(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static synthetic M(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/graphics/Bitmap;->sameAs(Landroid/graphics/Bitmap;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    return p0
.end method

.method public static Q(Z)V
    .locals 0

    .line 1
    sput-boolean p0, LJ4/p;->O:Z

    .line 2
    .line 3
    return-void
.end method

.method public static R(Z)V
    .locals 0

    .line 1
    sput-boolean p0, LJ4/p;->N:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, LJ4/p;->x:LJ4/p;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LJ4/p;->g:LR4/g;

    .line 10
    .line 11
    invoke-virtual {p0}, LR4/g;->b()V

    .line 12
    .line 13
    .line 14
    sget-object p0, LJ4/p;->x:LJ4/p;

    .line 15
    .line 16
    iget-object p0, p0, LJ4/p;->h:LJ4/q;

    .line 17
    .line 18
    invoke-virtual {p0}, LJ4/q;->a()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static synthetic a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LJ4/p;->M(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(LJ4/p;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->O(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LJ4/p;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->N(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LJ4/p;LR4/g$b;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->E(LR4/g$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(LJ4/p;LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, LJ4/p;->Y(LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LJ4/p;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LJ4/p;Lcom/auraudio/music/service/HibyService;)Lcom/auraudio/music/service/HibyService;
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/p;->r:Lcom/auraudio/music/service/HibyService;

    .line 2
    .line 3
    return-object p1
.end method

.method public static n(Landroid/view/ViewGroup;)I
    .locals 6

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {v0}, Ljava/util/LinkedList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-lez v2, :cond_3

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroid/view/ViewGroup;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_1
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-ge v3, v4, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    instance-of v4, v4, Landroid/view/ViewGroup;

    .line 35
    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Landroid/view/ViewGroup;

    .line 43
    .line 44
    invoke-virtual {v0, v4}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_0
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    instance-of v4, v4, Landroid/widget/TextView;

    .line 53
    .line 54
    if-eqz v4, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-virtual {v4}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    const/4 v5, -0x1

    .line 67
    if-eq v4, v5, :cond_1

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    :cond_1
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-virtual {v0, v2}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    return v1
.end method

.method public static s()LJ4/p;
    .locals 2

    .line 1
    sget-object v0, LJ4/p;->x:LJ4/p;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LJ4/p;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LJ4/p;->x:LJ4/p;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LJ4/p;

    .line 13
    .line 14
    invoke-direct {v1}, LJ4/p;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LJ4/p;->x:LJ4/p;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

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
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, LJ4/p;->x:LJ4/p;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public final A(Landroid/content/Context;Z)I
    .locals 2

    .line 1
    iget v0, p0, LJ4/p;->i:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LJ4/p;->G(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_2

    .line 13
    .line 14
    iget-object p1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LJ4/p;->F(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    if-eqz p2, :cond_1

    .line 24
    .line 25
    const p1, 0x7f080434

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const p1, 0x7f080436

    .line 30
    .line 31
    .line 32
    :goto_0
    return p1

    .line 33
    :cond_2
    :goto_1
    if-eqz p2, :cond_3

    .line 34
    .line 35
    const p1, 0x7f080433

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_3
    const p1, 0x7f080435

    .line 40
    .line 41
    .line 42
    :goto_2
    return p1
.end method

.method public final B(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.MAIN"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "android.intent.category.LAUNCHER"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    new-instance v1, Landroid/content/ComponentName;

    .line 14
    .line 15
    const-class v2, Lcom/auraudio/music/Activity/StartActivity;

    .line 16
    .line 17
    invoke-direct {v1, p1, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const/high16 v1, 0x10200000

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    const/16 v2, 0x1f

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    if-lt v1, v2, :cond_0

    .line 34
    .line 35
    const/high16 v1, 0xa000000

    .line 36
    .line 37
    invoke-static {p1, v3, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_0
    const/high16 v1, 0x8000000

    .line 43
    .line 44
    invoke-static {p1, v3, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public C(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)LJ4/q$c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ")",
            "LJ4/q$c<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, LJ4/p;->h:LJ4/q;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1, p1}, LJ4/q;->b(Ljava/lang/String;Ljava/lang/Object;)LJ4/q$c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    return-object p1
.end method

.method public final D()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/p;->a:[I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d0240

    .line 6
    .line 7
    .line 8
    const v1, 0x7f0d023e

    .line 9
    .line 10
    .line 11
    const v2, 0x7f0d023f

    .line 12
    .line 13
    .line 14
    const v3, 0x7f0d023d

    .line 15
    .line 16
    .line 17
    filled-new-array {v2, v3, v0, v1}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LJ4/p;->a:[I

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, LJ4/p;->b:[I

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const v0, 0x7f0d0243

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0d0244

    .line 31
    .line 32
    .line 33
    const v2, 0x7f0d0242

    .line 34
    .line 35
    .line 36
    const v3, 0x7f0d0241

    .line 37
    .line 38
    .line 39
    filled-new-array {v2, v3, v0, v1}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, LJ4/p;->b:[I

    .line 44
    .line 45
    :cond_1
    iget v0, p0, LJ4/p;->i:I

    .line 46
    .line 47
    invoke-virtual {p0, v0}, LJ4/p;->t(I)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    new-instance v1, Landroid/widget/RemoteViews;

    .line 52
    .line 53
    iget-object v2, p0, LJ4/p;->c:Landroid/content/Context;

    .line 54
    .line 55
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    iget-object v3, p0, LJ4/p;->a:[I

    .line 60
    .line 61
    aget v3, v3, v0

    .line 62
    .line 63
    invoke-direct {v1, v2, v3}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    iput-object v1, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 67
    .line 68
    new-instance v1, Landroid/widget/RemoteViews;

    .line 69
    .line 70
    iget-object v2, p0, LJ4/p;->c:Landroid/content/Context;

    .line 71
    .line 72
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    iget-object v3, p0, LJ4/p;->b:[I

    .line 77
    .line 78
    aget v0, v3, v0

    .line 79
    .line 80
    invoke-direct {v1, v2, v0}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    iput-object v1, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 84
    .line 85
    new-instance v0, Landroid/content/ComponentName;

    .line 86
    .line 87
    iget-object v1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-class v2, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;

    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v1, Landroid/content/Intent;

    .line 103
    .line 104
    sget-object v2, LJ4/p;->L:Ljava/lang/String;

    .line 105
    .line 106
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 113
    .line 114
    const/4 v2, 0x1

    .line 115
    invoke-virtual {p0, v0, v2, v1}, LJ4/p;->z(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v2, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 120
    .line 121
    const v3, 0x7f0a083a

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 128
    .line 129
    invoke-virtual {v2, v3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 133
    .line 134
    const/4 v2, 0x2

    .line 135
    invoke-virtual {p0, v0, v2, v1}, LJ4/p;->z(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget-object v2, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 140
    .line 141
    const v3, 0x7f0a0839

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 145
    .line 146
    .line 147
    iget-object v2, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 148
    .line 149
    invoke-virtual {v2, v3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 153
    .line 154
    const/4 v2, 0x3

    .line 155
    invoke-virtual {p0, v0, v2, v1}, LJ4/p;->z(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    iget-object v2, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 160
    .line 161
    const v3, 0x7f0a083b

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2, v3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 165
    .line 166
    .line 167
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 168
    .line 169
    const/4 v2, 0x4

    .line 170
    invoke-virtual {p0, v0, v2, v1}, LJ4/p;->z(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    iget-object v1, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 175
    .line 176
    const v2, 0x7f0a0837

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v2, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 180
    .line 181
    .line 182
    iget-object v1, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 183
    .line 184
    invoke-virtual {v1, v2, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 185
    .line 186
    .line 187
    return-void
.end method

.method public final E(LR4/g$b;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LJ4/p;->g:LR4/g;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    :goto_0
    invoke-virtual {v1, p1, v2, v0}, LR4/g;->c(LR4/g$b;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public final F(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget p1, p1, Landroid/content/res/Configuration;->uiMode:I

    .line 10
    .line 11
    and-int/lit8 p1, p1, 0x30

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1
.end method

.method public final G(Landroid/content/Context;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LJ4/p;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/high16 v0, -0x1000000

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LJ4/p;->x(Landroid/content/Context;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, v0, p1}, LJ4/p;->L(II)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x1

    .line 16
    xor-int/2addr p1, v0

    .line 17
    iput-boolean p1, p0, LJ4/p;->m:Z

    .line 18
    .line 19
    iput-boolean v0, p0, LJ4/p;->l:Z

    .line 20
    .line 21
    :cond_0
    iget-boolean p1, p0, LJ4/p;->m:Z

    .line 22
    .line 23
    return p1
.end method

.method public final J()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->isFavorite()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final L(II)Z
    .locals 3

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    or-int/2addr p2, v0

    .line 5
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p2}, Landroid/graphics/Color;->red(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v0, v1

    .line 14
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-static {p2}, Landroid/graphics/Color;->green(I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    sub-int/2addr v1, v2

    .line 23
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-static {p2}, Landroid/graphics/Color;->blue(I)I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    sub-int/2addr p1, p2

    .line 32
    mul-int v0, v0, v0

    .line 33
    .line 34
    mul-int v1, v1, v1

    .line 35
    .line 36
    add-int/2addr v0, v1

    .line 37
    mul-int p1, p1, p1

    .line 38
    .line 39
    add-int/2addr v0, p1

    .line 40
    int-to-double p1, v0

    .line 41
    invoke-static {p1, p2}, Ljava/lang/Math;->sqrt(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide p1

    .line 45
    const-wide v0, 0x4066800000000000L    # 180.0

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    cmpg-double v2, p1, v0

    .line 51
    .line 52
    if-gez v2, :cond_0

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 p1, 0x0

    .line 57
    :goto_0
    return p1
.end method

.method public final synthetic N(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->Z(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic O(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public P(Landroid/content/Context;Ljava/lang/String;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    .line 4
    const/16 v2, 0x1a

    .line 5
    .line 6
    const/4 v3, 0x2

    .line 7
    if-lt v1, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "HiByMusicPlayBar"

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {v1, v2}, Lt/f;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    invoke-static {}, LJ4/b;->a()V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, LJ4/p;->c:Landroid/content/Context;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const v5, 0x7f13008a

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {v2, v4, v3}, Lt/k;->a(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-static {v4, v0}, LJ4/d;->a(Landroid/app/NotificationChannel;Z)V

    .line 44
    .line 45
    .line 46
    invoke-static {v1, v4}, Lt/h;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-static {p1, v2}, LJ4/l;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iput-object v1, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-instance v1, Landroid/app/Notification$Builder;

    .line 57
    .line 58
    invoke-direct {v1, p1}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    iput-object v1, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 62
    .line 63
    :goto_0
    iget-object v1, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 64
    .line 65
    const v2, 0x7f080392

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 72
    .line 73
    const-string v2, "HibyLink"

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const v4, 0x7f08008a

    .line 85
    .line 86
    .line 87
    invoke-static {v2, v4}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    .line 92
    .line 93
    .line 94
    iget-object v1, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const v4, 0x7f130300

    .line 101
    .line 102
    .line 103
    const/4 v5, 0x1

    .line 104
    new-array v5, v5, [Ljava/lang/Object;

    .line 105
    .line 106
    aput-object p2, v5, v0

    .line 107
    .line 108
    invoke-virtual {v2, v4, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {v1, p2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 113
    .line 114
    .line 115
    iget-object p2, p0, LJ4/p;->t:Landroid/app/Notification$Builder;

    .line 116
    .line 117
    invoke-virtual {p2}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iput v3, p2, Landroid/app/Notification;->flags:I

    .line 122
    .line 123
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    sget v0, LJ4/p;->A:I

    .line 128
    .line 129
    invoke-virtual {p1, v0, p2}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public S(Landroid/content/Context;)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LJ4/p;->q(Landroid/content/Context;)Landroid/app/Notification$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 12
    .line 13
    const/16 v1, 0x64

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v1, v2, v2}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const v3, 0x7f130225

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, "%"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget v0, LJ4/p;->B:I

    .line 55
    .line 56
    iget-object v1, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 57
    .line 58
    invoke-virtual {v1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v0, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public declared-synchronized T(Landroid/app/Activity;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    .line 4
    const/16 v1, 0x1a

    .line 5
    .line 6
    if-lt v0, v1, :cond_7

    .line 7
    .line 8
    invoke-virtual {p0}, LJ4/p;->v()Landroid/app/Notification;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    new-instance v3, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v4, "###notification: "

    .line 18
    .line 19
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v4, " ,isBackGround: "

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    sget-boolean v4, LJ4/p;->O:Z

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    if-eqz v2, :cond_7

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_7

    .line 53
    .line 54
    iget-object v3, p0, LJ4/p;->r:Lcom/auraudio/music/service/HibyService;

    .line 55
    .line 56
    if-nez v3, :cond_6

    .line 57
    .line 58
    sget-boolean v2, LJ4/p;->O:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return-void

    .line 64
    :cond_0
    :try_start_1
    new-instance v2, Landroid/content/Intent;

    .line 65
    .line 66
    iget-object v3, p0, LJ4/p;->c:Landroid/content/Context;

    .line 67
    .line 68
    const-class v4, Lcom/auraudio/music/service/HibyService;

    .line 69
    .line 70
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    .line 72
    .line 73
    if-lt v0, v1, :cond_3

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    :try_start_2
    invoke-static {p1, v2}, LJ4/e;->a(Landroid/app/Activity;Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto/16 :goto_4

    .line 83
    .line 84
    :catch_0
    move-exception v0

    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 87
    .line 88
    invoke-static {v0, v2}, LM0/a;->a(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :goto_0
    :try_start_3
    sget-object v1, LJ4/p;->u:Lorg/apache/log4j/Logger;

    .line 93
    .line 94
    new-instance v3, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v4, "Failed to start foreground service: "

    .line 100
    .line 101
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    if-eqz p1, :cond_2

    .line 119
    .line 120
    invoke-virtual {p1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :catch_1
    move-exception p1

    .line 125
    goto :goto_2

    .line 126
    :cond_2
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 127
    .line 128
    invoke-virtual {v0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    if-eqz p1, :cond_4

    .line 133
    .line 134
    invoke-virtual {p1, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_4
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 139
    .line 140
    invoke-virtual {v0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 141
    .line 142
    .line 143
    :goto_1
    new-instance v0, LJ4/p$c;

    .line 144
    .line 145
    invoke-direct {v0, p0}, LJ4/p$c;-><init>(LJ4/p;)V

    .line 146
    .line 147
    .line 148
    const/4 v1, 0x1

    .line 149
    if-eqz p1, :cond_5

    .line 150
    .line 151
    invoke-virtual {p1, v2, v0, v1}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_5
    iget-object p1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 156
    .line 157
    invoke-virtual {p1, v2, v0, v1}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :goto_2
    :try_start_4
    sget-object v0, LJ4/p;->u:Lorg/apache/log4j/Logger;

    .line 162
    .line 163
    new-instance v1, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    const-string v2, "Failed to start foreground service: "

    .line 169
    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 185
    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_6
    :try_start_5
    invoke-virtual {v3, p1, v2}, Lcom/auraudio/music/service/HibyService;->c(Landroid/app/Activity;Landroid/app/Notification;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 189
    .line 190
    .line 191
    goto :goto_3

    .line 192
    :catch_2
    move-exception p1

    .line 193
    :try_start_6
    sget-object v0, LJ4/p;->u:Lorg/apache/log4j/Logger;

    .line 194
    .line 195
    new-instance v1, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v2, "Failed to update foreground service: "

    .line 201
    .line 202
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 217
    .line 218
    .line 219
    :cond_7
    :goto_3
    monitor-exit p0

    .line 220
    return-void

    .line 221
    :goto_4
    monitor-exit p0

    .line 222
    throw p1
.end method

.method public U()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/p;->r:Lcom/auraudio/music/service/HibyService;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/service/HibyService;->d()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LJ4/p;->r:Lcom/auraudio/music/service/HibyService;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public V()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, LJ4/p;->a0(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public W(Landroid/content/Context;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LJ4/p;->q(Landroid/content/Context;)Landroid/app/Notification$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 10
    .line 11
    :cond_0
    if-lez p2, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 14
    .line 15
    const/16 v1, 0x64

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, p2, v2}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const v2, 0x7f130225

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p2, "%"

    .line 41
    .line 42
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {v0, p2}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object p2, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const/16 v0, 0x3ea

    .line 63
    .line 64
    invoke-virtual {p1, v0, p2}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void
.end method

.method public X(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    const v1, 0x7f130210

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget v0, LJ4/p;->B:I

    .line 18
    .line 19
    iget-object v1, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1, v0, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final Y(LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    move-object/from16 v4, p5

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    const/4 v5, 0x5

    .line 11
    const/4 v6, 0x3

    .line 12
    const/4 v7, 0x1

    .line 13
    const/4 v8, 0x2

    .line 14
    const/4 v9, 0x0

    .line 15
    invoke-virtual/range {p0 .. p1}, LJ4/p;->E(LR4/g$b;)Z

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    if-nez v10, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    if-eqz v2, :cond_11

    .line 23
    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    goto/16 :goto_7

    .line 27
    .line 28
    :cond_1
    iget-object v10, v1, LJ4/p;->c:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v1, v10}, LJ4/p;->y(Landroid/content/Context;)I

    .line 31
    .line 32
    .line 33
    move-result v10

    .line 34
    iput v10, v1, LJ4/p;->i:I

    .line 35
    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    if-eqz v10, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move-object/from16 v10, p2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_0
    invoke-virtual/range {p0 .. p0}, LJ4/p;->p()Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    :goto_1
    if-nez v10, :cond_4

    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    sget-object v11, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 56
    .line 57
    invoke-virtual {v10, v11, v9}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    if-nez v10, :cond_5

    .line 62
    .line 63
    return-void

    .line 64
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 65
    .line 66
    .line 67
    move-result-object v11

    .line 68
    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 69
    .line 70
    .line 71
    move-result-object v11

    .line 72
    invoke-virtual/range {p0 .. p1}, LJ4/p;->E(LR4/g$b;)Z

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    if-eqz v12, :cond_11

    .line 77
    .line 78
    if-nez v11, :cond_6

    .line 79
    .line 80
    goto/16 :goto_7

    .line 81
    .line 82
    :cond_6
    iget-object v12, v1, LJ4/p;->h:LJ4/q;

    .line 83
    .line 84
    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v13

    .line 88
    invoke-virtual {v12, v13, v11, v10}, LJ4/q;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)LJ4/q$c;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-virtual {v10}, LJ4/q$c;->d()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v12

    .line 96
    check-cast v12, Landroid/graphics/Bitmap;

    .line 97
    .line 98
    new-instance v13, Landroid/content/Intent;

    .line 99
    .line 100
    const-string v14, "action_update_cover"

    .line 101
    .line 102
    invoke-direct {v13, v14}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v14, "coverPath"

    .line 106
    .line 107
    move-object/from16 v15, p6

    .line 108
    .line 109
    invoke-virtual {v13, v14, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    new-instance v14, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v15, "notification cover ready, song="

    .line 118
    .line 119
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v11, ", revision="

    .line 130
    .line 131
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v10}, LJ4/q$c;->e()J

    .line 135
    .line 136
    .line 137
    move-result-wide v10

    .line 138
    invoke-virtual {v14, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    const-string v11, "HiByNotificationManager"

    .line 146
    .line 147
    invoke-static {v11, v10}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    invoke-static {v10}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    invoke-virtual {v10, v13}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 159
    .line 160
    .line 161
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    new-instance v11, Landroid/media/MediaMetadata$Builder;

    .line 170
    .line 171
    invoke-direct {v11}, Landroid/media/MediaMetadata$Builder;-><init>()V

    .line 172
    .line 173
    .line 174
    const-string v13, "android.media.metadata.DURATION"

    .line 175
    .line 176
    invoke-virtual/range {p0 .. p0}, LJ4/p;->r()J

    .line 177
    .line 178
    .line 179
    move-result-wide v14

    .line 180
    invoke-virtual {v11, v13, v14, v15}, Landroid/media/MediaMetadata$Builder;->putLong(Ljava/lang/String;J)Landroid/media/MediaMetadata$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 185
    .line 186
    .line 187
    move-result-object v13

    .line 188
    invoke-virtual {v13, v2}, LN6/K;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v13

    .line 192
    const-string v14, "android.media.metadata.TITLE"

    .line 193
    .line 194
    invoke-virtual {v11, v14, v13}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    const-string v13, "android.media.metadata.ALBUM"

    .line 199
    .line 200
    invoke-virtual {v11, v13, v4}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 205
    .line 206
    .line 207
    move-result-object v13

    .line 208
    invoke-virtual {v13, v2, v3}, LN6/K;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v13

    .line 212
    const-string v14, "android.media.metadata.ARTIST"

    .line 213
    .line 214
    invoke-virtual {v11, v14, v13}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    iget-object v13, v1, LJ4/p;->c:Landroid/content/Context;

    .line 219
    .line 220
    invoke-static {v13}, Lcom/auraudio/music/tools/Util;->getSystemLockScreen(Landroid/content/Context;)I

    .line 221
    .line 222
    .line 223
    move-result v13

    .line 224
    if-eq v13, v8, :cond_7

    .line 225
    .line 226
    const-string v13, "android.media.metadata.ALBUM_ART"

    .line 227
    .line 228
    invoke-virtual {v11, v13, v12}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    .line 229
    .line 230
    .line 231
    :cond_7
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 232
    .line 233
    .line 234
    move-result-object v13

    .line 235
    invoke-virtual {v11}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    invoke-virtual {v13, v11}, LR4/i;->z(Landroid/media/MediaMetadata;)V

    .line 240
    .line 241
    .line 242
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 243
    .line 244
    .line 245
    move-result-object v11

    .line 246
    invoke-virtual {v11, v10}, LR4/i;->H(Z)V

    .line 247
    .line 248
    .line 249
    iget v11, v1, LJ4/p;->i:I

    .line 250
    .line 251
    if-eq v11, v6, :cond_e

    .line 252
    .line 253
    invoke-virtual/range {p0 .. p0}, LJ4/p;->D()V

    .line 254
    .line 255
    .line 256
    iget-object v0, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 257
    .line 258
    const v5, 0x7f0a0835

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, v5, v12}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 262
    .line 263
    .line 264
    iget-object v0, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 265
    .line 266
    invoke-virtual {v0, v5, v12}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 267
    .line 268
    .line 269
    iget-object v0, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 270
    .line 271
    iget-object v5, v1, LJ4/p;->c:Landroid/content/Context;

    .line 272
    .line 273
    invoke-virtual {v1, v5, v10}, LJ4/p;->A(Landroid/content/Context;Z)I

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    const v6, 0x7f0a083a

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v6, v5}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 281
    .line 282
    .line 283
    iget-object v0, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 284
    .line 285
    iget-object v5, v1, LJ4/p;->c:Landroid/content/Context;

    .line 286
    .line 287
    invoke-virtual {v1, v5, v10}, LJ4/p;->A(Landroid/content/Context;Z)I

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    invoke-virtual {v0, v6, v5}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 292
    .line 293
    .line 294
    iget-object v0, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 295
    .line 296
    const v5, 0x7f0a083c

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v5, v2}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 300
    .line 301
    .line 302
    iget-object v0, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 303
    .line 304
    invoke-virtual {v0, v5, v2}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 305
    .line 306
    .line 307
    iget v0, v1, LJ4/p;->i:I

    .line 308
    .line 309
    const-string v6, "setTextColor"

    .line 310
    .line 311
    if-eq v0, v7, :cond_a

    .line 312
    .line 313
    if-nez v0, :cond_8

    .line 314
    .line 315
    iget-object v0, v1, LJ4/p;->c:Landroid/content/Context;

    .line 316
    .line 317
    invoke-virtual {v1, v0}, LJ4/p;->F(Landroid/content/Context;)Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    if-nez v0, :cond_8

    .line 322
    .line 323
    goto :goto_2

    .line 324
    :cond_8
    iget v0, v1, LJ4/p;->i:I

    .line 325
    .line 326
    if-eq v0, v8, :cond_9

    .line 327
    .line 328
    if-nez v0, :cond_b

    .line 329
    .line 330
    iget-object v0, v1, LJ4/p;->c:Landroid/content/Context;

    .line 331
    .line 332
    invoke-virtual {v1, v0}, LJ4/p;->F(Landroid/content/Context;)Z

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    if-eqz v0, :cond_b

    .line 337
    .line 338
    :cond_9
    iget-object v0, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 339
    .line 340
    const/4 v7, -0x1

    .line 341
    invoke-virtual {v0, v5, v6, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 342
    .line 343
    .line 344
    iget-object v0, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 345
    .line 346
    invoke-virtual {v0, v5, v6, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 347
    .line 348
    .line 349
    goto :goto_3

    .line 350
    :cond_a
    :goto_2
    iget-object v0, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 351
    .line 352
    const/high16 v7, -0x1000000

    .line 353
    .line 354
    invoke-virtual {v0, v5, v6, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 355
    .line 356
    .line 357
    iget-object v0, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 358
    .line 359
    invoke-virtual {v0, v5, v6, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 360
    .line 361
    .line 362
    :cond_b
    :goto_3
    iget-object v0, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 363
    .line 364
    const v5, 0x7f0a0836

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0, v5, v3}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 368
    .line 369
    .line 370
    iget-object v0, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 371
    .line 372
    invoke-virtual {v0, v5, v3}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 373
    .line 374
    .line 375
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 376
    .line 377
    if-nez v0, :cond_c

    .line 378
    .line 379
    invoke-virtual/range {p0 .. p0}, LJ4/p;->h()Landroid/app/Notification$Builder;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    sput-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 384
    .line 385
    :cond_c
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 386
    .line 387
    const/16 v5, 0x18

    .line 388
    .line 389
    if-lt v0, v5, :cond_d

    .line 390
    .line 391
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 392
    .line 393
    iget-object v5, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 394
    .line 395
    invoke-static {v0, v5}, LJ4/f;->a(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 396
    .line 397
    .line 398
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 399
    .line 400
    iget-object v5, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 401
    .line 402
    invoke-static {v0, v5}, LJ4/g;->a(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 403
    .line 404
    .line 405
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 406
    .line 407
    iget-object v5, v1, LJ4/p;->c:Landroid/content/Context;

    .line 408
    .line 409
    invoke-virtual {v1, v5}, LJ4/p;->B(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 410
    .line 411
    .line 412
    move-result-object v5

    .line 413
    invoke-virtual {v0, v5}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 414
    .line 415
    .line 416
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 417
    .line 418
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    goto :goto_4

    .line 423
    :cond_d
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 424
    .line 425
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    iget-object v5, v1, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 430
    .line 431
    iput-object v5, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 432
    .line 433
    iget-object v5, v1, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 434
    .line 435
    iput-object v5, v0, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 436
    .line 437
    iput v8, v0, Landroid/app/Notification;->flags:I

    .line 438
    .line 439
    const v5, 0x7f080392

    .line 440
    .line 441
    .line 442
    iput v5, v0, Landroid/app/Notification;->icon:I

    .line 443
    .line 444
    iget-object v5, v1, LJ4/p;->c:Landroid/content/Context;

    .line 445
    .line 446
    invoke-virtual {v1, v5}, LJ4/p;->B(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    iput-object v5, v0, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    .line 451
    .line 452
    :goto_4
    iget-object v5, v1, LJ4/p;->c:Landroid/content/Context;

    .line 453
    .line 454
    invoke-virtual {v1, v5}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    sget v6, LJ4/p;->z:I

    .line 459
    .line 460
    invoke-virtual {v5, v6, v0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 461
    .line 462
    .line 463
    goto/16 :goto_5

    .line 464
    .line 465
    :cond_e
    new-instance v11, Landroid/app/Notification$MediaStyle;

    .line 466
    .line 467
    invoke-direct {v11}, Landroid/app/Notification$MediaStyle;-><init>()V

    .line 468
    .line 469
    .line 470
    sget-object v13, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 471
    .line 472
    if-nez v13, :cond_f

    .line 473
    .line 474
    invoke-virtual/range {p0 .. p0}, LJ4/p;->h()Landroid/app/Notification$Builder;

    .line 475
    .line 476
    .line 477
    move-result-object v13

    .line 478
    sput-object v13, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 479
    .line 480
    :cond_f
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 481
    .line 482
    const/16 v14, 0x1a

    .line 483
    .line 484
    if-lt v13, v14, :cond_10

    .line 485
    .line 486
    filled-new-array {v7, v8, v6}, [I

    .line 487
    .line 488
    .line 489
    move-result-object v13

    .line 490
    invoke-virtual {v11, v13}, Landroid/app/Notification$MediaStyle;->setShowActionsInCompactView([I)Landroid/app/Notification$MediaStyle;

    .line 491
    .line 492
    .line 493
    sget-object v13, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 494
    .line 495
    iget-object v14, v1, LJ4/p;->c:Landroid/content/Context;

    .line 496
    .line 497
    invoke-virtual {v1, v14, v5}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 498
    .line 499
    .line 500
    move-result-object v14

    .line 501
    iget-object v15, v1, LJ4/p;->c:Landroid/content/Context;

    .line 502
    .line 503
    invoke-virtual {v1, v15, v6}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 504
    .line 505
    .line 506
    move-result-object v15

    .line 507
    iget-object v6, v1, LJ4/p;->c:Landroid/content/Context;

    .line 508
    .line 509
    invoke-virtual {v1, v6, v7}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 510
    .line 511
    .line 512
    move-result-object v6

    .line 513
    iget-object v7, v1, LJ4/p;->c:Landroid/content/Context;

    .line 514
    .line 515
    invoke-virtual {v1, v7, v8}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 516
    .line 517
    .line 518
    move-result-object v7

    .line 519
    iget-object v8, v1, LJ4/p;->c:Landroid/content/Context;

    .line 520
    .line 521
    invoke-virtual {v1, v8, v0}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 522
    .line 523
    .line 524
    move-result-object v8

    .line 525
    new-array v5, v5, [Landroid/app/Notification$Action;

    .line 526
    .line 527
    aput-object v14, v5, v9

    .line 528
    .line 529
    const/4 v9, 0x1

    .line 530
    aput-object v15, v5, v9

    .line 531
    .line 532
    const/4 v9, 0x2

    .line 533
    aput-object v6, v5, v9

    .line 534
    .line 535
    const/4 v6, 0x3

    .line 536
    aput-object v7, v5, v6

    .line 537
    .line 538
    aput-object v8, v5, v0

    .line 539
    .line 540
    invoke-static {v13, v5}, LJ4/h;->a(Landroid/app/Notification$Builder;[Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 541
    .line 542
    .line 543
    :cond_10
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-virtual {v0}, LR4/i;->r()Landroid/media/session/MediaSession$Token;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-virtual {v11, v0}, Landroid/app/Notification$MediaStyle;->setMediaSession(Landroid/media/session/MediaSession$Token;)Landroid/app/Notification$MediaStyle;

    .line 552
    .line 553
    .line 554
    sget-object v0, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 555
    .line 556
    invoke-virtual {v0, v11}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    invoke-virtual {v0, v3}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    invoke-virtual {v0, v12}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    .line 569
    .line 570
    .line 571
    iget-object v0, v1, LJ4/p;->c:Landroid/content/Context;

    .line 572
    .line 573
    invoke-virtual {v1, v0}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    sget v5, LJ4/p;->z:I

    .line 578
    .line 579
    sget-object v6, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 580
    .line 581
    invoke-virtual {v6}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    invoke-virtual {v0, v5, v6}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 586
    .line 587
    .line 588
    :goto_5
    iput-boolean v10, v1, LJ4/p;->e:Z

    .line 589
    .line 590
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 595
    .line 596
    .line 597
    move-result-object v5

    .line 598
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 599
    .line 600
    .line 601
    move-result-object v5

    .line 602
    invoke-static {v0, v5}, Lcom/auraudio/music/widget/x;->p(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 603
    .line 604
    .line 605
    goto :goto_6

    .line 606
    :catchall_0
    move-exception v0

    .line 607
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 608
    .line 609
    .line 610
    :goto_6
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 611
    .line 612
    .line 613
    move-result v0

    .line 614
    if-eqz v0, :cond_11

    .line 615
    .line 616
    invoke-static {}, LE5/o;->p()LE5/o;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    invoke-virtual {v0, v12, v2, v3, v4}, LE5/o;->A(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 621
    .line 622
    .line 623
    goto :goto_7

    .line 624
    :catchall_1
    move-exception v0

    .line 625
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 626
    .line 627
    .line 628
    :cond_11
    :goto_7
    return-void
.end method

.method public Z(Landroid/graphics/Bitmap;)V
    .locals 10

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LJ4/p;->f:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, LJ4/m;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LJ4/m;-><init>(LJ4/p;Landroid/graphics/Bitmap;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v1, p0, LJ4/p;->g:LR4/g;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2, v0}, LR4/g;->a(Ljava/lang/String;Ljava/lang/Object;)LR4/g$b;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 46
    .line 47
    .line 48
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v9, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 55
    .line 56
    move-object v3, p0

    .line 57
    move-object v5, p1

    .line 58
    invoke-virtual/range {v3 .. v9}, LJ4/p;->Y(LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/4 p1, 0x0

    .line 63
    invoke-virtual {p0, p1}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method

.method public a0(Z)V
    .locals 13

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x5

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x3

    .line 5
    const/4 v4, 0x2

    .line 6
    iget-object v5, p0, LJ4/p;->c:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {p0, v5}, LJ4/p;->y(Landroid/content/Context;)I

    .line 9
    .line 10
    .line 11
    move-result v5

    .line 12
    iget v6, p0, LJ4/p;->i:I

    .line 13
    .line 14
    if-ne v5, v6, :cond_6

    .line 15
    .line 16
    iget-object v5, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 17
    .line 18
    if-eqz v5, :cond_6

    .line 19
    .line 20
    iget-object v7, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 21
    .line 22
    if-nez v7, :cond_0

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    if-eq v6, v3, :cond_3

    .line 27
    .line 28
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, LJ4/p;->A(Landroid/content/Context;Z)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const v1, 0x7f0a083a

    .line 35
    .line 36
    .line 37
    invoke-virtual {v5, v1, v0}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 41
    .line 42
    iget-object v2, p0, LJ4/p;->c:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {p0, v2, p1}, LJ4/p;->A(Landroid/content/Context;Z)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 49
    .line 50
    .line 51
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 52
    .line 53
    if-nez v0, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, LJ4/p;->h()Landroid/app/Notification$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 60
    .line 61
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    .line 63
    const/16 v1, 0x18

    .line 64
    .line 65
    if-lt v0, v1, :cond_2

    .line 66
    .line 67
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 68
    .line 69
    iget-object v1, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 70
    .line 71
    invoke-static {v0, v1}, LJ4/f;->a(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 72
    .line 73
    .line 74
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 75
    .line 76
    iget-object v1, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 77
    .line 78
    invoke-static {v0, v1}, LJ4/g;->a(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 79
    .line 80
    .line 81
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object v1, p0, LJ4/p;->j:Landroid/widget/RemoteViews;

    .line 95
    .line 96
    iput-object v1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 97
    .line 98
    iget-object v1, p0, LJ4/p;->k:Landroid/widget/RemoteViews;

    .line 99
    .line 100
    iput-object v1, v0, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 101
    .line 102
    iput v4, v0, Landroid/app/Notification;->flags:I

    .line 103
    .line 104
    const v1, 0x7f080392

    .line 105
    .line 106
    .line 107
    iput v1, v0, Landroid/app/Notification;->icon:I

    .line 108
    .line 109
    iget-object v1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 110
    .line 111
    invoke-virtual {p0, v1}, LJ4/p;->B(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    iput-object v1, v0, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    .line 116
    .line 117
    :goto_0
    iget-object v1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 118
    .line 119
    invoke-virtual {p0, v1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    sget v2, LJ4/p;->z:I

    .line 124
    .line 125
    invoke-virtual {v1, v2, v0}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    new-instance v5, Landroid/app/Notification$MediaStyle;

    .line 130
    .line 131
    invoke-direct {v5}, Landroid/app/Notification$MediaStyle;-><init>()V

    .line 132
    .line 133
    .line 134
    sget-object v6, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 135
    .line 136
    if-nez v6, :cond_4

    .line 137
    .line 138
    invoke-virtual {p0}, LJ4/p;->h()Landroid/app/Notification$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    sput-object v6, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 143
    .line 144
    :cond_4
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 145
    .line 146
    const/16 v7, 0x1a

    .line 147
    .line 148
    if-lt v6, v7, :cond_5

    .line 149
    .line 150
    filled-new-array {v2, v4, v3}, [I

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-virtual {v5, v6}, Landroid/app/Notification$MediaStyle;->setShowActionsInCompactView([I)Landroid/app/Notification$MediaStyle;

    .line 155
    .line 156
    .line 157
    sget-object v6, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 158
    .line 159
    iget-object v7, p0, LJ4/p;->c:Landroid/content/Context;

    .line 160
    .line 161
    invoke-virtual {p0, v7, v1}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    iget-object v8, p0, LJ4/p;->c:Landroid/content/Context;

    .line 166
    .line 167
    invoke-virtual {p0, v8, v3}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    iget-object v9, p0, LJ4/p;->c:Landroid/content/Context;

    .line 172
    .line 173
    invoke-virtual {p0, v9, v2}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    iget-object v10, p0, LJ4/p;->c:Landroid/content/Context;

    .line 178
    .line 179
    invoke-virtual {p0, v10, v4}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    iget-object v11, p0, LJ4/p;->c:Landroid/content/Context;

    .line 184
    .line 185
    invoke-virtual {p0, v11, v0}, LJ4/p;->w(Landroid/content/Context;I)Landroid/app/Notification$Action;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    new-array v1, v1, [Landroid/app/Notification$Action;

    .line 190
    .line 191
    const/4 v12, 0x0

    .line 192
    aput-object v7, v1, v12

    .line 193
    .line 194
    aput-object v8, v1, v2

    .line 195
    .line 196
    aput-object v9, v1, v4

    .line 197
    .line 198
    aput-object v10, v1, v3

    .line 199
    .line 200
    aput-object v11, v1, v0

    .line 201
    .line 202
    invoke-static {v6, v1}, LJ4/h;->a(Landroid/app/Notification$Builder;[Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 203
    .line 204
    .line 205
    :cond_5
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v0}, LR4/i;->r()Landroid/media/session/MediaSession$Token;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v5, v0}, Landroid/app/Notification$MediaStyle;->setMediaSession(Landroid/media/session/MediaSession$Token;)Landroid/app/Notification$MediaStyle;

    .line 214
    .line 215
    .line 216
    sget-object v0, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 217
    .line 218
    invoke-virtual {v0, v5}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 222
    .line 223
    invoke-virtual {p0, v0}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    sget v1, LJ4/p;->z:I

    .line 228
    .line 229
    sget-object v2, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 230
    .line 231
    invoke-virtual {v2}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v0, v1, v2}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 236
    .line 237
    .line 238
    :goto_1
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0, p1}, LR4/i;->H(Z)V

    .line 243
    .line 244
    .line 245
    iput-boolean p1, p0, LJ4/p;->e:Z

    .line 246
    .line 247
    return-void

    .line 248
    :cond_6
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-virtual {p0, p1}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 257
    .line 258
    .line 259
    return-void
.end method

.method public b0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 9

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LJ4/p;->f:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, LJ4/o;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LJ4/o;-><init>(LJ4/p;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, LJ4/p;->g:LR4/g;

    .line 26
    .line 27
    invoke-virtual {p1}, LR4/g;->b()V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LJ4/p;->h:LJ4/q;

    .line 31
    .line 32
    invoke-virtual {p1}, LJ4/q;->a()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    sget v1, LJ4/p;->z:I

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/app/NotificationManager;->cancel(I)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, LJ4/p;->r:Lcom/auraudio/music/service/HibyService;

    .line 47
    .line 48
    if-eqz p1, :cond_7

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/service/HibyService;->d()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LJ4/p;->r:Lcom/auraudio/music/service/HibyService;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    sget-boolean v1, LJ4/p;->N:Z

    .line 57
    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    if-nez v1, :cond_3

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :goto_0
    invoke-static {v2, p1, v0, v1}, LR4/g;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_4

    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    iget-object v0, p0, LJ4/p;->g:LR4/g;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1, p1}, LR4/g;->a(Ljava/lang/String;Ljava/lang/Object;)LR4/g$b;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 106
    .line 107
    const/4 v2, 0x1

    .line 108
    invoke-direct {v1, p1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_5

    .line 120
    .line 121
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 128
    .line 129
    iget-object v7, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 130
    .line 131
    iget-object v8, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 132
    .line 133
    move-object v2, p0

    .line 134
    invoke-virtual/range {v2 .. v8}, LJ4/p;->Y(LR4/g$b;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    iget-object p1, p0, LJ4/p;->f:Landroid/os/Handler;

    .line 145
    .line 146
    new-instance v0, LJ4/p$a;

    .line 147
    .line 148
    invoke-direct {v0, p0, v3, v1}, LJ4/p$a;-><init>(LJ4/p;LR4/g$b;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_6
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iget-object v0, p0, LJ4/p;->f:Landroid/os/Handler;

    .line 160
    .line 161
    new-instance v2, LJ4/p$b;

    .line 162
    .line 163
    invoke-direct {v2, p0, v3, p1, v1}, LJ4/p$b;-><init>(LJ4/p;LR4/g$b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 167
    .line 168
    .line 169
    :cond_7
    :goto_1
    return-void
.end method

.method public final h()Landroid/app/Notification$Builder;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 8
    .line 9
    const-string v1, "notification"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/app/NotificationManager;

    .line 16
    .line 17
    const-string v1, "HiByMusicPlayBar"

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {v0, v1}, Lt/f;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    invoke-static {}, LJ4/b;->a()V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, LJ4/p;->c:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const v3, 0x7f13008a

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v3, 0x2

    .line 44
    invoke-static {v1, v2, v3}, Lt/k;->a(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-static {v2, v3}, LJ4/d;->a(Landroid/app/NotificationChannel;Z)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v2}, Lt/h;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-static {}, LJ4/c;->a()V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {v0, v1}, LJ4/l;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-instance v0, Landroid/app/Notification$Builder;

    .line 66
    .line 67
    iget-object v1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 68
    .line 69
    invoke-direct {v0, v1}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    iget-object v1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {p0, v1}, LJ4/p;->B(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const v2, 0x7f080392

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 86
    .line 87
    .line 88
    return-object v0
.end method

.method public i(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget v0, LJ4/p;->A:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->cancel(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, LJ4/r;

    .line 15
    .line 16
    sget v1, LJ4/r;->b:I

    .line 17
    .line 18
    invoke-direct {v0, v1}, LJ4/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public j(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget v0, LJ4/p;->B:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->cancel(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public k()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/p;->g:LR4/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LR4/g;->b()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/p;->h:LJ4/q;

    .line 7
    .line 8
    invoke-virtual {v0}, LJ4/q;->a()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, LJ4/p;->z:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public l(Landroid/app/Activity;)V
    .locals 3
    .annotation build Lf/X;
        api = 0x21
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "notification"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/app/NotificationManager;

    .line 10
    .line 11
    invoke-static {v0}, LJ4/i;->a(Landroid/app/NotificationManager;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, "android.permission.POST_NOTIFICATIONS"

    .line 18
    .line 19
    filled-new-array {v0}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/PermssionUtils;->lacksPermissions(Landroid/content/Context;[Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    sget-object v0, LJ4/p;->u:Lorg/apache/log4j/Logger;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "12-19-log checkNotificationPermission: "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public m()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/p;->g:LR4/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LR4/g;->b()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/p;->h:LJ4/q;

    .line 7
    .line 8
    invoke-virtual {v0}, LJ4/q;->a()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/app/NotificationManager;->cancelAll()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final o(ILandroid/content/Context;)I
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->I()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const p1, 0x7f080348

    .line 18
    .line 19
    .line 20
    return p1

    .line 21
    :cond_0
    const p1, 0x7f080492

    .line 22
    .line 23
    .line 24
    return p1

    .line 25
    :cond_1
    invoke-virtual {p0, p2}, LJ4/p;->F(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_3

    .line 30
    .line 31
    const/4 v0, 0x2

    .line 32
    if-eq p1, v0, :cond_3

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, p2}, LJ4/p;->G(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const p1, 0x7f080431

    .line 44
    .line 45
    .line 46
    return p1

    .line 47
    :cond_3
    :goto_0
    const p1, 0x7f0802a8

    .line 48
    .line 49
    .line 50
    return p1
.end method

.method public p()Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p0, v1}, LJ4/p;->y(Landroid/content/Context;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, LJ4/p;->c:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {p0, v1, v2}, LJ4/p;->o(ILandroid/content/Context;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public final q(Landroid/content/Context;)Landroid/app/Notification$Builder;
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LJ4/p;->u(Landroid/content/Context;)Landroid/app/NotificationManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "HiByMusicPlayBar"

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {v0, v1}, Lt/f;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    if-nez v4, :cond_0

    .line 22
    .line 23
    invoke-static {}, LJ4/b;->a()V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, LJ4/p;->c:Landroid/content/Context;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const v5, 0x7f13008a

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {v1, v4, v2}, Lt/k;->a(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-static {v4, v3}, LJ4/d;->a(Landroid/app/NotificationChannel;Z)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0, v4}, Lt/h;->a(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-static {p1, v1}, LJ4/l;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-instance v0, Landroid/app/Notification$Builder;

    .line 57
    .line 58
    invoke-direct {v0, p1}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 62
    .line 63
    :goto_0
    iget-object v0, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 64
    .line 65
    const v1, 0x7f13000c

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const v1, 0x7f080392

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const/4 v1, 0x4

    .line 84
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, v3}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const v2, 0x7f130225

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string p1, "0%"

    .line 112
    .line 113
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v0, p1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    const/16 v0, 0x64

    .line 125
    .line 126
    invoke-virtual {p1, v0, v3, v3}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, LJ4/p;->s:Landroid/app/Notification$Builder;

    .line 130
    .line 131
    return-object p1
.end method

.method public final r()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    return-wide v0

    .line 22
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentAudioDuration()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    int-to-long v0, v0

    .line 31
    return-wide v0
.end method

.method public final t(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LJ4/p;->G(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LJ4/p;->F(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x1

    .line 23
    :cond_1
    :goto_0
    return v0

    .line 24
    :cond_2
    const/4 v2, 0x2

    .line 25
    if-ne p1, v1, :cond_3

    .line 26
    .line 27
    return v2

    .line 28
    :cond_3
    if-ne p1, v2, :cond_4

    .line 29
    .line 30
    const/4 p1, 0x3

    .line 31
    return p1

    .line 32
    :cond_4
    iget-object p1, p0, LJ4/p;->c:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LJ4/p;->F(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_5

    .line 39
    .line 40
    return v0

    .line 41
    :cond_5
    return v1
.end method

.method public final u(Landroid/content/Context;)Landroid/app/NotificationManager;
    .locals 1

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/app/NotificationManager;

    .line 8
    .line 9
    return-object p1
.end method

.method public v()Landroid/app/Notification;
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/p;->c:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LJ4/p;->y(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LJ4/p;->h()Landroid/app/Notification$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 25
    .line 26
    :cond_0
    sget-object v0, LJ4/p;->w:Landroid/app/Notification$Builder;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    sget-object v0, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, LJ4/p;->h()Landroid/app/Notification$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 50
    .line 51
    :cond_2
    sget-object v0, LJ4/p;->v:Landroid/app/Notification$Builder;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0

    .line 60
    :cond_3
    const/4 v0, 0x0

    .line 61
    return-object v0
.end method

.method public final w(Landroid/content/Context;I)Landroid/app/Notification$Action;
    .locals 3
    .annotation build Lf/X;
        api = 0x17
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/p;->q:Landroid/content/Intent;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/ComponentName;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Landroid/content/Intent;

    .line 21
    .line 22
    sget-object v2, LJ4/p;->L:Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, LJ4/p;->q:Landroid/content/Intent;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, LJ4/p;->q:Landroid/content/Intent;

    .line 33
    .line 34
    const-string v1, "buttonId"

    .line 35
    .line 36
    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LJ4/p;->q:Landroid/content/Intent;

    .line 40
    .line 41
    new-instance v1, Landroid/view/KeyEvent;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-direct {v1, v2, p2}, Landroid/view/KeyEvent;-><init>(II)V

    .line 45
    .line 46
    .line 47
    const-string v2, "android.intent.extra.KEY_EVENT"

    .line 48
    .line 49
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LJ4/p;->q:Landroid/content/Intent;

    .line 53
    .line 54
    invoke-virtual {p0, p1, p2, v0}, LJ4/p;->z(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/4 v1, 0x1

    .line 59
    if-eq p2, v1, :cond_6

    .line 60
    .line 61
    const/4 v1, 0x2

    .line 62
    if-eq p2, v1, :cond_5

    .line 63
    .line 64
    const/4 v1, 0x3

    .line 65
    if-eq p2, v1, :cond_4

    .line 66
    .line 67
    const/4 v1, 0x4

    .line 68
    if-eq p2, v1, :cond_3

    .line 69
    .line 70
    const/4 v1, 0x5

    .line 71
    if-eq p2, v1, :cond_1

    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    return-object p1

    .line 75
    :cond_1
    invoke-virtual {p0}, LJ4/p;->J()Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    iput-boolean p2, p0, LJ4/p;->p:Z

    .line 80
    .line 81
    invoke-static {}, LJ4/k;->a()V

    .line 82
    .line 83
    .line 84
    iget-boolean p2, p0, LJ4/p;->p:Z

    .line 85
    .line 86
    if-eqz p2, :cond_2

    .line 87
    .line 88
    const p2, 0x7f0801cf

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    const p2, 0x7f0801cc

    .line 93
    .line 94
    .line 95
    :goto_0
    invoke-static {p1, p2}, LJ4/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    const v1, 0x7f130487

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-static {p2, p1, v0}, LJ4/j;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    goto/16 :goto_4

    .line 115
    .line 116
    :cond_3
    invoke-static {}, LJ4/k;->a()V

    .line 117
    .line 118
    .line 119
    const p2, 0x7f08012c

    .line 120
    .line 121
    .line 122
    invoke-static {p1, p2}, LJ4/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    const v1, 0x7f13048c

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p2, p1, v0}, LJ4/j;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    goto :goto_4

    .line 142
    :cond_4
    invoke-static {}, LJ4/k;->a()V

    .line 143
    .line 144
    .line 145
    const p2, 0x7f080409

    .line 146
    .line 147
    .line 148
    invoke-static {p1, p2}, LJ4/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    const v1, 0x7f13048b

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {p2, p1, v0}, LJ4/j;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    goto :goto_4

    .line 168
    :cond_5
    invoke-static {}, LJ4/k;->a()V

    .line 169
    .line 170
    .line 171
    const p2, 0x7f08039e

    .line 172
    .line 173
    .line 174
    invoke-static {p1, p2}, LJ4/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    const v1, 0x7f130488

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-static {p2, p1, v0}, LJ4/j;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    goto :goto_4

    .line 194
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    iput-boolean p2, p0, LJ4/p;->e:Z

    .line 203
    .line 204
    invoke-static {}, LJ4/k;->a()V

    .line 205
    .line 206
    .line 207
    iget-boolean p2, p0, LJ4/p;->e:Z

    .line 208
    .line 209
    if-eqz p2, :cond_7

    .line 210
    .line 211
    const p2, 0x7f0803bd

    .line 212
    .line 213
    .line 214
    goto :goto_1

    .line 215
    :cond_7
    const p2, 0x7f0803c0

    .line 216
    .line 217
    .line 218
    :goto_1
    invoke-static {p1, p2}, LJ4/a;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    iget-boolean v1, p0, LJ4/p;->e:Z

    .line 223
    .line 224
    if-eqz v1, :cond_8

    .line 225
    .line 226
    const v1, 0x7f130489

    .line 227
    .line 228
    .line 229
    :goto_2
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    goto :goto_3

    .line 234
    :cond_8
    const v1, 0x7f13048a

    .line 235
    .line 236
    .line 237
    goto :goto_2

    .line 238
    :goto_3
    invoke-static {p2, p1, v0}, LJ4/j;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {p1}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    :goto_4
    return-object p1
.end method

.method public final x(Landroid/content/Context;)I
    .locals 3

    .line 1
    iget v0, p0, LJ4/p;->n:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    :try_start_0
    new-instance v0, Landroid/app/Notification$Builder;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/widget/RemoteViews;->getLayoutId()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroid/view/ViewGroup;

    .line 34
    .line 35
    const v0, 0x1020016

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/widget/TextView;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput p1, p0, LJ4/p;->n:I

    .line 55
    .line 56
    return p1

    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-static {p1}, LJ4/p;->n(Landroid/view/ViewGroup;)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, LJ4/p;->n:I

    .line 64
    .line 65
    return p1

    .line 66
    :cond_2
    iget p1, p0, LJ4/p;->o:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    return p1

    .line 71
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    const p1, 0x7f06002f

    .line 75
    .line 76
    .line 77
    return p1
.end method

.method public final y(Landroid/content/Context;)I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/Util;->isAndroid13()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->NOTIFICATION_SET:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isAndroidONotification()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public final z(Landroid/content/Context;ILandroid/content/Intent;)Landroid/app/PendingIntent;
    .locals 2

    .line 1
    const-string v0, "buttonId"

    .line 2
    .line 3
    invoke-virtual {p3, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/view/KeyEvent;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p2}, Landroid/view/KeyEvent;-><init>(II)V

    .line 10
    .line 11
    .line 12
    const-string v1, "android.intent.extra.KEY_EVENT"

    .line 13
    .line 14
    invoke-virtual {p3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v1, 0x1f

    .line 20
    .line 21
    if-lt v0, v1, :cond_0

    .line 22
    .line 23
    const/high16 v0, 0xa000000

    .line 24
    .line 25
    invoke-static {p1, p2, p3, v0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    const/high16 v0, 0x8000000

    .line 31
    .line 32
    invoke-static {p1, p2, p3, v0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
