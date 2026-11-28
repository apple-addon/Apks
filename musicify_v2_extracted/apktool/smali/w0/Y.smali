.class public final synthetic Lw0/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Loi/l;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Z

.field public final synthetic e:Lw0/V;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(ZLoi/l;LO0/i;ZLw0/V;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/Y;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Y;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Y;->c:LO0/i;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/Y;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw0/Y;->e:Lw0/V;

    .line 13
    .line 14
    iput p7, p0, Lw0/Y;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    move-result v6

    .line 14
    iget-object v4, p0, Lw0/Y;->e:Lw0/V;

    .line 15
    .line 16
    iget v7, p0, Lw0/Y;->f:I

    .line 17
    .line 18
    iget-boolean v0, p0, Lw0/Y;->a:Z

    .line 19
    .line 20
    iget-object v1, p0, Lw0/Y;->b:Loi/l;

    .line 21
    .line 22
    iget-object v2, p0, Lw0/Y;->c:LO0/i;

    .line 23
    .line 24
    iget-boolean v3, p0, Lw0/Y;->d:Z

    .line 25
    .line 26
    invoke-static/range {v0 .. v7}, Lw0/c0;->a(ZLoi/l;LO0/i;ZLw0/V;Lz0/n;II)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
