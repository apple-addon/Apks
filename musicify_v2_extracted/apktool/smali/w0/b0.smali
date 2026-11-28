.class public final synthetic Lw0/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ly1/a;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Lw0/V;

.field public final synthetic e:LX0/j;

.field public final synthetic f:LX0/j;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(ZLy1/a;LO0/i;Lw0/V;LX0/j;LX0/j;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/b0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/b0;->b:Ly1/a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/b0;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/b0;->d:Lw0/V;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/b0;->e:LX0/j;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/b0;->f:LX0/j;

    .line 15
    .line 16
    iput p7, p0, Lw0/b0;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/b0;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v4, p0, Lw0/b0;->e:LX0/j;

    .line 18
    .line 19
    iget-object v5, p0, Lw0/b0;->f:LX0/j;

    .line 20
    .line 21
    iget-boolean v0, p0, Lw0/b0;->a:Z

    .line 22
    .line 23
    iget-object v1, p0, Lw0/b0;->b:Ly1/a;

    .line 24
    .line 25
    iget-object v2, p0, Lw0/b0;->c:LO0/i;

    .line 26
    .line 27
    iget-object v3, p0, Lw0/b0;->d:Lw0/V;

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, Lw0/c0;->b(ZLy1/a;LO0/i;Lw0/V;LX0/j;LX0/j;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
