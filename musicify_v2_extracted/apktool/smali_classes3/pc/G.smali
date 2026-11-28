.class public final synthetic Lpc/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LX2/s;

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:LO1/f;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/G;->a:LX2/s;

    .line 5
    .line 6
    iput p2, p0, Lpc/G;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lpc/G;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lpc/G;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lpc/G;->e:LO1/f;

    .line 13
    .line 14
    iput-object p6, p0, Lpc/G;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput p7, p0, Lpc/G;->g:I

    .line 17
    .line 18
    iput p8, p0, Lpc/G;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lpc/G;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v5, p0, Lpc/G;->f:Ljava/lang/String;

    .line 18
    .line 19
    iget v8, p0, Lpc/G;->h:I

    .line 20
    .line 21
    iget-object v0, p0, Lpc/G;->a:LX2/s;

    .line 22
    .line 23
    iget v1, p0, Lpc/G;->b:F

    .line 24
    .line 25
    iget-object v2, p0, Lpc/G;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget v3, p0, Lpc/G;->d:I

    .line 28
    .line 29
    iget-object v4, p0, Lpc/G;->e:LO1/f;

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, Lpc/I;->b(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
