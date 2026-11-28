.class public final synthetic Lw0/r3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JFJIFII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/r3;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, Lw0/r3;->b:J

    .line 7
    .line 8
    iput p4, p0, Lw0/r3;->c:F

    .line 9
    .line 10
    iput-wide p5, p0, Lw0/r3;->d:J

    .line 11
    .line 12
    iput p7, p0, Lw0/r3;->e:I

    .line 13
    .line 14
    iput p8, p0, Lw0/r3;->f:F

    .line 15
    .line 16
    iput p9, p0, Lw0/r3;->g:I

    .line 17
    .line 18
    iput p10, p0, Lw0/r3;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/r3;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v9

    .line 17
    iget v7, p0, Lw0/r3;->f:F

    .line 18
    .line 19
    iget v10, p0, Lw0/r3;->h:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/r3;->a:LO0/i;

    .line 22
    .line 23
    iget-wide v1, p0, Lw0/r3;->b:J

    .line 24
    .line 25
    iget v3, p0, Lw0/r3;->c:F

    .line 26
    .line 27
    iget-wide v4, p0, Lw0/r3;->d:J

    .line 28
    .line 29
    iget v6, p0, Lw0/r3;->e:I

    .line 30
    .line 31
    invoke-static/range {v0 .. v10}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
