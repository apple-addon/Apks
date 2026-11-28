.class public final LJ4/a3$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ4/a3$d;->u()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZf/l<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz3/y;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/net/Uri;

.field public final synthetic d:J

.field public final synthetic e:LJ4/a3$d;


# direct methods
.method public constructor <init>(LJ4/a3$d;Lz3/y;Ljava/lang/String;Landroid/net/Uri;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/a3$d$a;->e:LJ4/a3$d;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/a3$d$a;->a:Lz3/y;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/a3$d$a;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/a3$d$a;->c:Landroid/net/Uri;

    .line 11
    .line 12
    iput-wide p5, p0, LJ4/a3$d$a;->d:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/a3$d$a;->e:LJ4/a3$d;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/a3$d;->e:LJ4/a3;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/a3;->r:LJ4/a3$d$a;

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v0, "Failed to load bitmap: "

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Landroid/graphics/Bitmap;

    .line 3
    .line 4
    iget-object p1, p0, LJ4/a3$d$a;->e:LJ4/a3$d;

    .line 5
    .line 6
    iget-object v6, p1, LJ4/a3$d;->e:LJ4/a3;

    .line 7
    .line 8
    iget-object v0, v6, LJ4/a3;->r:LJ4/a3$d$a;

    .line 9
    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v2, p0, LJ4/a3$d$a;->c:Landroid/net/Uri;

    .line 14
    .line 15
    iget-wide v3, p0, LJ4/a3$d$a;->d:J

    .line 16
    .line 17
    iget-object v0, p0, LJ4/a3$d$a;->a:Lz3/y;

    .line 18
    .line 19
    iget-object v1, p0, LJ4/a3$d$a;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, LJ4/t;->n(Lz3/y;Ljava/lang/String;Landroid/net/Uri;JLandroid/graphics/Bitmap;)LK4/z;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object v0, v6, LJ4/a3;->l:LK4/A;

    .line 26
    .line 27
    invoke-static {v0, p0}, LJ4/a3;->C(LK4/A;LK4/z;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p1, LJ4/a3$d;->e:LJ4/a3;

    .line 31
    .line 32
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 33
    .line 34
    iget-object p1, p0, LJ4/G2;->o:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance v0, LJ4/z2;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {v0, p0, v1}, LJ4/z2;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
