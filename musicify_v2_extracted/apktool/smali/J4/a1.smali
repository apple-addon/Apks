.class public final synthetic LJ4/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Lz3/w;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Lz3/w;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/a1;->a:LJ4/e1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/a1;->b:Lz3/w;

    .line 7
    .line 8
    iput-wide p3, p0, LJ4/a1;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 10

    .line 1
    iget-object v0, p0, LJ4/a1;->a:LJ4/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    iget-object v3, p0, LJ4/a1;->b:Lz3/w;

    .line 9
    .line 10
    invoke-virtual {v3, v1, v2}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    iget-object v5, v0, LJ4/e1;->c:LJ4/z1;

    .line 15
    .line 16
    iget-wide v8, p0, LJ4/a1;->c:J

    .line 17
    .line 18
    move-object v4, p1

    .line 19
    move v6, p2

    .line 20
    invoke-interface/range {v4 .. v9}, LJ4/r;->B2(LJ4/q;ILandroid/os/Bundle;J)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
