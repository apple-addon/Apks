.class public final synthetic LJ4/c1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Landroid/view/Surface;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Landroid/view/Surface;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/c1;->a:LJ4/e1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/c1;->b:Landroid/view/Surface;

    .line 7
    .line 8
    iput p3, p0, LJ4/c1;->c:I

    .line 9
    .line 10
    iput p4, p0, LJ4/c1;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/c1;->a:LJ4/e1;

    .line 2
    .line 3
    iget-object v2, v0, LJ4/e1;->c:LJ4/z1;

    .line 4
    .line 5
    iget v5, p0, LJ4/c1;->c:I

    .line 6
    .line 7
    iget v6, p0, LJ4/c1;->d:I

    .line 8
    .line 9
    iget-object v4, p0, LJ4/c1;->b:Landroid/view/Surface;

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    move v3, p2

    .line 13
    invoke-interface/range {v1 .. v6}, LJ4/r;->L(LJ4/q;ILandroid/view/Surface;II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
