.class public final synthetic Lsc/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:LO0/i;


# direct methods
.method public synthetic constructor <init>(IIJLO0/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lsc/v;->a:I

    .line 5
    .line 6
    iput-wide p3, p0, Lsc/v;->b:J

    .line 7
    .line 8
    iput-object p5, p0, Lsc/v;->c:LO0/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    const/16 p1, 0x187

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-wide v2, p0, Lsc/v;->b:J

    .line 16
    .line 17
    iget-object v4, p0, Lsc/v;->c:LO0/i;

    .line 18
    .line 19
    iget v0, p0, Lsc/v;->a:I

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lsc/y;->f(IIJLO0/i;Lz0/n;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
