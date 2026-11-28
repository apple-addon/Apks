.class public final LKh/e;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LKh/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:LFh/a$e;

.field public final c:LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/e<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LFh/a$d;

.field public final e:LFh/a$d;


# direct methods
.method public constructor <init>(Lzh/i;LDh/e;)V
    .locals 2

    .line 1
    sget-object v0, LFh/a;->d:LFh/a$e;

    .line 2
    .line 3
    sget-object v1, LFh/a;->c:LFh/a$d;

    .line 4
    .line 5
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, LKh/e;->b:LFh/a$e;

    .line 9
    .line 10
    iput-object p2, p0, LKh/e;->c:LDh/e;

    .line 11
    .line 12
    iput-object v1, p0, LKh/e;->d:LFh/a$d;

    .line 13
    .line 14
    iput-object v1, p0, LKh/e;->e:LFh/a$d;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/e$a;

    .line 2
    .line 3
    iget-object v2, p0, LKh/e;->b:LFh/a$e;

    .line 4
    .line 5
    iget-object v3, p0, LKh/e;->c:LDh/e;

    .line 6
    .line 7
    iget-object v4, p0, LKh/e;->d:LFh/a$d;

    .line 8
    .line 9
    iget-object v5, p0, LKh/e;->e:LFh/a$d;

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, LKh/e$a;-><init>(Lzh/k;LFh/a$e;LDh/e;LFh/a$d;LFh/a$d;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LKh/a;->a:Lzh/j;

    .line 16
    .line 17
    invoke-interface {p0, v0}, Lzh/j;->d(Lzh/k;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
