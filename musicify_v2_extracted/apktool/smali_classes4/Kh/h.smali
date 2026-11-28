.class public final LKh/h;
.super Lzh/m;
.source "MusicApp"

# interfaces
.implements LGh/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/m<",
        "TT;>;",
        "LGh/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LKh/j;


# direct methods
.method public constructor <init>(LKh/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/h;->a:LKh/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LKh/g;
    .locals 1

    .line 1
    new-instance v0, LKh/g;

    .line 2
    .line 3
    iget-object p0, p0, LKh/h;->a:LKh/j;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LKh/g;-><init>(LKh/j;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final k(Lzh/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LKh/h$a;-><init>(Lzh/o;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/h;->a:LKh/j;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lzh/i;->d(Lzh/k;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
