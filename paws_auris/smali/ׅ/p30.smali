.class public final Lׅ/p30;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/SharedPreferences$Editor;


# instance fields
.field public final B:Ljava/util/ArrayList;

.field public final synthetic А:Lׅ/x30;

.field public В:Z


# direct methods
.method public constructor <init>(Lׅ/x30;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    iget-boolean p1, p1, Lׅ/x30;->B:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iput-object p1, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final apply()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/p30;->В:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/x30;->Н()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lׅ/p30;->В:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final clear()Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/x30;->А()Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final commit()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/p30;->В:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/x30;->A()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v1, p0, Lׅ/p30;->В:Z

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    return v1
.end method

.method public final putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lׅ/x30;->В(Ljava/lang/String;Z)Lׅ/q30;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-boolean v0, v0, Lׅ/x30;->B:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-object p0
.end method

.method public final putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lׅ/x30;->B(Ljava/lang/String;F)Lׅ/r30;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-boolean v0, v0, Lׅ/x30;->B:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-object p0
.end method

.method public final putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 5
    .line 6
    invoke-virtual {v0, p2, p1}, Lׅ/x30;->Х(ILjava/lang/String;)Lׅ/s30;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-boolean v0, v0, Lׅ/x30;->B:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-object p0
.end method

.method public final putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lׅ/x30;->X(Ljava/lang/String;J)Lׅ/t30;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-boolean p3, v0, Lׅ/x30;->B:Z

    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-object p0
.end method

.method public final putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lׅ/p30;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 7
    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lׅ/x30;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/u30;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-boolean v0, v0, Lׅ/x30;->B:Z

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    iget-object p2, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-object p0
.end method

.method public final putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lׅ/p30;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 7
    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lׅ/x30;->y(Ljava/lang/String;Ljava/util/Set;)Lׅ/v30;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-boolean v0, v0, Lׅ/x30;->B:Z

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    iget-object p2, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-object p0
.end method

.method public final remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/p30;->А:Lׅ/x30;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v2, 0x400

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-le v1, v2, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v1, v0, Lׅ/x30;->A:Lj$/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    :cond_2
    if-eqz v3, :cond_3

    .line 29
    .line 30
    iget-object v1, v0, Lׅ/x30;->А:Lׅ/k30;

    .line 31
    .line 32
    invoke-virtual {v1}, Lׅ/k30;->А()V

    .line 33
    .line 34
    .line 35
    :cond_3
    :goto_0
    if-eqz v3, :cond_4

    .line 36
    .line 37
    iget-boolean v0, v0, Lׅ/x30;->B:Z

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    iget-object v0, p0, Lׅ/p30;->B:Ljava/util/ArrayList;

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_4
    :goto_1
    return-object p0
.end method
