.class public Lcom/auraudio/music/skinloader/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static A:Ljava/util/Map; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field

.field public static final q:Ljava/lang/String; = "a"

.field public static r:Lcom/auraudio/music/skinloader/a; = null
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field

.field public static final s:I = 0x1

.field public static final t:I = 0x2

.field public static final u:I = 0x3

.field public static final v:I = 0x4

.field public static final w:I = 0x5

.field public static x:Ljava/lang/String; = null

.field public static y:Z = true

.field public static z:Z = false


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/lang/String;

.field public c:LC6/b;

.field public d:Z

.field public e:I

.field public f:Z

.field public g:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lx6/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public h:I

.field public i:I

.field public j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public k:Landroid/content/res/ColorStateList;

.field public l:Landroid/content/res/ColorStateList;

.field public m:Landroid/content/res/ColorStateList;

.field public n:Landroid/content/res/ColorStateList;

.field public o:[I

.field public p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->d:Z

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    iput v1, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->f:Z

    .line 11
    .line 12
    new-instance v1, Ljava/util/WeakHashMap;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    sget v1, Lcom/auraudio/music/skinloader/R$color;->button_background_sel:I

    .line 20
    .line 21
    iput v1, p0, Lcom/auraudio/music/skinloader/a;->h:I

    .line 22
    .line 23
    sget v1, Lcom/auraudio/music/skinloader/R$color;->button_text_sel:I

    .line 24
    .line 25
    iput v1, p0, Lcom/auraudio/music/skinloader/a;->i:I

    .line 26
    .line 27
    new-instance v1, Ljava/util/TreeMap;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/TreeMap;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/auraudio/music/skinloader/a;->j:Ljava/util/Map;

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 35
    .line 36
    return-void
.end method

.method public static D(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v1, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    const-string v1, "OPTION"

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {p0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, "theme"

    .line 18
    .line 19
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sput-object p0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 24
    .line 25
    :cond_1
    sget-object p0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 26
    .line 27
    return-object p0
.end method

.method public static K()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->z:Z

    .line 2
    .line 3
    return v0
.end method

.method public static Z(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public static i(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 10
    .line 11
    and-int/lit8 p0, p0, 0x30

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    return p0
.end method

.method public static n()Lcom/auraudio/music/skinloader/a;
    .locals 2
    .annotation build Lf/L;
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/skinloader/a;->r:Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/skinloader/a;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/skinloader/a;->r:Lcom/auraudio/music/skinloader/a;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/skinloader/a;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/skinloader/a;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/skinloader/a;->r:Lcom/auraudio/music/skinloader/a;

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
    sget-object v0, Lcom/auraudio/music/skinloader/a;->r:Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    return-object v0
.end method

.method public static n0(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/skinloader/a;->z:Z

    .line 2
    .line 3
    return-void
.end method

.method public static r0(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/skinloader/a;->x0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static x0(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/skinloader/a;->A:Ljava/util/Map;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    sput-object v2, Lcom/auraudio/music/skinloader/a;->A:Ljava/util/Map;

    .line 15
    .line 16
    :cond_0
    sput-object p1, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2, p0, p1}, Lcom/auraudio/music/skinloader/a;->v0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    sput-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 30
    .line 31
    sput-object v1, Lcom/auraudio/music/skinloader/a;->A:Ljava/util/Map;

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->y0()V

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_1
    const-string v1, "OPTION"

    .line 42
    .line 43
    invoke-virtual {p0, v1, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v1, "theme"

    .line 52
    .line 53
    invoke-interface {p0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 54
    .line 55
    .line 56
    const-string v1, "last_theme"

    .line 57
    .line 58
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 59
    .line 60
    .line 61
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    new-instance v1, Lw6/a;

    .line 69
    .line 70
    invoke-direct {v1, v0, p1}, Lw6/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const/4 p0, 0x1

    .line 77
    return p0
.end method


# virtual methods
.method public A()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 2
    .line 3
    invoke-interface {v0}, LC6/b;->d()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public B()LC6/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public E()I
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x3

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 11
    .line 12
    if-eqz v0, :cond_4

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "green"

    .line 16
    .line 17
    sget-object v2, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const-string v0, "black"

    .line 28
    .line 29
    sget-object v2, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const-string v0, "custom"

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/4 v1, 0x5

    .line 49
    goto :goto_0

    .line 50
    :cond_3
    const-string v0, "miku"

    .line 51
    .line 52
    sget-object v1, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    const/4 v1, 0x4

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    const/4 v1, 0x1

    .line 63
    :goto_0
    return v1
.end method

.method public F(Landroid/content/Context;)V
    .locals 2
    .annotation build Lf/L;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/skinloader/a;->q:Ljava/lang/String;

    .line 6
    .line 7
    const-string v0, " SkinManager has been inited, don\'t init again !!"

    .line 8
    .line 9
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->d:Z

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 21
    .line 22
    new-instance v0, Ly6/a;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, p1, v1, v1}, Ly6/a;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/res/Resources;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 29
    .line 30
    return-void
.end method

.method public G()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "custom"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final H(I)Z
    .locals 6

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-double v0, v0

    .line 6
    const-wide v2, 0x3fd322d0e5604189L    # 0.299

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    mul-double v0, v0, v2

    .line 12
    .line 13
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-double v2, v2

    .line 18
    const-wide v4, 0x3fe2c8b439581062L    # 0.587

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    mul-double v2, v2, v4

    .line 24
    .line 25
    add-double/2addr v0, v2

    .line 26
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    int-to-double v2, p1

    .line 31
    const-wide v4, 0x3fbd2f1a9fbe76c9L    # 0.114

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    mul-double v2, v2, v4

    .line 37
    .line 38
    add-double/2addr v0, v2

    .line 39
    const-wide v2, 0x406fe00000000000L    # 255.0

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    div-double/2addr v0, v2

    .line 45
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 46
    .line 47
    sub-double/2addr v2, v0

    .line 48
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 49
    .line 50
    cmpl-double p1, v2, v0

    .line 51
    .line 52
    if-lez p1, :cond_0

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

.method public I()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public J(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Z
    .locals 12

    .line 1
    const-string v0, "MD5"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz p3, :cond_7

    .line 5
    .line 6
    invoke-virtual {p3}, Ljava/io/File;->isFile()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto/16 :goto_5

    .line 13
    .line 14
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, p2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/16 v3, 0x800

    .line 27
    .line 28
    new-array v4, v3, [B

    .line 29
    .line 30
    :goto_0
    const/4 v5, 0x0

    .line 31
    invoke-virtual {p1, v4, v5, v3}, Ljava/io/InputStream;->read([BII)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/4 v7, -0x1

    .line 36
    if-eq v6, v7, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2, v4, v5, v6}, Ljava/security/MessageDigest;->update([BII)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_1
    invoke-virtual {v2}, Ljava/security/MessageDigest;->digest()[B

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    new-instance v3, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    array-length v6, v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    const/4 v8, 0x0

    .line 56
    :goto_1
    const-string v9, "0"

    .line 57
    .line 58
    if-ge v8, v6, :cond_3

    .line 59
    .line 60
    :try_start_1
    aget-byte v10, v2, v8

    .line 61
    .line 62
    and-int/lit16 v10, v10, 0xff

    .line 63
    .line 64
    invoke-static {v10}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    if-ne v11, v1, :cond_2

    .line 73
    .line 74
    new-instance v11, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    :cond_2
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    add-int/lit8 v8, v8, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 96
    .line 97
    .line 98
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v0, Ljava/io/FileInputStream;

    .line 103
    .line 104
    invoke-direct {v0, p3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 105
    .line 106
    .line 107
    :goto_2
    const/16 p3, 0x400

    .line 108
    .line 109
    invoke-virtual {v0, v4, v5, p3}, Ljava/io/FileInputStream;->read([BII)I

    .line 110
    .line 111
    .line 112
    move-result p3

    .line 113
    if-eq p3, v7, :cond_4

    .line 114
    .line 115
    invoke-virtual {p1, v4, v5, p3}, Ljava/security/MessageDigest;->update([BII)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_4
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V

    .line 120
    .line 121
    .line 122
    new-instance p3, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    array-length v0, p1

    .line 132
    :goto_3
    if-ge v5, v0, :cond_6

    .line 133
    .line 134
    aget-byte v2, p1, v5

    .line 135
    .line 136
    and-int/lit16 v2, v2, 0xff

    .line 137
    .line 138
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-ne v4, v1, :cond_5

    .line 147
    .line 148
    new-instance v4, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    :cond_5
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    add-int/lit8 v5, v5, 0x1

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p3

    .line 177
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    xor-int/2addr p1, v1

    .line 182
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->j:Ljava/util/Map;

    .line 183
    .line 184
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-interface {p3, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 189
    .line 190
    .line 191
    return p1

    .line 192
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 193
    .line 194
    .line 195
    :cond_7
    :goto_5
    return v1
.end method

.method public final L(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->j:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    check-cast p1, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public M()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->A()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final N(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->l(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public O(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->w0(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public P()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public Q()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v2}, Lcom/auraudio/music/skinloader/a;->i(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eq v0, v2, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_0
    return v1
.end method

.method public final R()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/view/View;

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/HashMap;

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/skinloader/a;->k(Landroid/view/View;Ljava/util/HashMap;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method public S(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public T()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1, v1}, LC6/b;->c(Landroid/content/res/Resources;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->R()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public U(Landroid/view/View;Ljava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lx6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/util/HashMap;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-lez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 32
    .line 33
    invoke-virtual {p2, p1, v0}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 38
    .line 39
    invoke-virtual {v0, p1, p2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method public final V(Landroid/view/View;Lx6/a;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p2, Lx6/a;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/skinloader/a;->U(Landroid/view/View;Ljava/util/HashMap;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public W(Landroid/view/View;I)V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->r()Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iput-object p2, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 18
    .line 19
    :cond_1
    iget p2, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 20
    .line 21
    if-ltz p2, :cond_2

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 24
    .line 25
    invoke-static {p1, p2}, Landroidx/core/view/B0;->Q1(Landroid/view/View;Landroid/content/res/ColorStateList;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 p2, 0x0

    .line 30
    invoke-static {p1, p2}, Landroidx/core/view/B0;->Q1(Landroid/view/View;Landroid/content/res/ColorStateList;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    const-string p2, "green"

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_5

    .line 42
    .line 43
    const-string p2, "miku"

    .line 44
    .line 45
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_3

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    iget p2, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 55
    .line 56
    if-ltz p2, :cond_4

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    invoke-virtual {p0, p2}, Lcom/auraudio/music/skinloader/a;->H(I)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->g(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->f(Landroid/view/View;)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_5
    :goto_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->g(Landroid/view/View;)V

    .line 77
    .line 78
    .line 79
    :goto_2
    return-void
.end method

.method public X(Landroid/widget/CheckBox;I)V
    .locals 1

    .line 1
    const-string v0, "checkboxButton"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Y(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "checkboxLeftDrawable"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a(Landroid/view/View;)V
    .locals 13
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceAsColor"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    instance-of v2, p1, Landroid/widget/TextView;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const v4, 0x10100a7

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x5

    .line 13
    const/4 v6, 0x2

    .line 14
    const/4 v7, 0x3

    .line 15
    const v8, 0x101009e

    .line 16
    .line 17
    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget v9, Lcom/auraudio/music/skinloader/R$color;->orange_01:I

    .line 27
    .line 28
    invoke-virtual {v2, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    iget-object v10, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v10

    .line 38
    invoke-virtual {v10, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    iget-object v11, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v11

    .line 48
    sget v12, Lcom/auraudio/music/skinloader/R$color;->black_01:I

    .line 49
    .line 50
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getColor(I)I

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    filled-new-array {v2, v10, v11}, [I

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    if-ne v1, v7, :cond_0

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 71
    .line 72
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    sget v9, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 87
    .line 88
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    filled-new-array {v1, v2, v5}, [I

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    if-ne v1, v6, :cond_1

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    sget v2, Lcom/auraudio/music/skinloader/R$color;->green_02:I

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 112
    .line 113
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {v5, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 122
    .line 123
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    sget v9, Lcom/auraudio/music/skinloader/R$color;->white_02:I

    .line 128
    .line 129
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    filled-new-array {v1, v2, v5}, [I

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    goto :goto_0

    .line 138
    :cond_1
    if-ne v1, v5, :cond_2

    .line 139
    .line 140
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 155
    .line 156
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 169
    .line 170
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v5, v12}, Landroid/content/res/Resources;->getColor(I)I

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    filled-new-array {v1, v2, v5}, [I

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    :cond_2
    :goto_0
    filled-new-array {v4, v8}, [I

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    filled-new-array {v8}, [I

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    new-array v5, v3, [I

    .line 191
    .line 192
    new-array v7, v7, [[I

    .line 193
    .line 194
    aput-object v1, v7, v3

    .line 195
    .line 196
    aput-object v4, v7, v0

    .line 197
    .line 198
    aput-object v5, v7, v6

    .line 199
    .line 200
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 201
    .line 202
    invoke-direct {v0, v7, v2}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 203
    .line 204
    .line 205
    check-cast p1, Landroid/widget/TextView;

    .line 206
    .line 207
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 208
    .line 209
    .line 210
    goto/16 :goto_2

    .line 211
    .line 212
    :cond_3
    instance-of v2, p1, Landroid/widget/ImageView;

    .line 213
    .line 214
    if-eqz v2, :cond_7

    .line 215
    .line 216
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 217
    .line 218
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    sget v9, Lcom/auraudio/music/skinloader/R$color;->orange_01:I

    .line 223
    .line 224
    invoke-virtual {v2, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    iget-object v10, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 229
    .line 230
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    invoke-virtual {v10, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    iget-object v11, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 239
    .line 240
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 241
    .line 242
    .line 243
    move-result-object v11

    .line 244
    sget v12, Lcom/auraudio/music/skinloader/R$color;->black_01:I

    .line 245
    .line 246
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getColor(I)I

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    filled-new-array {v2, v10, v11}, [I

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    if-ne v1, v7, :cond_4

    .line 255
    .line 256
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 257
    .line 258
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {v1, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 267
    .line 268
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-virtual {v2, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 277
    .line 278
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    sget v9, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 283
    .line 284
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    filled-new-array {v1, v2, v5}, [I

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    goto :goto_1

    .line 293
    :cond_4
    if-ne v1, v6, :cond_5

    .line 294
    .line 295
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 296
    .line 297
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    sget v2, Lcom/auraudio/music/skinloader/R$color;->green_02:I

    .line 302
    .line 303
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 308
    .line 309
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    invoke-virtual {v5, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 318
    .line 319
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    sget v9, Lcom/auraudio/music/skinloader/R$color;->white_02:I

    .line 324
    .line 325
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getColor(I)I

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    filled-new-array {v1, v2, v5}, [I

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    goto :goto_1

    .line 334
    :cond_5
    if-ne v1, v5, :cond_6

    .line 335
    .line 336
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 337
    .line 338
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 351
    .line 352
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 357
    .line 358
    .line 359
    move-result v5

    .line 360
    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 361
    .line 362
    .line 363
    move-result v2

    .line 364
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 365
    .line 366
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 367
    .line 368
    .line 369
    move-result-object v5

    .line 370
    invoke-virtual {v5, v12}, Landroid/content/res/Resources;->getColor(I)I

    .line 371
    .line 372
    .line 373
    move-result v5

    .line 374
    filled-new-array {v1, v2, v5}, [I

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    :cond_6
    :goto_1
    filled-new-array {v4, v8}, [I

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    filled-new-array {v8}, [I

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    new-array v5, v3, [I

    .line 387
    .line 388
    new-array v7, v7, [[I

    .line 389
    .line 390
    aput-object v1, v7, v3

    .line 391
    .line 392
    aput-object v4, v7, v0

    .line 393
    .line 394
    aput-object v5, v7, v6

    .line 395
    .line 396
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 397
    .line 398
    invoke-direct {v0, v7, v2}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 399
    .line 400
    .line 401
    check-cast p1, Landroid/widget/ImageView;

    .line 402
    .line 403
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 404
    .line 405
    .line 406
    :cond_7
    :goto_2
    return-void
.end method

.method public a0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "textColorHint"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Landroid/widget/ImageButton;Z)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x3

    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    sget v5, Lcom/auraudio/music/skinloader/R$color;->black_01:I

    .line 15
    .line 16
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    iget-object v6, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    iget-object v7, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 31
    .line 32
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    invoke-virtual {v7, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    filled-new-array {v4, v6, v7}, [I

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz p2, :cond_0

    .line 45
    .line 46
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 47
    .line 48
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    sget v3, Lcom/auraudio/music/skinloader/R$color;->red_00:I

    .line 53
    .line 54
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 69
    .line 70
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    filled-new-array {p2, v4, v3}, [I

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :cond_0
    if-ne v3, v2, :cond_1

    .line 85
    .line 86
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 87
    .line 88
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    sget v3, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 93
    .line 94
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 99
    .line 100
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 109
    .line 110
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    filled-new-array {p2, v4, v3}, [I

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    goto :goto_0

    .line 123
    :cond_1
    if-ne v3, v1, :cond_2

    .line 124
    .line 125
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 126
    .line 127
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    sget v3, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 132
    .line 133
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 138
    .line 139
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 148
    .line 149
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    filled-new-array {p2, v4, v3}, [I

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    goto :goto_0

    .line 162
    :cond_2
    const/4 p2, 0x5

    .line 163
    if-ne v3, p2, :cond_3

    .line 164
    .line 165
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 166
    .line 167
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    iget-object v3, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 176
    .line 177
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 186
    .line 187
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    filled-new-array {p2, v3, v4}, [I

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    goto :goto_0

    .line 200
    :cond_3
    const/4 p2, 0x4

    .line 201
    if-ne v3, p2, :cond_4

    .line 202
    .line 203
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 204
    .line 205
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    sget v3, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 210
    .line 211
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 212
    .line 213
    .line 214
    move-result p2

    .line 215
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 216
    .line 217
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 226
    .line 227
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    filled-new-array {p2, v4, v3}, [I

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    :cond_4
    :goto_0
    const p2, 0x10100a7

    .line 240
    .line 241
    .line 242
    const v3, 0x101009e

    .line 243
    .line 244
    .line 245
    filled-new-array {p2, v3}, [I

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    filled-new-array {v3}, [I

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    new-array v5, v0, [I

    .line 254
    .line 255
    new-array v2, v2, [[I

    .line 256
    .line 257
    aput-object p2, v2, v0

    .line 258
    .line 259
    const/4 p2, 0x1

    .line 260
    aput-object v3, v2, p2

    .line 261
    .line 262
    aput-object v5, v2, v1

    .line 263
    .line 264
    new-instance p2, Landroid/content/res/ColorStateList;

    .line 265
    .line 266
    invoke-direct {p2, v2, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 270
    .line 271
    .line 272
    return-void
.end method

.method public b0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "imageColor"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Landroid/view/View;IZ)V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    sget-boolean v4, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-eqz p2, :cond_d

    .line 11
    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_1
    if-eqz p3, :cond_a

    .line 17
    .line 18
    instance-of p3, p1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 19
    .line 20
    const v4, 0x101009e

    .line 21
    .line 22
    .line 23
    if-eqz p3, :cond_3

    .line 24
    .line 25
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->l:Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    if-nez p3, :cond_2

    .line 28
    .line 29
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    sget v0, Lcom/auraudio/music/skinloader/R$color;->white_01:I

    .line 36
    .line 37
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    filled-new-array {p2, p3}, [I

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const p3, 0x10100a0

    .line 46
    .line 47
    .line 48
    filled-new-array {p3, v4}, [I

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    filled-new-array {v4}, [I

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-array v1, v1, [[I

    .line 57
    .line 58
    aput-object p3, v1, v2

    .line 59
    .line 60
    aput-object v0, v1, v3

    .line 61
    .line 62
    new-instance p3, Landroid/content/res/ColorStateList;

    .line 63
    .line 64
    invoke-direct {p3, v1, p2}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 65
    .line 66
    .line 67
    iput-object p3, p0, Lcom/auraudio/music/skinloader/a;->l:Landroid/content/res/ColorStateList;

    .line 68
    .line 69
    :cond_2
    check-cast p1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 70
    .line 71
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->l:Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setBackColor(Landroid/content/res/ColorStateList;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_3
    instance-of p3, p1, Landroid/widget/TextView;

    .line 79
    .line 80
    const v5, 0x10100a7

    .line 81
    .line 82
    .line 83
    if-eqz p3, :cond_6

    .line 84
    .line 85
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 86
    .line 87
    if-nez p3, :cond_4

    .line 88
    .line 89
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 90
    .line 91
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    sget v6, Lcom/auraudio/music/skinloader/R$color;->white_01:I

    .line 96
    .line 97
    invoke-virtual {p3, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 98
    .line 99
    .line 100
    move-result p3

    .line 101
    iget-object v7, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 102
    .line 103
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    invoke-virtual {v7, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    filled-new-array {p3, p2, v6}, [I

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    filled-new-array {v5, v4}, [I

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    filled-new-array {v4}, [I

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    new-array v6, v2, [I

    .line 124
    .line 125
    new-array v0, v0, [[I

    .line 126
    .line 127
    aput-object v5, v0, v2

    .line 128
    .line 129
    aput-object v4, v0, v3

    .line 130
    .line 131
    aput-object v6, v0, v1

    .line 132
    .line 133
    new-instance v1, Landroid/content/res/ColorStateList;

    .line 134
    .line 135
    invoke-direct {v1, v0, p3}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 136
    .line 137
    .line 138
    iput-object v1, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 139
    .line 140
    :cond_4
    move-object p3, p1

    .line 141
    check-cast p3, Landroid/widget/TextView;

    .line 142
    .line 143
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 144
    .line 145
    invoke-virtual {p3, v0}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, p2}, Lcom/auraudio/music/skinloader/a;->H(I)Z

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    if-eqz p2, :cond_5

    .line 153
    .line 154
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->g(Landroid/view/View;)V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_2

    .line 158
    .line 159
    :cond_5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->f(Landroid/view/View;)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_2

    .line 163
    .line 164
    :cond_6
    instance-of p3, p1, Landroid/widget/LinearLayout;

    .line 165
    .line 166
    if-eqz p3, :cond_d

    .line 167
    .line 168
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 169
    .line 170
    if-nez p3, :cond_7

    .line 171
    .line 172
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 173
    .line 174
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object p3

    .line 178
    sget v6, Lcom/auraudio/music/skinloader/R$color;->white_01:I

    .line 179
    .line 180
    invoke-virtual {p3, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 181
    .line 182
    .line 183
    move-result p3

    .line 184
    iget-object v7, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 185
    .line 186
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    invoke-virtual {v7, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 191
    .line 192
    .line 193
    move-result v6

    .line 194
    filled-new-array {p3, p2, v6}, [I

    .line 195
    .line 196
    .line 197
    move-result-object p3

    .line 198
    filled-new-array {v5, v4}, [I

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    filled-new-array {v4}, [I

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    new-array v6, v2, [I

    .line 207
    .line 208
    new-array v0, v0, [[I

    .line 209
    .line 210
    aput-object v5, v0, v2

    .line 211
    .line 212
    aput-object v4, v0, v3

    .line 213
    .line 214
    aput-object v6, v0, v1

    .line 215
    .line 216
    new-instance v1, Landroid/content/res/ColorStateList;

    .line 217
    .line 218
    invoke-direct {v1, v0, p3}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 219
    .line 220
    .line 221
    iput-object v1, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 222
    .line 223
    :cond_7
    check-cast p1, Landroid/widget/LinearLayout;

    .line 224
    .line 225
    iget-object p3, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 226
    .line 227
    invoke-virtual {p1, p3}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 228
    .line 229
    .line 230
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 231
    .line 232
    .line 233
    move-result p3

    .line 234
    if-ge v2, p3, :cond_d

    .line 235
    .line 236
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 237
    .line 238
    .line 239
    move-result-object p3

    .line 240
    instance-of p3, p3, Landroid/widget/TextView;

    .line 241
    .line 242
    if-eqz p3, :cond_9

    .line 243
    .line 244
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object p3

    .line 248
    check-cast p3, Landroid/widget/TextView;

    .line 249
    .line 250
    if-eqz p3, :cond_9

    .line 251
    .line 252
    invoke-virtual {p0, p2}, Lcom/auraudio/music/skinloader/a;->H(I)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_8

    .line 257
    .line 258
    invoke-virtual {p0, p3}, Lcom/auraudio/music/skinloader/a;->g(Landroid/view/View;)V

    .line 259
    .line 260
    .line 261
    goto :goto_1

    .line 262
    :cond_8
    invoke-virtual {p0, p3}, Lcom/auraudio/music/skinloader/a;->f(Landroid/view/View;)V

    .line 263
    .line 264
    .line 265
    :cond_9
    :goto_1
    add-int/2addr v2, v3

    .line 266
    goto :goto_0

    .line 267
    :cond_a
    instance-of p3, p1, Landroid/widget/ImageView;

    .line 268
    .line 269
    if-eqz p3, :cond_b

    .line 270
    .line 271
    check-cast p1, Landroid/widget/ImageView;

    .line 272
    .line 273
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 274
    .line 275
    .line 276
    goto :goto_2

    .line 277
    :cond_b
    instance-of p3, p1, Landroid/widget/TextView;

    .line 278
    .line 279
    if-eqz p3, :cond_c

    .line 280
    .line 281
    check-cast p1, Landroid/widget/TextView;

    .line 282
    .line 283
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 284
    .line 285
    .line 286
    goto :goto_2

    .line 287
    :cond_c
    instance-of p2, p1, Landroid/widget/SeekBar;

    .line 288
    .line 289
    if-eqz p2, :cond_d

    .line 290
    .line 291
    check-cast p1, Landroid/widget/SeekBar;

    .line 292
    .line 293
    invoke-virtual {p0, p1, v3}, Lcom/auraudio/music/skinloader/a;->l0(Landroid/widget/SeekBar;Z)V

    .line 294
    .line 295
    .line 296
    :cond_d
    :goto_2
    return-void
.end method

.method public c0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Landroid/view/View;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->c(Landroid/view/View;IZ)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public d0(Landroid/view/View;I)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 38
    .line 39
    invoke-virtual {p2, v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 40
    .line 41
    .line 42
    check-cast p1, Landroid/widget/ImageView;

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    check-cast p1, Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method

.method public e(Z)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eq v0, p1, :cond_2

    .line 5
    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 7
    .line 8
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 20
    .line 21
    const-string v3, "black"

    .line 22
    .line 23
    invoke-virtual {p0, v2, v3}, Lcom/auraudio/music/skinloader/a;->v0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    xor-int/2addr p1, v0

    .line 30
    iput-boolean p1, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 31
    .line 32
    return v1

    .line 33
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {v2}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {p0, v2, v3}, Lcom/auraudio/music/skinloader/a;->v0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_1

    .line 46
    .line 47
    xor-int/2addr p1, v0

    .line 48
    iput-boolean p1, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 49
    .line 50
    return v1

    .line 51
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance v1, Lw6/a;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->z()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-direct {v1, v2, v3}, Lw6/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return v0

    .line 68
    :cond_2
    return v1
.end method

.method public e0(Landroid/view/View;I)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    instance-of v0, p1, Landroid/widget/ImageView;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 11
    .line 12
    if-ltz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 43
    .line 44
    invoke-virtual {p2, v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Landroid/widget/ImageView;

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const-string v0, "src"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_0
    return-void
.end method

.method public final f(Landroid/view/View;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p1, Landroid/widget/TextView;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->n:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget v3, Lcom/auraudio/music/skinloader/R$color;->button_text_sel:I

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    sget v5, Lcom/auraudio/music/skinloader/R$color;->black_button_text:I

    .line 30
    .line 31
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    filled-new-array {v1, v4, v3}, [I

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const v3, 0x10100a7

    .line 50
    .line 51
    .line 52
    const v4, 0x101009e

    .line 53
    .line 54
    .line 55
    filled-new-array {v3, v4}, [I

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    filled-new-array {v4}, [I

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    new-array v5, v2, [I

    .line 64
    .line 65
    const/4 v6, 0x3

    .line 66
    new-array v6, v6, [[I

    .line 67
    .line 68
    aput-object v3, v6, v2

    .line 69
    .line 70
    aput-object v4, v6, v0

    .line 71
    .line 72
    const/4 v0, 0x2

    .line 73
    aput-object v5, v6, v0

    .line 74
    .line 75
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 76
    .line 77
    invoke-direct {v0, v6, v1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/skinloader/a;->n:Landroid/content/res/ColorStateList;

    .line 81
    .line 82
    :cond_0
    check-cast p1, Landroid/widget/TextView;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->n:Landroid/content/res/ColorStateList;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    instance-of v1, p1, Landroid/widget/LinearLayout;

    .line 91
    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    check-cast p1, Landroid/widget/LinearLayout;

    .line 95
    .line 96
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-ge v2, v1, :cond_3

    .line 101
    .line 102
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    instance-of v1, v1, Landroid/widget/TextView;

    .line 107
    .line 108
    if-eqz v1, :cond_2

    .line 109
    .line 110
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Landroid/widget/TextView;

    .line 115
    .line 116
    if-eqz v1, :cond_2

    .line 117
    .line 118
    invoke-virtual {p0, v1}, Lcom/auraudio/music/skinloader/a;->f(Landroid/view/View;)V

    .line 119
    .line 120
    .line 121
    :cond_2
    add-int/2addr v2, v0

    .line 122
    goto :goto_0

    .line 123
    :cond_3
    :goto_1
    return-void
.end method

.method public f0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "divider"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Landroid/view/View;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p1, Landroid/widget/TextView;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->m:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget v3, Lcom/auraudio/music/skinloader/R$color;->button_text_sel:I

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v4, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    sget v5, Lcom/auraudio/music/skinloader/R$color;->light_button_text:I

    .line 30
    .line 31
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget-object v5, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    filled-new-array {v1, v4, v3}, [I

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const v3, 0x10100a7

    .line 50
    .line 51
    .line 52
    const v4, 0x101009e

    .line 53
    .line 54
    .line 55
    filled-new-array {v3, v4}, [I

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    filled-new-array {v4}, [I

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    new-array v5, v2, [I

    .line 64
    .line 65
    const/4 v6, 0x3

    .line 66
    new-array v6, v6, [[I

    .line 67
    .line 68
    aput-object v3, v6, v2

    .line 69
    .line 70
    aput-object v4, v6, v0

    .line 71
    .line 72
    const/4 v0, 0x2

    .line 73
    aput-object v5, v6, v0

    .line 74
    .line 75
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 76
    .line 77
    invoke-direct {v0, v6, v1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/skinloader/a;->m:Landroid/content/res/ColorStateList;

    .line 81
    .line 82
    :cond_0
    check-cast p1, Landroid/widget/TextView;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->m:Landroid/content/res/ColorStateList;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    instance-of v1, p1, Landroid/widget/LinearLayout;

    .line 91
    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    check-cast p1, Landroid/widget/LinearLayout;

    .line 95
    .line 96
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-ge v2, v1, :cond_3

    .line 101
    .line 102
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    instance-of v1, v1, Landroid/widget/TextView;

    .line 107
    .line 108
    if-eqz v1, :cond_2

    .line 109
    .line 110
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Landroid/widget/TextView;

    .line 115
    .line 116
    if-eqz v1, :cond_2

    .line 117
    .line 118
    invoke-virtual {p0, v1}, Lcom/auraudio/music/skinloader/a;->g(Landroid/view/View;)V

    .line 119
    .line 120
    .line 121
    :cond_2
    add-int/2addr v2, v0

    .line 122
    goto :goto_0

    .line 123
    :cond_3
    :goto_1
    return-void
.end method

.method public g0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "listSelector"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/skinloader/a;->v0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const-string v2, "black"

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v0, v2}, Lcom/auraudio/music/skinloader/a;->r0(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->z()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 43
    .line 44
    invoke-static {v1, v0}, Lcom/auraudio/music/skinloader/a;->r0(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 49
    .line 50
    invoke-static {v0, v2}, Lcom/auraudio/music/skinloader/a;->r0(Landroid/content/Context;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    return-void
.end method

.method public i0(Landroid/view/View;I)V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v0, "indeterminateDrawable"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public j()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->g:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public j0(Landroid/widget/ProgressBar;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public k(Landroid/view/View;Ljava/util/HashMap;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p2    # Ljava/util/HashMap;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lx6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/util/Map$Entry;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lx6/a;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/skinloader/a;->m(Landroid/view/View;Lx6/a;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    :goto_1
    return-void
.end method

.method public k0(Landroid/widget/ProgressBar;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/graphics/drawable/LayerDrawable;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/drawable/LayerDrawable;->getNumberOfLayers()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v1, v0, -0x1

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    add-int/lit8 v0, v0, -0x2

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :cond_0
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    .line 42
    .line 43
    invoke-virtual {v1, p1, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final l(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {v0}, LA6/b;->h(Landroid/content/Context;)LA6/b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, LA6/b;->i(Ljava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v2}, LA6/b;->h(Landroid/content/Context;)LA6/b;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2, p1}, LA6/b;->k(Ljava/lang/String;)Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    return v1

    .line 55
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 56
    .line 57
    invoke-interface {v1, v2, v0}, LC6/b;->c(Landroid/content/res/Resources;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lcom/auraudio/music/skinloader/a;->b:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->R()V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x1

    .line 66
    return p1

    .line 67
    :cond_4
    :goto_0
    return v1
.end method

.method public l0(Landroid/widget/SeekBar;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    instance-of v2, v1, Landroid/graphics/drawable/StateListDrawable;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    check-cast v1, Landroid/graphics/drawable/StateListDrawable;

    .line 24
    .line 25
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 26
    .line 27
    invoke-virtual {v1, v0, v2}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    instance-of v2, v1, Landroid/graphics/drawable/LayerDrawable;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    check-cast v1, Landroid/graphics/drawable/LayerDrawable;

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 43
    .line 44
    invoke-virtual {v1, v0, v2}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/widget/AbsSeekBar;->getThumb()Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 54
    .line 55
    invoke-virtual {p2, v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final m(Landroid/view/View;Lx6/a;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p2    # Lx6/a;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-static {p2}, Lw6/c;->d(Lx6/a;)LC6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2, v1}, LC6/a;->a(Landroid/view/View;Lx6/a;LC6/b;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public m0(Landroid/view/View;Ljava/lang/String;I)V
    .locals 1
    .annotation build Lf/L;
    .end annotation

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0, p2, p3}, Lz6/b;->d(Landroid/content/Context;Ljava/lang/String;I)Lx6/a;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/skinloader/a;->m(Landroid/view/View;Lx6/a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/skinloader/a;->V(Landroid/view/View;Lx6/a;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public o()I
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, Lcom/auraudio/music/skinloader/R$color;->black_03:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 9
    .line 10
    if-gez v0, :cond_3

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "green"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget v0, Lcom/auraudio/music/skinloader/R$color;->green_02:I

    .line 36
    .line 37
    return v0

    .line 38
    :cond_2
    sget v0, Lcom/auraudio/music/skinloader/R$color;->black_03:I

    .line 39
    .line 40
    return v0

    .line 41
    :cond_3
    :goto_0
    sget v0, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 42
    .line 43
    return v0
.end method

.method public o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V
    .locals 1

    .line 1
    const-string v0, "switchDrawable"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()I
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v0, Lcom/auraudio/music/skinloader/R$color;->black_01:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 9
    .line 10
    if-gez v0, :cond_3

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-boolean v0, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "green"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget v0, Lcom/auraudio/music/skinloader/R$color;->green_01:I

    .line 36
    .line 37
    return v0

    .line 38
    :cond_2
    sget v0, Lcom/auraudio/music/skinloader/R$color;->black_01:I

    .line 39
    .line 40
    return v0

    .line 41
    :cond_3
    :goto_0
    sget v0, Lcom/auraudio/music/skinloader/R$color;->white_01:I

    .line 42
    .line 43
    return v0
.end method

.method public p0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "textColor"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 11
    .line 12
    const-string v1, "green"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget v0, Lcom/auraudio/music/skinloader/R$color;->green_02:I

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    sget v0, Lcom/auraudio/music/skinloader/R$color;->orange_01:I

    .line 24
    .line 25
    return v0
.end method

.method public q0(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    instance-of v0, p1, Landroid/widget/TextView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Landroid/widget/TextView;

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v0, "textColor"

    .line 30
    .line 31
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void
.end method

.method public final r()Landroid/content/res/ColorStateList;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/auraudio/music/skinloader/a;->h:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->q()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget v3, p0, Lcom/auraudio/music/skinloader/a;->h:I

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    filled-new-array {v0, v1, v2}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x10100a7

    .line 44
    .line 45
    .line 46
    const v2, 0x101009e

    .line 47
    .line 48
    .line 49
    filled-new-array {v1, v2}, [I

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    filled-new-array {v2}, [I

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v3, 0x0

    .line 58
    new-array v4, v3, [I

    .line 59
    .line 60
    const/4 v5, 0x3

    .line 61
    new-array v5, v5, [[I

    .line 62
    .line 63
    aput-object v1, v5, v3

    .line 64
    .line 65
    const/4 v1, 0x1

    .line 66
    aput-object v2, v5, v1

    .line 67
    .line 68
    const/4 v1, 0x2

    .line 69
    aput-object v4, v5, v1

    .line 70
    .line 71
    new-instance v1, Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    invoke-direct {v1, v5, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 74
    .line 75
    .line 76
    return-object v1
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 2
    .line 3
    invoke-interface {v0}, LC6/b;->e()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const-string v0, "thumbDrawable"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t0(Landroid/view/View;I)V
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v0, "background"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public u()I
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->o:[I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget v1, Lcom/auraudio/music/skinloader/R$color;->custom_00:I

    .line 6
    .line 7
    sget v2, Lcom/auraudio/music/skinloader/R$color;->custom_01:I

    .line 8
    .line 9
    sget v3, Lcom/auraudio/music/skinloader/R$color;->custom_02:I

    .line 10
    .line 11
    sget v4, Lcom/auraudio/music/skinloader/R$color;->custom_03:I

    .line 12
    .line 13
    sget v5, Lcom/auraudio/music/skinloader/R$color;->custom_04:I

    .line 14
    .line 15
    sget v6, Lcom/auraudio/music/skinloader/R$color;->custom_05:I

    .line 16
    .line 17
    sget v7, Lcom/auraudio/music/skinloader/R$color;->custom_06:I

    .line 18
    .line 19
    sget v8, Lcom/auraudio/music/skinloader/R$color;->custom_07:I

    .line 20
    .line 21
    sget v9, Lcom/auraudio/music/skinloader/R$color;->custom_08:I

    .line 22
    .line 23
    sget v10, Lcom/auraudio/music/skinloader/R$color;->custom_09:I

    .line 24
    .line 25
    sget v11, Lcom/auraudio/music/skinloader/R$color;->custom_10:I

    .line 26
    .line 27
    sget v12, Lcom/auraudio/music/skinloader/R$color;->custom_11:I

    .line 28
    .line 29
    filled-new-array/range {v1 .. v12}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/skinloader/a;->o:[I

    .line 34
    .line 35
    :cond_0
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 36
    .line 37
    if-gez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->y0()V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->o:[I

    .line 43
    .line 44
    iget v1, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 45
    .line 46
    aget v0, v0, v1

    .line 47
    .line 48
    return v0
.end method

.method public u0(Landroid/view/Window;I)V
    .locals 1
    .param p2    # I
        .annotation build Lf/n;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "statusBarColor"

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/skinloader/a;->m0(Landroid/view/View;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public v()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public final v0(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 8

    .line 1
    const-string v0, "Failed to load skin: "

    .line 2
    .line 3
    sget-boolean v1, Lcom/auraudio/music/skinloader/a;->y:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_9

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget-boolean v1, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/skinloader/a;->i(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    :cond_1
    iput-boolean v3, p0, Lcom/auraudio/music/skinloader/a;->p:Z

    .line 30
    .line 31
    const-string p2, "black"

    .line 32
    .line 33
    :cond_2
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_8

    .line 38
    .line 39
    const-string v1, "custom"

    .line 40
    .line 41
    invoke-virtual {p2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_3
    new-instance v1, Ljava/io/File;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const-string v5, "skins"

    .line 56
    .line 57
    invoke-direct {v1, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    new-instance v4, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v5, ".skin"

    .line 69
    .line 70
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    new-instance v5, Ljava/io/File;

    .line 78
    .line 79
    invoke-direct {v5, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    new-instance v6, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v7, "skins/"

    .line 88
    .line 89
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v7, ".apk"

    .line 96
    .line 97
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_4

    .line 109
    .line 110
    invoke-virtual {p0, p1, v6, v5}, Lcom/auraudio/music/skinloader/a;->J(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_6

    .line 115
    .line 116
    :cond_4
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {p1, v6, v1, v4}, LD6/a;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_5

    .line 125
    .line 126
    sget-object p1, Lcom/auraudio/music/skinloader/a;->q:Ljava/lang/String;

    .line 127
    .line 128
    new-instance p2, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v0, "Failed to copy skin asset: "

    .line 134
    .line 135
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    return v2

    .line 149
    :cond_5
    invoke-virtual {p0, p2}, Lcom/auraudio/music/skinloader/a;->z0(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_6
    :try_start_0
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->w0(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-nez p1, :cond_7

    .line 161
    .line 162
    sget-object p1, Lcom/auraudio/music/skinloader/a;->q:Ljava/lang/String;

    .line 163
    .line 164
    new-instance p2, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 184
    .line 185
    .line 186
    return v2

    .line 187
    :catchall_0
    move-exception p1

    .line 188
    goto :goto_0

    .line 189
    :cond_7
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->y0()V

    .line 190
    .line 191
    .line 192
    return v3

    .line 193
    :goto_0
    sget-object p2, Lcom/auraudio/music/skinloader/a;->q:Ljava/lang/String;

    .line 194
    .line 195
    new-instance v1, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 215
    .line 216
    .line 217
    return v2

    .line 218
    :cond_8
    :goto_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->T()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->y0()V

    .line 226
    .line 227
    .line 228
    return v3

    .line 229
    :cond_9
    :goto_2
    return v2
.end method

.method public w(I)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/skinloader/a;->A:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/skinloader/a;->A:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/skinloader/a;->A:Ljava/util/Map;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->c:LC6/b;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {v0, p1}, LC6/b;->b(I)Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final w0(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/skinloader/a;->N(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/skinloader/a;->q:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, " Try to load skin apk, but file is not exist, file path -->  "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, " So, restore to default skin."

    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->T()V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    return p1
.end method

.method public x()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const-string v0, "green"

    .line 11
    .line 12
    sget-object v1, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget v0, Lcom/auraudio/music/skinloader/R$color;->green_03:I

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    const-string v0, "miku"

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    sget v0, Lcom/auraudio/music/skinloader/R$color;->red_01:I

    .line 34
    .line 35
    return v0

    .line 36
    :cond_2
    sget v0, Lcom/auraudio/music/skinloader/R$color;->orange_01:I

    .line 37
    .line 38
    return v0
.end method

.method public y()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    sget v0, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "green"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    sget v0, Lcom/auraudio/music/skinloader/R$color;->green_03:I

    .line 19
    .line 20
    return v0

    .line 21
    :cond_1
    sget v0, Lcom/auraudio/music/skinloader/R$color;->white_00:I

    .line 22
    .line 23
    return v0
.end method

.method public final y0()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/skinloader/a;->k:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/skinloader/a;->l:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "custom"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    :try_start_0
    sget-object v0, Lcom/auraudio/music/skinloader/a;->x:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v1, 0x6

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lcom/auraudio/music/skinloader/a;->e:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    const/4 v1, 0x0

    .line 35
    iput v1, p0, Lcom/auraudio/music/skinloader/a;->e:I

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    return-void
.end method

.method public final z()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "OPTION"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "last_theme"

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public z0(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/skinloader/a;->j:Ljava/util/Map;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method
