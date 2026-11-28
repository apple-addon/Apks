.class public final synthetic Ly7/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LD7/t;

.field public final synthetic c:LD7/n;

.field public final synthetic d:LD7/u;

.field public final synthetic e:LSb/z5;

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(LO0/i;LD7/t;LD7/n;LD7/u;LSb/z5;ZZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/x;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/x;->b:LD7/t;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/x;->c:LD7/n;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/x;->d:LD7/u;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/x;->e:LSb/z5;

    .line 13
    .line 14
    iput-boolean p6, p0, Ly7/x;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Ly7/x;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    iget-object v1, p0, Ly7/x;->b:LD7/t;

    .line 15
    .line 16
    iget-object v2, p0, Ly7/x;->c:LD7/n;

    .line 17
    .line 18
    iget-boolean v5, p0, Ly7/x;->f:Z

    .line 19
    .line 20
    iget-boolean v6, p0, Ly7/x;->g:Z

    .line 21
    .line 22
    iget-object v0, p0, Ly7/x;->a:LO0/i;

    .line 23
    .line 24
    iget-object v3, p0, Ly7/x;->d:LD7/u;

    .line 25
    .line 26
    iget-object v4, p0, Ly7/x;->e:LSb/z5;

    .line 27
    .line 28
    invoke-static/range {v0 .. v8}, Ly7/E;->c(LO0/i;LD7/t;LD7/n;LD7/u;LSb/z5;ZZLz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
