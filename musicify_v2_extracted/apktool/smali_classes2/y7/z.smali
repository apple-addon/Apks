.class public final synthetic Ly7/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LD7/h;

.field public final synthetic c:LD7/u;

.field public final synthetic d:Ly7/F;

.field public final synthetic e:LSb/z5;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Loi/l;


# direct methods
.method public synthetic constructor <init>(LO0/i;LD7/h;LD7/u;Ly7/F;LSb/z5;ZZLoi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/z;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/z;->b:LD7/h;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/z;->c:LD7/u;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/z;->d:Ly7/F;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/z;->e:LSb/z5;

    .line 13
    .line 14
    iput-boolean p6, p0, Ly7/z;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Ly7/z;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Ly7/z;->h:Loi/l;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v9

    .line 14
    iget-boolean v6, p0, Ly7/z;->g:Z

    .line 15
    .line 16
    iget-object v7, p0, Ly7/z;->h:Loi/l;

    .line 17
    .line 18
    iget-object v0, p0, Ly7/z;->a:LO0/i;

    .line 19
    .line 20
    iget-object v1, p0, Ly7/z;->b:LD7/h;

    .line 21
    .line 22
    iget-object v2, p0, Ly7/z;->c:LD7/u;

    .line 23
    .line 24
    iget-object v3, p0, Ly7/z;->d:Ly7/F;

    .line 25
    .line 26
    iget-object v4, p0, Ly7/z;->e:LSb/z5;

    .line 27
    .line 28
    iget-boolean v5, p0, Ly7/z;->f:Z

    .line 29
    .line 30
    invoke-static/range {v0 .. v9}, Ly7/E;->d(LO0/i;LD7/h;LD7/u;Ly7/F;LSb/z5;ZZLoi/l;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
