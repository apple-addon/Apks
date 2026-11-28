.class public final synthetic LU/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/M;

.field public final synthetic b:LU/L;

.field public final synthetic c:LU/e;


# direct methods
.method public synthetic constructor <init>(Lz0/M;LU/L;LU/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU/q;->a:Lz0/M;

    .line 5
    .line 6
    iput-object p2, p0, LU/q;->b:LU/L;

    .line 7
    .line 8
    iput-object p3, p0, LU/q;->c:LU/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LU/q;->a:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU/k;

    .line 8
    .line 9
    new-instance v1, LW/z0;

    .line 10
    .line 11
    iget-object v2, p0, LU/q;->b:LU/L;

    .line 12
    .line 13
    iget-object v3, v2, LU/L;->e:LU/F;

    .line 14
    .line 15
    iget-object v3, v3, LU/F;->e:LW/a0;

    .line 16
    .line 17
    invoke-virtual {v3}, LW/a0;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Lui/f;

    .line 22
    .line 23
    invoke-direct {v1, v3, v0}, LW/z0;-><init>(Lui/f;LW/r;)V

    .line 24
    .line 25
    .line 26
    new-instance v3, LU/p;

    .line 27
    .line 28
    iget-object p0, p0, LU/q;->c:LU/e;

    .line 29
    .line 30
    invoke-direct {v3, v2, v0, p0, v1}, LU/p;-><init>(LU/L;LU/k;LU/e;LW/z0;)V

    .line 31
    .line 32
    .line 33
    return-object v3
.end method
