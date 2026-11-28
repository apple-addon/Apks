.class public final synthetic Lx0/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lz1/X;

.field public final synthetic c:Loi/p;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(JLz1/X;Loi/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lx0/r0;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lx0/r0;->b:Lz1/X;

    .line 7
    .line 8
    iput-object p4, p0, Lx0/r0;->c:Loi/p;

    .line 9
    .line 10
    iput p5, p0, Lx0/r0;->d:I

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
    iget p1, p0, Lx0/r0;->d:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v2, p0, Lx0/r0;->b:Lz1/X;

    .line 18
    .line 19
    iget-object v3, p0, Lx0/r0;->c:Loi/p;

    .line 20
    .line 21
    iget-wide v0, p0, Lx0/r0;->a:J

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lx0/G0;->b(JLz1/X;Loi/p;Lz0/n;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
