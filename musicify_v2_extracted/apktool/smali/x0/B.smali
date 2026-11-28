.class public final synthetic Lx0/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/d6;

.field public final synthetic b:Lw0/i6;

.field public final synthetic c:LNj/G;

.field public final synthetic d:Z

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:LH0/h;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lw0/d6;Lw0/i6;LNj/G;ZLz0/t0;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/B;->a:Lw0/d6;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/B;->b:Lw0/i6;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/B;->c:LNj/G;

    .line 9
    .line 10
    iput-boolean p4, p0, Lx0/B;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lx0/B;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lx0/B;->f:LH0/h;

    .line 15
    .line 16
    iput p7, p0, Lx0/B;->g:I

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
    iget p1, p0, Lx0/B;->g:I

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
    iget-object v5, p0, Lx0/B;->f:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, Lx0/B;->a:Lw0/d6;

    .line 20
    .line 21
    iget-object v1, p0, Lx0/B;->b:Lw0/i6;

    .line 22
    .line 23
    iget-object v2, p0, Lx0/B;->c:LNj/G;

    .line 24
    .line 25
    iget-boolean v3, p0, Lx0/B;->d:Z

    .line 26
    .line 27
    iget-object v4, p0, Lx0/B;->e:Lz0/t0;

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, Lx0/K;->b(Lw0/d6;Lw0/i6;LNj/G;ZLz0/t0;LH0/h;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
