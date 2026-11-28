.class public final Landroidx/work/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/a$a;,
        Landroidx/work/a$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/ExecutorService;

.field public final b:LXj/c;

.field public final c:Ljava/util/concurrent/ExecutorService;

.field public final d:LC4/f;

.field public final e:LM5/g;

.field public final f:LM5/t;

.field public final g:LJ4/n;

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:Z

.field public final m:LM5/c;


# direct methods
.method public constructor <init>(Landroidx/work/a$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-static {p1}, LM5/d;->a(Z)Ljava/util/concurrent/ExecutorService;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/work/a;->a:Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    iput-object p1, p0, Landroidx/work/a;->b:LXj/c;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-static {p1}, LM5/d;->a(Z)Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Landroidx/work/a;->c:Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    new-instance v0, LC4/f;

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    invoke-direct {v0, v1}, LC4/f;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Landroidx/work/a;->d:LC4/f;

    .line 29
    .line 30
    sget-object v0, LM5/g;->a:LM5/g;

    .line 31
    .line 32
    iput-object v0, p0, Landroidx/work/a;->e:LM5/g;

    .line 33
    .line 34
    sget-object v0, LM5/t;->b:LM5/t;

    .line 35
    .line 36
    iput-object v0, p0, Landroidx/work/a;->f:LM5/t;

    .line 37
    .line 38
    new-instance v0, LJ4/n;

    .line 39
    .line 40
    invoke-direct {v0}, LJ4/n;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Landroidx/work/a;->g:LJ4/n;

    .line 44
    .line 45
    const/4 v0, 0x4

    .line 46
    iput v0, p0, Landroidx/work/a;->h:I

    .line 47
    .line 48
    const v0, 0x7fffffff

    .line 49
    .line 50
    .line 51
    iput v0, p0, Landroidx/work/a;->i:I

    .line 52
    .line 53
    const/16 v0, 0x14

    .line 54
    .line 55
    iput v0, p0, Landroidx/work/a;->k:I

    .line 56
    .line 57
    const/16 v0, 0x8

    .line 58
    .line 59
    iput v0, p0, Landroidx/work/a;->j:I

    .line 60
    .line 61
    iput-boolean p1, p0, Landroidx/work/a;->l:Z

    .line 62
    .line 63
    new-instance p1, LM5/c;

    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    invoke-direct {p1, v0}, LM5/c;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Landroidx/work/a;->m:LM5/c;

    .line 70
    .line 71
    return-void
.end method
