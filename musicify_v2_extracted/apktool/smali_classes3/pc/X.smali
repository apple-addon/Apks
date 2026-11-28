.class public final synthetic Lpc/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:LX2/s;

.field public final synthetic c:LO1/f;

.field public final synthetic d:Loi/q;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LX2/s;LO1/f;Loi/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/X;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/X;->b:LX2/s;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/X;->c:LO1/f;

    .line 9
    .line 10
    iput-object p4, p0, Lpc/X;->d:Loi/q;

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
    const/16 p1, 0x6001

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v2, p0, Lpc/X;->c:LO1/f;

    .line 16
    .line 17
    iget-object v3, p0, Lpc/X;->d:Loi/q;

    .line 18
    .line 19
    iget-object v0, p0, Lpc/X;->a:Ljava/util/List;

    .line 20
    .line 21
    iget-object v1, p0, Lpc/X;->b:LX2/s;

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lpc/c0;->a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
