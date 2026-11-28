.class public LG4/a$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/String;

.field public final synthetic c:LG4/a;


# direct methods
.method public constructor <init>(LG4/a;Ljava/util/List;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG4/a$m;->c:LG4/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LG4/a$m;->a:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LG4/a$m;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 2
    .line 3
    invoke-static {v0}, LG4/a;->l(LG4/a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "\u5f00\u542f\u7ebf\u7a0b\u6210\u529f\uff0c\u6b63\u5728\u8fd0\u884c"

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 13
    .line 14
    iget-object v1, p0, LG4/a$m;->a:Ljava/util/List;

    .line 15
    .line 16
    invoke-static {v0, v1}, LG4/a;->h(LG4/a;Ljava/util/List;)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-static {v0, v1}, LG4/a;->g(LG4/a;I)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {v0, v1}, LG4/a;->d(LG4/a;I)I

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 30
    .line 31
    iget-object v1, p0, LG4/a$m;->a:Ljava/util/List;

    .line 32
    .line 33
    iget-object v2, p0, LG4/a$m;->b:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, LG4/a;->O(Ljava/util/List;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 39
    .line 40
    iget-object v0, v0, LG4/a;->o:Landroid/os/Handler;

    .line 41
    .line 42
    const/4 v1, 0x7

    .line 43
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, LG4/a$m;->c:LG4/a;

    .line 48
    .line 49
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 55
    .line 56
    iget-object v0, v0, LG4/a;->o:Landroid/os/Handler;

    .line 57
    .line 58
    const/4 v1, 0x2

    .line 59
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, LG4/a$m;->c:LG4/a;

    .line 64
    .line 65
    iget-object v1, v1, LG4/a;->o:Landroid/os/Handler;

    .line 66
    .line 67
    const-wide/16 v2, 0x12c

    .line 68
    .line 69
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 73
    .line 74
    invoke-static {v0}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_0

    .line 79
    .line 80
    iget-object v0, p0, LG4/a$m;->c:LG4/a;

    .line 81
    .line 82
    invoke-static {v0}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iget-object v1, p0, LG4/a$m;->a:Ljava/util/List;

    .line 87
    .line 88
    iget-object v2, p0, LG4/a$m;->b:Ljava/lang/String;

    .line 89
    .line 90
    invoke-interface {v0, v1, v2}, LG4/a$l;->a(Ljava/util/List;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_0
    return-void
.end method
