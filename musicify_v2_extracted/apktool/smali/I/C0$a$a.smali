.class public final LI/C0$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/D1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI/C0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;",
        "Lz0/D1<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LI/C0$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>.d<TT;TV;>;"
        }
    .end annotation
.end field

.field public b:Lkotlin/jvm/internal/n;

.field public c:Lkotlin/jvm/internal/n;

.field public final synthetic d:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>.a<TT;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/C0$a;LI/C0$d;Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "TS;>.d<TT;TV;>;",
            "Loi/l<",
            "-",
            "LI/C0$b<",
            "TS;>;+",
            "LI/E<",
            "TT;>;>;",
            "Loi/l<",
            "-TS;+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/C0$a$a;->d:LI/C0$a;

    .line 5
    .line 6
    iput-object p2, p0, LI/C0$a$a;->a:LI/C0$d;

    .line 7
    .line 8
    check-cast p3, Lkotlin/jvm/internal/n;

    .line 9
    .line 10
    iput-object p3, p0, LI/C0$a$a;->b:Lkotlin/jvm/internal/n;

    .line 11
    .line 12
    check-cast p4, Lkotlin/jvm/internal/n;

    .line 13
    .line 14
    iput-object p4, p0, LI/C0$a$a;->c:Lkotlin/jvm/internal/n;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final d(LI/C0$b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0$b<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI/C0$a$a;->c:Lkotlin/jvm/internal/n;

    .line 2
    .line 3
    invoke-interface {p1}, LI/C0$b;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LI/C0$a$a;->d:LI/C0$a;

    .line 12
    .line 13
    iget-object v1, v1, LI/C0$a;->c:LI/C0;

    .line 14
    .line 15
    invoke-virtual {v1}, LI/C0;->f()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v2, p0, LI/C0$a$a;->a:LI/C0$d;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, LI/C0$a$a;->c:Lkotlin/jvm/internal/n;

    .line 24
    .line 25
    invoke-interface {p1}, LI/C0$b;->e()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v1, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object p0, p0, LI/C0$a$a;->b:Lkotlin/jvm/internal/n;

    .line 34
    .line 35
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, LI/E;

    .line 40
    .line 41
    invoke-virtual {v2, v1, v0, p0}, LI/C0$d;->h(Ljava/lang/Object;Ljava/lang/Object;LI/E;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    iget-object p0, p0, LI/C0$a$a;->b:Lkotlin/jvm/internal/n;

    .line 46
    .line 47
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, LI/E;

    .line 52
    .line 53
    invoke-virtual {v2, v0, p0}, LI/C0$d;->j(Ljava/lang/Object;LI/E;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI/C0$a$a;->d:LI/C0$a;

    .line 2
    .line 3
    iget-object v0, v0, LI/C0$a;->c:LI/C0;

    .line 4
    .line 5
    invoke-virtual {v0}, LI/C0;->e()LI/C0$b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, LI/C0$a$a;->d(LI/C0$b;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LI/C0$a$a;->a:LI/C0$d;

    .line 13
    .line 14
    iget-object p0, p0, LI/C0$d;->h:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
