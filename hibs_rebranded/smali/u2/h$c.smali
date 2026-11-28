.class public Lu2/h$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu2/h;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Intent;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lu2/h;


# direct methods
.method public constructor <init>(Lu2/h;Landroid/content/Intent;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu2/h$c;->c:Lu2/h;

    .line 2
    .line 3
    iput-object p2, p0, Lu2/h$c;->a:Landroid/content/Intent;

    .line 4
    .line 5
    iput-object p3, p0, Lu2/h$c;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lu2/h$c;->c:Lu2/h;

    .line 2
    .line 3
    invoke-static {v0}, Lu2/h;->l(Lu2/h;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lu2/h$c;->c:Lu2/h;

    .line 10
    .line 11
    invoke-static {v0}, Lu2/h;->l(Lu2/h;)Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lu2/h$c;->a:Landroid/content/Intent;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lu2/h$c;->c:Lu2/h;

    .line 24
    .line 25
    invoke-static {v0}, Lu2/h;->h(Lu2/h;)Ls2/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "biz"

    .line 30
    .line 31
    const-string v2, "ErrActNull2"

    .line 32
    .line 33
    const-string v3, ""

    .line 34
    .line 35
    invoke-static {v0, v1, v2, v3}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lu2/h$c;->c:Lu2/h;

    .line 39
    .line 40
    invoke-static {v0}, Lu2/h;->h(Lu2/h;)Ls2/a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ls2/a;->a()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    iget-object v1, p0, Lu2/h$c;->a:Landroid/content/Intent;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :goto_0
    iget-object v1, p0, Lu2/h$c;->c:Lu2/h;

    .line 57
    .line 58
    invoke-static {v1}, Lu2/h;->h(Lu2/h;)Ls2/a;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "biz"

    .line 63
    .line 64
    const-string v3, "ErrActEx2"

    .line 65
    .line 66
    invoke-static {v1, v2, v3, v0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lu2/h$c;->c:Lu2/h;

    .line 70
    .line 71
    invoke-static {v0}, Lu2/h;->l(Lu2/h;)Landroid/app/Activity;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Lu2/h$c;->c:Lu2/h;

    .line 76
    .line 77
    invoke-static {v1}, Lu2/h;->h(Lu2/h;)Ls2/a;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "alipaySdk"

    .line 82
    .line 83
    const-string v3, "startActivityEx"

    .line 84
    .line 85
    invoke-static {v2, v3, v0, v1}, Lu2/n;->u(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ls2/a;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lu2/h$c;->b:Ljava/lang/Object;

    .line 89
    .line 90
    monitor-enter v0

    .line 91
    :try_start_1
    iget-object v1, p0, Lu2/h$c;->c:Lu2/h;

    .line 92
    .line 93
    const-string v2, "scheme_failed"

    .line 94
    .line 95
    invoke-static {v1, v2}, Lu2/h;->g(Lu2/h;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lu2/h$c;->b:Ljava/lang/Object;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catchall_1
    move-exception v1

    .line 105
    :try_start_2
    iget-object v2, p0, Lu2/h$c;->c:Lu2/h;

    .line 106
    .line 107
    invoke-static {v2}, Lu2/h;->h(Lu2/h;)Ls2/a;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const-string v3, "biz"

    .line 112
    .line 113
    const-string v4, "BSAResultEx"

    .line 114
    .line 115
    invoke-static {v2, v3, v4, v1}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    :goto_1
    monitor-exit v0

    .line 119
    :cond_1
    :goto_2
    return-void

    .line 120
    :catchall_2
    move-exception v1

    .line 121
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 122
    throw v1
.end method
