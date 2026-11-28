.class public final synthetic Lcom/apple/android/music/ui/modal/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(IIJLO0/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/i0;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p3, p0, Lcom/apple/android/music/ui/modal/i0;->b:J

    .line 7
    .line 8
    iput p1, p0, Lcom/apple/android/music/ui/modal/i0;->c:I

    .line 9
    .line 10
    iput p2, p0, Lcom/apple/android/music/ui/modal/i0;->d:I

    .line 11
    .line 12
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
    iget p1, p0, Lcom/apple/android/music/ui/modal/i0;->c:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-wide v2, p0, Lcom/apple/android/music/ui/modal/i0;->b:J

    .line 18
    .line 19
    iget v1, p0, Lcom/apple/android/music/ui/modal/i0;->d:I

    .line 20
    .line 21
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/i0;->a:LO0/i;

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/p0;->b(IIJLO0/i;Lz0/n;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
