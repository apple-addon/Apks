.class public final synthetic Lw0/q3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:I

.field public final synthetic g:F

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;JFJIFII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/q3;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/q3;->b:LO0/i;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/q3;->c:J

    .line 9
    .line 10
    iput p5, p0, Lw0/q3;->d:F

    .line 11
    .line 12
    iput-wide p6, p0, Lw0/q3;->e:J

    .line 13
    .line 14
    iput p8, p0, Lw0/q3;->f:I

    .line 15
    .line 16
    iput p9, p0, Lw0/q3;->g:F

    .line 17
    .line 18
    iput p10, p0, Lw0/q3;->h:I

    .line 19
    .line 20
    iput p11, p0, Lw0/q3;->j:I

    .line 21
    .line 22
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
    iget p1, p0, Lw0/q3;->h:I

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
    iget v8, p0, Lw0/q3;->g:F

    .line 18
    .line 19
    iget v11, p0, Lw0/q3;->j:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/q3;->a:Loi/a;

    .line 22
    .line 23
    iget-object v1, p0, Lw0/q3;->b:LO0/i;

    .line 24
    .line 25
    iget-wide v2, p0, Lw0/q3;->c:J

    .line 26
    .line 27
    iget v4, p0, Lw0/q3;->d:F

    .line 28
    .line 29
    iget-wide v5, p0, Lw0/q3;->e:J

    .line 30
    .line 31
    iget v7, p0, Lw0/q3;->f:I

    .line 32
    .line 33
    invoke-static/range {v0 .. v11}, Lw0/w3;->b(Loi/a;LO0/i;JFJIFLz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
