.class public final LIh/d;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "LIh/b<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field public final c:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzk/a<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:I

.field public final f:LRh/e;


# direct methods
.method public constructor <init>(Lzh/c;LDh/g;LRh/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LIh/d;->c:LDh/g;

    .line 5
    .line 6
    const/16 p1, 0x8

    .line 7
    .line 8
    iput p1, p0, LIh/d;->d:I

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput p1, p0, LIh/d;->e:I

    .line 12
    .line 13
    iput-object p3, p0, LIh/d;->f:LRh/e;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 6

    .line 1
    new-instance v0, LIh/d$a;

    .line 2
    .line 3
    iget-object v2, p0, LIh/d;->c:LDh/g;

    .line 4
    .line 5
    iget v3, p0, LIh/d;->d:I

    .line 6
    .line 7
    iget v4, p0, LIh/d;->e:I

    .line 8
    .line 9
    iget-object v5, p0, LIh/d;->f:LRh/e;

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, LIh/d$a;-><init>(Lzh/f;LDh/g;IILRh/e;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LIh/b;->b:Lzh/c;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lzh/c;->g(Lzh/f;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
