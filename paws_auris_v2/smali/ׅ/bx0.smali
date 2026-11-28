.class public final Lׅ/bx0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/ArrayList;

.field public final B:Ljava/util/ArrayList;

.field public H:I

.field public K:Z

.field public final P:Z

.field public X:Landroid/app/PendingIntent;

.field public final p:Ljava/util/ArrayList;

.field public x:Landroidx/core/graphics/drawable/IconCompat;

.field public y:I

.field public final А:Ljava/util/ArrayList;

.field public final В:Landroid/content/Context;

.field public К:Lׅ/ps;

.field public Н:Landroid/os/Bundle;

.field public Р:Ljava/lang/String;

.field public Х:Ljava/lang/CharSequence;

.field public final р:Landroid/app/Notification;

.field public у:Z

.field public х:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/bx0;->B:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/bx0;->А:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lׅ/bx0;->A:Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lׅ/bx0;->у:Z

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-boolean v1, p0, Lׅ/bx0;->K:Z

    .line 30
    .line 31
    iput v1, p0, Lׅ/bx0;->H:I

    .line 32
    .line 33
    new-instance v2, Landroid/app/Notification;

    .line 34
    .line 35
    invoke-direct {v2}, Landroid/app/Notification;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, Lׅ/bx0;->р:Landroid/app/Notification;

    .line 39
    .line 40
    iput-object p1, p0, Lׅ/bx0;->В:Landroid/content/Context;

    .line 41
    .line 42
    iput-object p2, p0, Lׅ/bx0;->Р:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 45
    .line 46
    .line 47
    move-result-wide p1

    .line 48
    iput-wide p1, v2, Landroid/app/Notification;->when:J

    .line 49
    .line 50
    const/4 p1, -0x1

    .line 51
    iput p1, v2, Landroid/app/Notification;->audioStreamType:I

    .line 52
    .line 53
    iput v1, p0, Lׅ/bx0;->y:I

    .line 54
    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lׅ/bx0;->p:Ljava/util/ArrayList;

    .line 61
    .line 62
    iput-boolean v0, p0, Lׅ/bx0;->P:Z

    .line 63
    .line 64
    return-void
.end method

.method public static B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x1400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_1
    return-object p0
.end method


# virtual methods
.method public final А(Lׅ/ps;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bx0;->К:Lׅ/ps;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/bx0;->К:Lׅ/ps;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/ps;->В:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/bx0;

    .line 10
    .line 11
    if-eq v0, p0, :cond_0

    .line 12
    .line 13
    iput-object p0, p1, Lׅ/ps;->В:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lׅ/bx0;->А(Lׅ/ps;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final В()Landroid/app/Notification;
    .locals 6

    .line 1
    new-instance v0, Lׅ/ls0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lׅ/ls0;-><init>(Lׅ/bx0;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Lׅ/bx0;

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/bx0;->К:Lׅ/ps;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lׅ/ps;->В(Lׅ/ls0;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v3, Landroid/app/Notification$Builder;

    .line 20
    .line 21
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v5, 0x1a

    .line 24
    .line 25
    if-lt v4, v5, :cond_1

    .line 26
    .line 27
    invoke-virtual {v3}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/16 v5, 0x18

    .line 33
    .line 34
    if-lt v4, v5, :cond_2

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget-object v0, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-virtual {v3, v0}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :goto_0
    if-eqz v2, :cond_3

    .line 53
    .line 54
    iget-object v1, v1, Lׅ/bx0;->К:Lׅ/ps;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    :cond_3
    if-eqz v2, :cond_4

    .line 60
    .line 61
    iget-object v1, v0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 62
    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2}, Lׅ/ps;->A()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_4

    .line 70
    .line 71
    const-string v3, "androidx.core.app.extra.COMPAT_TEMPLATE"

    .line 72
    .line 73
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    return-object v0
.end method
