.class public final synthetic Lla/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:LO0/i;

.field public final synthetic h:Z

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Loi/a;ILjava/lang/String;JJFLO0/i;ZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/s0;->a:Loi/a;

    .line 5
    .line 6
    iput p2, p0, Lla/s0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lla/s0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-wide p4, p0, Lla/s0;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lla/s0;->e:J

    .line 13
    .line 14
    iput p8, p0, Lla/s0;->f:F

    .line 15
    .line 16
    iput-object p9, p0, Lla/s0;->g:LO0/i;

    .line 17
    .line 18
    iput-boolean p10, p0, Lla/s0;->h:Z

    .line 19
    .line 20
    iput p11, p0, Lla/s0;->j:I

    .line 21
    .line 22
    iput p12, p0, Lla/s0;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lla/s0;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-boolean v9, p0, Lla/s0;->h:Z

    .line 18
    .line 19
    iget v12, p0, Lla/s0;->k:I

    .line 20
    .line 21
    iget-object v0, p0, Lla/s0;->a:Loi/a;

    .line 22
    .line 23
    iget v1, p0, Lla/s0;->b:I

    .line 24
    .line 25
    iget-object v2, p0, Lla/s0;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-wide v3, p0, Lla/s0;->d:J

    .line 28
    .line 29
    iget-wide v5, p0, Lla/s0;->e:J

    .line 30
    .line 31
    iget v7, p0, Lla/s0;->f:F

    .line 32
    .line 33
    iget-object v8, p0, Lla/s0;->g:LO0/i;

    .line 34
    .line 35
    invoke-static/range {v0 .. v12}, Lla/t0;->a(Loi/a;ILjava/lang/String;JJFLO0/i;ZLz0/n;II)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
