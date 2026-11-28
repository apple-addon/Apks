.class public final synthetic Lw0/v3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:F

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JJIFII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/v3;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, Lw0/v3;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lw0/v3;->c:J

    .line 9
    .line 10
    iput p6, p0, Lw0/v3;->d:I

    .line 11
    .line 12
    iput p7, p0, Lw0/v3;->e:F

    .line 13
    .line 14
    iput p8, p0, Lw0/v3;->f:I

    .line 15
    .line 16
    iput p9, p0, Lw0/v3;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    iget p1, p0, Lw0/v3;->f:I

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
    iget v6, p0, Lw0/v3;->e:F

    .line 18
    .line 19
    iget v9, p0, Lw0/v3;->g:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/v3;->a:LO0/i;

    .line 22
    .line 23
    iget-wide v1, p0, Lw0/v3;->b:J

    .line 24
    .line 25
    iget-wide v3, p0, Lw0/v3;->c:J

    .line 26
    .line 27
    iget v5, p0, Lw0/v3;->d:I

    .line 28
    .line 29
    invoke-static/range {v0 .. v9}, Lw0/w3;->d(LO0/i;JJIFLz0/n;II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
