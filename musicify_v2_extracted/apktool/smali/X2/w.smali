.class public final synthetic LX2/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LX2/E;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LX2/s;

.field public final synthetic d:I

.field public final synthetic e:LX2/f;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX2/w;->a:LX2/E;

    .line 5
    .line 6
    iput-object p2, p0, LX2/w;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LX2/w;->c:LX2/s;

    .line 9
    .line 10
    iput p4, p0, LX2/w;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LX2/w;->e:LX2/f;

    .line 13
    .line 14
    iput p6, p0, LX2/w;->f:I

    .line 15
    .line 16
    iput p7, p0, LX2/w;->g:I

    .line 17
    .line 18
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
    iget p1, p0, LX2/w;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v0, p0, LX2/w;->a:LX2/E;

    .line 18
    .line 19
    iget-object v4, p0, LX2/w;->e:LX2/f;

    .line 20
    .line 21
    iget v7, p0, LX2/w;->g:I

    .line 22
    .line 23
    iget-object v1, p0, LX2/w;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, LX2/w;->c:LX2/s;

    .line 26
    .line 27
    iget v3, p0, LX2/w;->d:I

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, LX2/D;->a(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
