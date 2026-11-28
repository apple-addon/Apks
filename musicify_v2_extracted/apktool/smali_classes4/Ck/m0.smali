.class public final synthetic LCk/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LU/d;

.field public final synthetic b:LCk/r0;

.field public final synthetic c:Ljava/lang/Integer;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Z

.field public final synthetic f:LO0/i;

.field public final synthetic g:LH0/h;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LU/d;LCk/r0;Ljava/lang/Integer;LO0/i;ZLO0/i;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/m0;->a:LU/d;

    .line 5
    .line 6
    iput-object p2, p0, LCk/m0;->b:LCk/r0;

    .line 7
    .line 8
    iput-object p3, p0, LCk/m0;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    iput-object p4, p0, LCk/m0;->d:LO0/i;

    .line 11
    .line 12
    iput-boolean p5, p0, LCk/m0;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, LCk/m0;->f:LO0/i;

    .line 15
    .line 16
    iput-object p7, p0, LCk/m0;->g:LH0/h;

    .line 17
    .line 18
    iput p8, p0, LCk/m0;->h:I

    .line 19
    .line 20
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
    iget p1, p0, LCk/m0;->h:I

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
    iget-object v2, p0, LCk/m0;->c:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v6, p0, LCk/m0;->g:LH0/h;

    .line 20
    .line 21
    iget-object v0, p0, LCk/m0;->a:LU/d;

    .line 22
    .line 23
    iget-object v1, p0, LCk/m0;->b:LCk/r0;

    .line 24
    .line 25
    iget-object v3, p0, LCk/m0;->d:LO0/i;

    .line 26
    .line 27
    iget-boolean v4, p0, LCk/m0;->e:Z

    .line 28
    .line 29
    iget-object v5, p0, LCk/m0;->f:LO0/i;

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, LCk/n0;->a(LU/d;LCk/r0;Ljava/lang/Integer;LO0/i;ZLO0/i;LH0/h;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
