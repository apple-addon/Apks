.class public Lz5/B1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz5/i1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz5/B1$b;
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/String; = "INTENT_CLIENT_CONFIG"


# instance fields
.field public a:Lz5/i1$a;

.field public b:Landroid/app/Activity;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz5/B1$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lz5/B1;Lz5/B1$b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lz5/B1;->j(Lz5/B1$b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lz5/B1;Lz5/B1$b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lz5/B1;->k(Lz5/B1$b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lz5/B1;->m(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lz5/B1;Lz5/B1$b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lz5/B1;->l(Lz5/B1$b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->onClickListener:Landroid/view/View$OnClickListener;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic n(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###ip:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p0, " ,port:"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static o()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz5/B1$b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "persisClientConfigs_jellyfin"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    :try_start_0
    new-instance v1, Lcom/google/gson/Gson;

    .line 24
    .line 25
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lz5/B1$a;

    .line 29
    .line 30
    invoke-direct {v2}, Lz5/B1$a;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    return-object v0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public static p(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz5/B1$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/google/gson/Gson;

    .line 14
    .line 15
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v1, "persisClientConfigs_jellyfin"

    .line 23
    .line 24
    invoke-interface {v0, v1, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public a(Lz5/i1$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/B1;->a:Lz5/i1$a;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz5/B1;->h()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 9

    .line 1
    new-instance v8, Lz5/B1$b;

    .line 2
    .line 3
    const-string v4, "1.13.0"

    .line 4
    .line 5
    const-string v5, "_auraudio_"

    .line 6
    .line 7
    move-object v0, v8

    .line 8
    move-object v1, p2

    .line 9
    move-object v2, p3

    .line 10
    move-object v3, p4

    .line 11
    move-object v6, p1

    .line 12
    move v7, p6

    .line 13
    invoke-direct/range {v0 .. v7}, Lz5/B1$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {p5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    new-instance p1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string p2, ""

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide p2

    .line 36
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v8, p1}, Lz5/B1$b;->a(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lz5/B1;->c:Ljava/util/List;

    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-interface {p1, p2, v8}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    iget-object p2, p0, Lz5/B1;->c:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    if-eqz p3, :cond_2

    .line 64
    .line 65
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    check-cast p3, Lz5/B1$b;

    .line 70
    .line 71
    invoke-virtual {p3}, Lz5/B1$b;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p4

    .line 75
    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-eqz p4, :cond_1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 p3, 0x0

    .line 83
    :goto_0
    if-nez p3, :cond_3

    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    iput-object p1, p3, Lz5/B1$b;->j:Ljava/lang/String;

    .line 87
    .line 88
    iget-object p1, v8, Lz5/B1$b;->a:Ljava/lang/String;

    .line 89
    .line 90
    iput-object p1, p3, Lz5/B1$b;->a:Ljava/lang/String;

    .line 91
    .line 92
    iget-object p1, v8, Lz5/B1$b;->b:Ljava/lang/String;

    .line 93
    .line 94
    iput-object p1, p3, Lz5/B1$b;->b:Ljava/lang/String;

    .line 95
    .line 96
    iget-object p1, v8, Lz5/B1$b;->c:Ljava/lang/String;

    .line 97
    .line 98
    iput-object p1, p3, Lz5/B1$b;->c:Ljava/lang/String;

    .line 99
    .line 100
    iget-object p1, v8, Lz5/B1$b;->d:Ljava/lang/String;

    .line 101
    .line 102
    iput-object p1, p3, Lz5/B1$b;->d:Ljava/lang/String;

    .line 103
    .line 104
    iget-object p1, v8, Lz5/B1$b;->e:Ljava/lang/String;

    .line 105
    .line 106
    iput-object p1, p3, Lz5/B1$b;->e:Ljava/lang/String;

    .line 107
    .line 108
    iget-boolean p1, v8, Lz5/B1$b;->i:Z

    .line 109
    .line 110
    iput-boolean p1, p3, Lz5/B1$b;->i:Z

    .line 111
    .line 112
    iput-boolean p6, p3, Lz5/B1$b;->f:Z

    .line 113
    .line 114
    :goto_1
    iget-object p1, p0, Lz5/B1;->c:Ljava/util/List;

    .line 115
    .line 116
    invoke-static {p1}, Lz5/B1;->p(Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lz5/B1;->a:Lz5/i1$a;

    .line 120
    .line 121
    iget-object p2, p0, Lz5/B1;->c:Ljava/util/List;

    .line 122
    .line 123
    invoke-interface {p1, p2}, Lz5/i1$a;->f(Ljava/util/List;)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final g(Lz5/B1$b;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz5/B1$b;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 7
    .line 8
    iget-object v2, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 9
    .line 10
    const v3, 0x7f1301a4

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Lz5/y1;

    .line 18
    .line 19
    invoke-direct {v3, p0, p1}, Lz5/y1;-><init>(Lz5/B1;Lz5/B1$b;)V

    .line 20
    .line 21
    .line 22
    const v4, 0x7f080218

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, v4, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 32
    .line 33
    iget-object v2, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 34
    .line 35
    const v3, 0x7f13024b

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Lz5/z1;

    .line 43
    .line 44
    invoke-direct {v3, p0, p1}, Lz5/z1;-><init>(Lz5/B1;Lz5/B1$b;)V

    .line 45
    .line 46
    .line 47
    const v4, 0x7f08029d

    .line 48
    .line 49
    .line 50
    invoke-direct {v1, v4, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 57
    .line 58
    iget-object v2, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 59
    .line 60
    const v3, 0x7f1301de

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    new-instance v3, Lz5/A1;

    .line 68
    .line 69
    invoke-direct {v3, p0, p1}, Lz5/A1;-><init>(Lz5/B1;Lz5/B1$b;)V

    .line 70
    .line 71
    .line 72
    const p1, 0x7f0803e5

    .line 73
    .line 74
    .line 75
    invoke-direct {v1, p1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    return-object v0
.end method

.method public final h()V
    .locals 2

    .line 1
    invoke-static {}, Lz5/B1;->o()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lz5/B1;->c:Ljava/util/List;

    .line 6
    .line 7
    iget-object v1, p0, Lz5/B1;->a:Lz5/i1$a;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lz5/i1$a;->f(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final i(Landroid/content/Context;LP6/A;Ljava/lang/String;Lz5/B1$b;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p4}, Lz5/B1;->g(Lz5/B1$b;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0a0258

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/widget/ListView;

    .line 17
    .line 18
    iget-object v1, p2, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    new-instance p3, Lcom/auraudio/music/ui/adapters/DialogAdapter2;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-direct {p3, p1, p4, v1, v2}, Lcom/auraudio/music/ui/adapters/DialogAdapter2;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p3}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Lz5/x1;

    .line 34
    .line 35
    invoke-direct {p1, p4, p2}, Lz5/x1;-><init>(Ljava/util/List;LP6/A;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final synthetic j(Lz5/B1$b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lz5/B1;->r(Lz5/B1$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic k(Lz5/B1$b;Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lz5/B1;->a:Lz5/i1$a;

    .line 2
    .line 3
    iget-object v1, p1, Lz5/B1$b;->j:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p1, Lz5/B1$b;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p1, Lz5/B1$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p1, Lz5/B1$b;->c:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1}, Lz5/B1$b;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-boolean v6, p1, Lz5/B1$b;->f:Z

    .line 16
    .line 17
    invoke-interface/range {v0 .. v6}, Lz5/i1$a;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final synthetic l(Lz5/B1$b;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lz5/B1;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lz5/B1;->c:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p1}, Lz5/B1;->p(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lz5/B1;->a:Lz5/i1$a;

    .line 12
    .line 13
    iget-object p2, p0, Lz5/B1;->c:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p1, p2}, Lz5/i1$a;->f(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/B1;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickServerAddButton()V
    .locals 7

    .line 1
    iget-object v0, p0, Lz5/B1;->a:Lz5/i1$a;

    .line 2
    .line 3
    const-string v5, ""

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const-string v1, ""

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    const-string v3, ""

    .line 11
    .line 12
    const-string v4, ""

    .line 13
    .line 14
    invoke-interface/range {v0 .. v6}, Lz5/i1$a;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lz5/B1;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lz5/B1$b;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lz5/B1;->r(Lz5/B1$b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lz5/B1;->q(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onItemOptionClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lz5/B1;->q(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/B1;->h()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onServerAdded(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lz5/B1;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public q(Landroid/content/Context;I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lz5/B1;->c:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lz5/B1$b;

    .line 42
    .line 43
    iget-object v1, p2, Lz5/B1$b;->j:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, p1, v0, v1, p2}, Lz5/B1;->i(Landroid/content/Context;LP6/A;Ljava/lang/String;Lz5/B1$b;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, LP6/A;->show()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final r(Lz5/B1$b;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/jellyfin/activity/JellyfinMainActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "INTENT_CLIENT_CONFIG"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lz5/B1;->b:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
