.class public final synthetic LJ4/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/d0;->a:LJ4/e1;

    .line 5
    .line 6
    iput-boolean p2, p0, LJ4/d0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/d0;->a:LJ4/e1;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/d0;->b:Z

    .line 6
    .line 7
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->k2(LJ4/q;IZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
