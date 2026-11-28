.class public final synthetic Lb0/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lp0/r;

.field public final synthetic b:LO0/i;

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lp0/r;LO0/i;JII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/c;->a:Lp0/r;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/c;->b:LO0/i;

    .line 7
    .line 8
    iput-wide p3, p0, Lb0/c;->c:J

    .line 9
    .line 10
    iput p5, p0, Lb0/c;->d:I

    .line 11
    .line 12
    iput p6, p0, Lb0/c;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    iget p1, p0, Lb0/c;->d:I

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
    iget-wide v2, p0, Lb0/c;->c:J

    .line 18
    .line 19
    iget v6, p0, Lb0/c;->e:I

    .line 20
    .line 21
    iget-object v0, p0, Lb0/c;->a:Lp0/r;

    .line 22
    .line 23
    iget-object v1, p0, Lb0/c;->b:LO0/i;

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lb0/g;->a(Lp0/r;LO0/i;JLz0/n;II)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
