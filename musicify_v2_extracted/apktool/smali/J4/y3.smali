.class public final synthetic LJ4/y3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/i4;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/y3;->a:LJ4/i4;

    .line 5
    .line 6
    iput p2, p0, LJ4/y3;->b:I

    .line 7
    .line 8
    iput p3, p0, LJ4/y3;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget-object p1, p0, LJ4/y3;->a:LJ4/i4;

    .line 4
    .line 5
    iget-object v0, p1, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LJ4/G2;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object p1, p1, LJ4/i4;->m:LJ4/i4$g;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget v0, p0, LJ4/y3;->b:I

    .line 21
    .line 22
    iget p0, p0, LJ4/y3;->c:I

    .line 23
    .line 24
    invoke-virtual {p1, v0, p0}, LJ4/i4$g;->setFixedSize(II)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
