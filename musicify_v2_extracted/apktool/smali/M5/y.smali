.class public final synthetic LM5/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LM5/c;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Landroidx/lifecycle/MutableLiveData;

.field public final synthetic e:LT1/c$a;


# direct methods
.method public synthetic constructor <init>(LM5/c;Ljava/lang/String;Loi/a;Landroidx/lifecycle/MutableLiveData;LT1/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM5/y;->a:LM5/c;

    .line 5
    .line 6
    iput-object p2, p0, LM5/y;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LM5/y;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LM5/y;->d:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    iput-object p5, p0, LM5/y;->e:LT1/c$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LM5/y;->b:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LM5/y;->c:Loi/a;

    .line 4
    .line 5
    iget-object v2, p0, LM5/y;->d:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    iget-object v3, p0, LM5/y;->e:LT1/c$a;

    .line 8
    .line 9
    iget-object p0, p0, LM5/y;->a:LM5/c;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Landroid/os/Trace;->isEnabled()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string p0, "label"

    .line 24
    .line 25
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lu5/a;->b(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 29
    .line 30
    .line 31
    :cond_0
    :try_start_1
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    sget-object p0, LM5/v;->a:LM5/v$a$c;

    .line 35
    .line 36
    invoke-virtual {v2, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, p0}, LT1/c$a;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    :try_start_2
    new-instance v0, LM5/v$a$a;

    .line 45
    .line 46
    invoke-direct {v0, p0}, LM5/v$a$a;-><init>(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p0}, LT1/c$a;->c(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void

    .line 63
    :catchall_1
    move-exception p0

    .line 64
    if-eqz v4, :cond_2

    .line 65
    .line 66
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 67
    .line 68
    .line 69
    :cond_2
    throw p0
.end method
