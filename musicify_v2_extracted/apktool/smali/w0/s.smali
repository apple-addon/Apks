.class public final synthetic Lw0/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LH0/h;

.field public final synthetic d:Loi/q;

.field public final synthetic e:F

.field public final synthetic f:LS/z0;

.field public final synthetic g:Lw0/j6;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LH0/h;LO0/i;LH0/h;Loi/q;FLS/z0;Lw0/j6;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/s;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/s;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/s;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/s;->d:Loi/q;

    .line 11
    .line 12
    iput p5, p0, Lw0/s;->e:F

    .line 13
    .line 14
    iput-object p6, p0, Lw0/s;->f:LS/z0;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/s;->g:Lw0/j6;

    .line 17
    .line 18
    iput p8, p0, Lw0/s;->h:I

    .line 19
    .line 20
    iput p9, p0, Lw0/s;->j:I

    .line 21
    .line 22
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
    iget p1, p0, Lw0/s;->h:I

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
    iget-object v0, p0, Lw0/s;->a:LH0/h;

    .line 18
    .line 19
    iget-object v2, p0, Lw0/s;->c:LH0/h;

    .line 20
    .line 21
    iget-object v6, p0, Lw0/s;->g:Lw0/j6;

    .line 22
    .line 23
    iget v9, p0, Lw0/s;->j:I

    .line 24
    .line 25
    iget-object v1, p0, Lw0/s;->b:LO0/i;

    .line 26
    .line 27
    iget-object v3, p0, Lw0/s;->d:Loi/q;

    .line 28
    .line 29
    iget v4, p0, Lw0/s;->e:F

    .line 30
    .line 31
    iget-object v5, p0, Lw0/s;->f:LS/z0;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, Lw0/v;->b(LH0/h;LO0/i;LH0/h;Loi/q;FLS/z0;Lw0/j6;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
