.class public final synthetic Lw0/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:I

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lw0/F0;


# direct methods
.method public synthetic constructor <init>(LO0/i;ILoi/l;Lw0/F0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/O0;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, Lw0/O0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lw0/O0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/O0;->d:Lw0/F0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x7

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget-object v3, p0, Lw0/O0;->d:Lw0/F0;

    .line 15
    .line 16
    iget-object v0, p0, Lw0/O0;->a:LO0/i;

    .line 17
    .line 18
    iget v1, p0, Lw0/O0;->b:I

    .line 19
    .line 20
    iget-object v2, p0, Lw0/O0;->c:Loi/l;

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lw0/U0;->d(LO0/i;ILoi/l;Lw0/F0;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
