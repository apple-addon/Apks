.class public Lׅ/eb0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/m41;
.implements Lׅ/ex0;
.implements Lׅ/z71;
.implements Lׅ/np;
.implements Lׅ/ok2;
.implements Lׅ/vm2;


# static fields
.field public static final A:Lׅ/eb0;

.field public static final B:Lׅ/eb0;

.field public static final H:Lׅ/eb0;

.field public static final K:Lׅ/eb0;

.field public static final X:Lׅ/eb0;

.field public static final x:Lׅ/eb0;

.field public static final y:Lׅ/eb0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/eb0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/eb0;->B:Lׅ/eb0;

    .line 7
    .line 8
    new-instance v0, Lׅ/eb0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/eb0;->A:Lׅ/eb0;

    .line 14
    .line 15
    new-instance v0, Lׅ/eb0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/eb0;->X:Lׅ/eb0;

    .line 21
    .line 22
    new-instance v0, Lׅ/eb0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/eb0;->x:Lׅ/eb0;

    .line 28
    .line 29
    new-instance v0, Lׅ/eb0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/eb0;->y:Lׅ/eb0;

    .line 35
    .line 36
    new-instance v0, Lׅ/eb0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/eb0;->K:Lׅ/eb0;

    .line 42
    .line 43
    new-instance v0, Lׅ/eb0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/eb0;->H:Lׅ/eb0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public A(Lׅ/m22;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public B(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public X(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature;
    .locals 1

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 8
    .line 9
    return-object p1
.end method

.method public x(Ljava/lang/CharSequence;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public y()V
    .locals 2

    .line 1
    const-string v0, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    .line 2
    .line 3
    const-string v1, "ProfileInstaller"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public zza()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lׅ/gw2;->o:Lׅ/zm0;

    .line 2
    sget-object v0, Lׅ/qj;->К:Lׅ/zm0;

    .line 3
    invoke-static {}, Lׅ/vp0;->x()V

    sget-object v0, Lׅ/qj;->Н:Lׅ/qj;

    .line 4
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 5
    invoke-static {}, Lׅ/vp0;->x()V

    iget-object v0, v0, Lׅ/qj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 6
    iget-object v0, v0, Lcom/google/android/gms/cast/framework/CastOptions;->B:Ljava/lang/String;

    return-object v0
.end method

.method public zza()V
    .locals 0

    .line 1
    return-void
.end method

.method public А(Lׅ/m22;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public В()V
    .locals 0

    .line 1
    return-void
.end method

.method public Х()V
    .locals 0

    .line 1
    return-void
.end method

.method public у(ILjava/lang/Object;)V
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const-string v0, ""

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    .line 35
    .line 36
    :goto_0
    const/4 v1, 0x6

    .line 37
    const-string v2, "ProfileInstaller"

    .line 38
    .line 39
    if-eq p1, v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x7

    .line 42
    if-eq p1, v1, :cond_0

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    if-eq p1, v1, :cond_0

    .line 47
    .line 48
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public х(Lׅ/m22;)V
    .locals 0

    .line 1
    return-void
.end method
