.class public final LJi/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWi/s;


# instance fields
.field public final a:Ljava/lang/ClassLoader;

.field public final b:Lrj/d;


# direct methods
.method public constructor <init>(Ljava/lang/ClassLoader;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJi/g;->a:Ljava/lang/ClassLoader;

    .line 5
    .line 6
    new-instance p1, Lrj/d;

    .line 7
    .line 8
    invoke-direct {p1}, Lrj/d;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LJi/g;->b:Lrj/d;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Ldj/b;Lcj/e;)LWi/s$a$b;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jvmMetadataVersion"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p1, Ldj/b;->b:Ldj/c;

    .line 12
    .line 13
    iget-object p2, p2, Ldj/c;->a:Ldj/d;

    .line 14
    .line 15
    iget-object p2, p2, Ldj/d;->a:Ljava/lang/String;

    .line 16
    .line 17
    const/16 v0, 0x24

    .line 18
    .line 19
    const/16 v1, 0x2e

    .line 20
    .line 21
    invoke-static {p2, v1, v0}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget-object p1, p1, Ldj/b;->a:Ldj/c;

    .line 26
    .line 27
    iget-object v0, p1, Ldj/c;->a:Ldj/d;

    .line 28
    .line 29
    invoke-virtual {v0}, Ldj/d;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    :goto_0
    iget-object p0, p0, LJi/g;->a:Ljava/lang/ClassLoader;

    .line 55
    .line 56
    invoke-static {p0, p2}, LJi/e;->i(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    invoke-static {p0}, LJi/f$a;->a(Ljava/lang/Class;)LJi/f;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_1

    .line 67
    .line 68
    new-instance p1, LWi/s$a$b;

    .line 69
    .line 70
    invoke-direct {p1, p0}, LWi/s$a$b;-><init>(LJi/f;)V

    .line 71
    .line 72
    .line 73
    return-object p1

    .line 74
    :cond_1
    const/4 p0, 0x0

    .line 75
    return-object p0
.end method

.method public final b(LUi/g;Lcj/e;)LWi/s$a$b;
    .locals 1

    .line 1
    const-string v0, "javaClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jvmMetadataVersion"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, LUi/g;->c()Ldj/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x0

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 19
    .line 20
    iget-object p1, p1, Ldj/d;->a:Ljava/lang/String;

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p0, p0, LJi/g;->a:Ljava/lang/ClassLoader;

    .line 26
    .line 27
    invoke-static {p0, p1}, LJi/e;->i(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-static {p0}, LJi/f$a;->a(Ljava/lang/Class;)LJi/f;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    new-instance p1, LWi/s$a$b;

    .line 40
    .line 41
    invoke-direct {p1, p0}, LWi/s$a$b;-><init>(LJi/f;)V

    .line 42
    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_1
    :goto_0
    return-object p2
.end method
