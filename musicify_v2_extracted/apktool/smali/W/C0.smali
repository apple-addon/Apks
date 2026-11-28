.class public final synthetic LW/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/i1;


# instance fields
.field public final synthetic a:LW/D0$a;

.field public final synthetic b:LW/b;


# direct methods
.method public synthetic constructor <init>(LW/D0$a;LW/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/C0;->a:LW/D0$a;

    .line 5
    .line 6
    iput-object p2, p0, LW/C0;->b:LW/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c()Z
    .locals 7

    .line 1
    iget-object v0, p0, LW/C0;->a:LW/D0$a;

    .line 2
    .line 3
    iget-boolean v1, v0, LW/D0$a;->r:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LW/D0$a;->l()V

    .line 8
    .line 9
    .line 10
    iget-wide v1, v0, LW/D0$a;->p:J

    .line 11
    .line 12
    iget-object p0, p0, LW/C0;->b:LW/b;

    .line 13
    .line 14
    iget-wide v3, p0, LW/b;->a:J

    .line 15
    .line 16
    invoke-static {v1, v2, v3, v4}, LW/b;->a(JJ)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    iput-wide v1, p0, LW/b;->a:J

    .line 21
    .line 22
    iget-wide v3, v0, LW/D0$a;->o:J

    .line 23
    .line 24
    iget-wide v5, p0, LW/b;->b:J

    .line 25
    .line 26
    add-long/2addr v1, v5

    .line 27
    invoke-virtual {v0, v3, v4, v1, v2}, LW/D0$a;->k(JJ)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    xor-int/lit8 p0, p0, 0x1

    .line 32
    .line 33
    iput-boolean p0, v0, LW/D0$a;->r:Z

    .line 34
    .line 35
    :cond_0
    iget-boolean p0, v0, LW/D0$a;->r:Z

    .line 36
    .line 37
    return p0
.end method
