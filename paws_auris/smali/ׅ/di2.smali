.class public final Lׅ/di2;
.super Lׅ/se2;
.source "_"


# static fields
.field public static final Н:Lׅ/sn0;


# instance fields
.field public K:Z

.field public final X:Lcom/google/android/gms/cast/framework/CastOptions;

.field public final x:Ljava/util/HashMap;

.field public final y:Lׅ/mi2;

.field public К:Z

.field public final Х:Lׅ/os0;

.field public final у:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "MediaRouterProxy"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/di2;->Н:Lׅ/sn0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/os0;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/xd2;)V
    .locals 3

    .line 1
    const-string v0, "com.google.android.gms.cast.framework.internal.IMediaRouter"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, v0, v1}, Lׅ/se2;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/di2;->x:Ljava/util/HashMap;

    .line 13
    .line 14
    iput-object p2, p0, Lׅ/di2;->Х:Lׅ/os0;

    .line 15
    .line 16
    iput-object p3, p0, Lׅ/di2;->X:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 17
    .line 18
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v0, 0x21

    .line 21
    .line 22
    if-ge p2, v0, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const-string p2, "Set up MediaRouterParams based on module flag and CastOptions for Android T or above"

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    new-array v1, v0, [Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v2, Lׅ/di2;->Н:Lׅ/sn0;

    .line 31
    .line 32
    invoke-virtual {v2, p2, v1}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance p2, Lׅ/mi2;

    .line 36
    .line 37
    invoke-direct {p2, p3}, Lׅ/mi2;-><init>(Lcom/google/android/gms/cast/framework/CastOptions;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lׅ/di2;->y:Lׅ/mi2;

    .line 41
    .line 42
    new-instance p2, Landroid/content/Intent;

    .line 43
    .line 44
    const-class p3, Lׅ/lt0;

    .line 45
    .line 46
    invoke-direct {p2, p1, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, p2, v0}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 p2, 0x1

    .line 69
    xor-int/2addr p1, p2

    .line 70
    iput-boolean p1, p0, Lׅ/di2;->у:Z

    .line 71
    .line 72
    iput-boolean p2, p0, Lׅ/di2;->К:Z

    .line 73
    .line 74
    const-string p1, "com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"

    .line 75
    .line 76
    filled-new-array {p1}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p4, p1}, Lׅ/xd2;->A([Ljava/lang/String;)Lׅ/kx0;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance p2, Lׅ/ip1;

    .line 85
    .line 86
    const/16 p3, 0x11

    .line 87
    .line 88
    invoke-direct {p2, p3, p0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Lׅ/kx0;->В(Lׅ/wz0;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method


# virtual methods
.method public final i0(Lׅ/ft0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/di2;->Х:Lׅ/os0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lׅ/os0;->B()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object p1, v0, Lׅ/aa0;->e:Lׅ/ft0;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lׅ/ft0;

    .line 18
    .line 19
    invoke-direct {v1, v0, p1}, Lׅ/ft0;-><init>(Lׅ/aa0;Lׅ/ft0;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget-object p1, v0, Lׅ/aa0;->d:Lׅ/ft0;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lׅ/ft0;->K()V

    .line 29
    .line 30
    .line 31
    :cond_1
    iput-object v1, v0, Lׅ/aa0;->d:Lׅ/ft0;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/aa0;->K()V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final j0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/di2;->у:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/di2;->К:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/di2;->X:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, v0, Lcom/google/android/gms/cast/framework/CastOptions;->O:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final k0(Lׅ/hs0;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/di2;->x:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Set;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lׅ/is0;

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/di2;->Х:Lׅ/os0;

    .line 29
    .line 30
    invoke-virtual {v2, p1, v1, p2}, Lׅ/os0;->В(Lׅ/hs0;Lׅ/is0;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method

.method public final l0(Lׅ/hs0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/di2;->x:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/Set;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lׅ/is0;

    .line 27
    .line 28
    iget-object v1, p0, Lׅ/di2;->Х:Lׅ/os0;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lׅ/os0;->X(Lׅ/is0;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    :goto_1
    return-void
.end method
