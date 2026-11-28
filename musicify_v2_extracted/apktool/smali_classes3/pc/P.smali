.class public final synthetic Lpc/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:F

.field public final synthetic c:LX2/s$a;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Integer;

.field public final synthetic f:F

.field public final synthetic g:LH0/h;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;FLX2/s$a;ILjava/lang/Integer;FLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/P;->a:Ljava/util/List;

    .line 5
    .line 6
    iput p2, p0, Lpc/P;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lpc/P;->c:LX2/s$a;

    .line 9
    .line 10
    iput p4, p0, Lpc/P;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lpc/P;->e:Ljava/lang/Integer;

    .line 13
    .line 14
    iput p6, p0, Lpc/P;->f:F

    .line 15
    .line 16
    iput-object p7, p0, Lpc/P;->g:LH0/h;

    .line 17
    .line 18
    iput p8, p0, Lpc/P;->h:I

    .line 19
    .line 20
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
    iget p1, p0, Lpc/P;->h:I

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
    iget-object v6, p0, Lpc/P;->g:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, Lpc/P;->a:Ljava/util/List;

    .line 20
    .line 21
    iget v1, p0, Lpc/P;->b:F

    .line 22
    .line 23
    iget-object v2, p0, Lpc/P;->c:LX2/s$a;

    .line 24
    .line 25
    iget v3, p0, Lpc/P;->d:I

    .line 26
    .line 27
    iget-object v4, p0, Lpc/P;->e:Ljava/lang/Integer;

    .line 28
    .line 29
    iget v5, p0, Lpc/P;->f:F

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, Lpc/W;->a(Ljava/util/List;FLX2/s$a;ILjava/lang/Integer;FLH0/h;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
