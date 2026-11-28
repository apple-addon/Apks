.class public final synthetic LJ4/w2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/G2$e;


# instance fields
.field public final synthetic a:LJ4/u4;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:LJ4/q2$e;


# direct methods
.method public synthetic constructor <init>(LJ4/u4;ZZLJ4/q2$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/w2;->a:LJ4/u4;

    .line 5
    .line 6
    iput-boolean p2, p0, LJ4/w2;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/w2;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, LJ4/w2;->d:LJ4/q2$e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(LJ4/q2$d;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/w2;->d:LJ4/q2$e;

    .line 2
    .line 3
    iget v6, v0, LJ4/q2$e;->c:I

    .line 4
    .line 5
    iget-object v3, p0, LJ4/w2;->a:LJ4/u4;

    .line 6
    .line 7
    iget-boolean v4, p0, LJ4/w2;->b:Z

    .line 8
    .line 9
    iget-boolean v5, p0, LJ4/w2;->c:Z

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    move v2, p2

    .line 13
    invoke-interface/range {v1 .. v6}, LJ4/q2$d;->b(ILJ4/u4;ZZI)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
