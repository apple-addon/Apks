.class public final synthetic LUb/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:I

.field public final synthetic d:Lz1/X;

.field public final synthetic e:J

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Ljava/util/Map;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Lz1/c;ILz1/X;JIILjava/util/Map;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUb/e;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LUb/e;->b:Lz1/c;

    .line 7
    .line 8
    iput p3, p0, LUb/e;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LUb/e;->d:Lz1/X;

    .line 11
    .line 12
    iput-wide p5, p0, LUb/e;->e:J

    .line 13
    .line 14
    iput p7, p0, LUb/e;->f:I

    .line 15
    .line 16
    iput p8, p0, LUb/e;->g:I

    .line 17
    .line 18
    iput-object p9, p0, LUb/e;->h:Ljava/util/Map;

    .line 19
    .line 20
    iput p10, p0, LUb/e;->j:I

    .line 21
    .line 22
    iput p11, p0, LUb/e;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LUb/e;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget-object v8, p0, LUb/e;->h:Ljava/util/Map;

    .line 18
    .line 19
    iget v11, p0, LUb/e;->k:I

    .line 20
    .line 21
    iget-object v0, p0, LUb/e;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LUb/e;->b:Lz1/c;

    .line 24
    .line 25
    iget v2, p0, LUb/e;->c:I

    .line 26
    .line 27
    iget-object v3, p0, LUb/e;->d:Lz1/X;

    .line 28
    .line 29
    iget-wide v4, p0, LUb/e;->e:J

    .line 30
    .line 31
    iget v6, p0, LUb/e;->f:I

    .line 32
    .line 33
    iget v7, p0, LUb/e;->g:I

    .line 34
    .line 35
    invoke-static/range {v0 .. v11}, LUb/p;->e(LO0/i;Lz1/c;ILz1/X;JIILjava/util/Map;Lz0/n;II)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
