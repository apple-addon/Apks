.class public final synthetic LJ4/f1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1$e;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/e1$e;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/f1;->a:LJ4/e1$e;

    .line 5
    .line 6
    iput p2, p0, LJ4/f1;->b:I

    .line 7
    .line 8
    iput p3, p0, LJ4/f1;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/f1;->a:LJ4/e1$e;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/e1$e;->a:LJ4/e1;

    .line 4
    .line 5
    iget v1, p0, LJ4/f1;->b:I

    .line 6
    .line 7
    iget p0, p0, LJ4/f1;->c:I

    .line 8
    .line 9
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 10
    .line 11
    invoke-interface {p1, v0, p2, v1, p0}, LJ4/r;->x2(LJ4/q;III)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
