.class public final synthetic Lw0/v4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/y4;

.field public final synthetic b:LQ/k;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Lw0/r4;

.field public final synthetic e:Z

.field public final synthetic f:J

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lw0/y4;LQ/k;LO0/i;Lw0/r4;ZJII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/v4;->a:Lw0/y4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/v4;->b:LQ/k;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/v4;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/v4;->d:Lw0/r4;

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/v4;->e:Z

    .line 13
    .line 14
    iput-wide p6, p0, Lw0/v4;->f:J

    .line 15
    .line 16
    iput p8, p0, Lw0/v4;->g:I

    .line 17
    .line 18
    iput p9, p0, Lw0/v4;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/v4;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-wide v5, p0, Lw0/v4;->f:J

    .line 18
    .line 19
    iget v9, p0, Lw0/v4;->h:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/v4;->a:Lw0/y4;

    .line 22
    .line 23
    iget-object v1, p0, Lw0/v4;->b:LQ/k;

    .line 24
    .line 25
    iget-object v2, p0, Lw0/v4;->c:LO0/i;

    .line 26
    .line 27
    iget-object v3, p0, Lw0/v4;->d:Lw0/r4;

    .line 28
    .line 29
    iget-boolean v4, p0, Lw0/v4;->e:Z

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v9}, Lw0/y4;->a(LQ/k;LO0/i;Lw0/r4;ZJLz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
