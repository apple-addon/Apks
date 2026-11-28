.class public final LF3/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/j$a;
    }
.end annotation


# static fields
.field public static final e:LTf/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTf/r<",
            "LZf/r;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LZf/r;

.field public final b:LF3/o$a;

.field public final c:I

.field public final d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF3/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LTf/s;->a(LTf/r;)LTf/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LF3/j;->e:LTf/r;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(LF3/j$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v0, LF3/o$a;

    .line 8
    .line 9
    iget-object v1, p1, LF3/j$a;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v0, v1}, LF3/o$a;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LF3/j;->b:LF3/o$a;

    .line 15
    .line 16
    sget-object v0, LF3/j;->e:LTf/r;

    .line 17
    .line 18
    invoke-interface {v0}, LTf/r;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, LZf/r;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LF3/j;->a:LZf/r;

    .line 28
    .line 29
    iget v0, p1, LF3/j$a;->b:I

    .line 30
    .line 31
    iput v0, p0, LF3/j;->c:I

    .line 32
    .line 33
    iget-boolean p1, p1, LF3/j$a;->c:Z

    .line 34
    .line 35
    iput-boolean p1, p0, LF3/j;->d:Z

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final b(Landroid/net/Uri;)LZf/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LF3/i;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LF3/i;-><init>(LF3/j;Landroid/net/Uri;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LF3/j;->a:LZf/r;

    .line 7
    .line 8
    invoke-interface {p0, v0}, LZf/r;->submit(Ljava/util/concurrent/Callable;)LZf/q;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final c([B)LZf/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LF3/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LF3/h;-><init>(LF3/j;[B)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LF3/j;->a:LZf/r;

    .line 7
    .line 8
    invoke-interface {p0, v0}, LZf/r;->submit(Ljava/util/concurrent/Callable;)LZf/q;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
