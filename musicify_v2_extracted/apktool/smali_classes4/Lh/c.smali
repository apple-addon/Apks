.class public final LLh/c;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLh/c$c;,
        LLh/c$d;,
        LLh/c$a;,
        LLh/c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lde/f;"
    }
.end annotation


# instance fields
.field public final b:LLh/a;

.field public final c:LOh/f;

.field public final d:I


# direct methods
.method public constructor <init>(LLh/a;LOh/f;I)V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LLh/c;->b:LLh/a;

    .line 6
    .line 7
    iput-object p2, p0, LLh/c;->c:LOh/f;

    .line 8
    .line 9
    iput p3, p0, LLh/c;->d:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a1()I
    .locals 0

    .line 1
    iget-object p0, p0, LLh/c;->b:LLh/a;

    .line 2
    .line 3
    iget p0, p0, LLh/a;->c:I

    .line 4
    .line 5
    return p0
.end method

.method public final h1(I[Lzk/b;[Lzk/b;Lzh/l$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "Lzk/b<",
            "-TT;>;[",
            "Lzk/b<",
            "TT;>;",
            "Lzh/l$b;",
            ")V"
        }
    .end annotation

    .line 1
    aget-object p2, p2, p1

    .line 2
    .line 3
    new-instance v0, LTh/h;

    .line 4
    .line 5
    iget p0, p0, LLh/c;->d:I

    .line 6
    .line 7
    invoke-direct {v0, p0}, LTh/h;-><init>(I)V

    .line 8
    .line 9
    .line 10
    instance-of v1, p2, LTh/a;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v1, LLh/c$c;

    .line 15
    .line 16
    check-cast p2, LTh/a;

    .line 17
    .line 18
    invoke-direct {v1, p2, p0, v0, p4}, LLh/c$c;-><init>(LTh/a;ILTh/h;Lzh/l$b;)V

    .line 19
    .line 20
    .line 21
    aput-object v1, p3, p1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v1, LLh/c$d;

    .line 25
    .line 26
    invoke-direct {v1, p2, p0, v0, p4}, LLh/c$d;-><init>(Lzk/b;ILTh/h;Lzh/l$b;)V

    .line 27
    .line 28
    .line 29
    aput-object v1, p3, p1

    .line 30
    .line 31
    return-void
.end method
