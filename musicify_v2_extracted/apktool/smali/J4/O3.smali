.class public final synthetic LJ4/O3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LJ4/O3;->a:Z

    .line 5
    .line 6
    iput p2, p0, LJ4/O3;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget-boolean v0, p0, LJ4/O3;->a:Z

    .line 4
    .line 5
    iget p0, p0, LJ4/O3;->b:I

    .line 6
    .line 7
    invoke-virtual {p1, p0, v0}, LJ4/n4;->o(IZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
