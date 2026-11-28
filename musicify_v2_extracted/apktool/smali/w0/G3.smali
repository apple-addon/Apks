.class public final synthetic Lw0/G3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LS/t1;

.field public final synthetic g:LH0/h;


# direct methods
.method public synthetic constructor <init>(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lw0/G3;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lw0/G3;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/G3;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/G3;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/G3;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/G3;->f:LS/t1;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/G3;->g:LH0/h;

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
    iget-object v2, p0, Lw0/G3;->c:LH0/h;

    .line 15
    .line 16
    iget-object v5, p0, Lw0/G3;->f:LS/t1;

    .line 17
    .line 18
    iget-object v6, p0, Lw0/G3;->g:LH0/h;

    .line 19
    .line 20
    iget v0, p0, Lw0/G3;->a:I

    .line 21
    .line 22
    iget-object v1, p0, Lw0/G3;->b:LH0/h;

    .line 23
    .line 24
    iget-object v3, p0, Lw0/G3;->d:LH0/h;

    .line 25
    .line 26
    iget-object v4, p0, Lw0/G3;->e:LH0/h;

    .line 27
    .line 28
    invoke-static/range {v0 .. v8}, Lw0/P3;->b(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
