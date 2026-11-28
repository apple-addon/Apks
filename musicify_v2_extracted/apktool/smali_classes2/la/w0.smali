.class public final synthetic Lla/w0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lmh/w;

.field public final synthetic b:Loi/a;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:F

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Z

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lmh/w;Loi/a;ILjava/lang/String;FJJZZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/w0;->a:Lmh/w;

    .line 5
    .line 6
    iput-object p2, p0, Lla/w0;->b:Loi/a;

    .line 7
    .line 8
    iput p3, p0, Lla/w0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lla/w0;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lla/w0;->e:F

    .line 13
    .line 14
    iput-wide p6, p0, Lla/w0;->f:J

    .line 15
    .line 16
    iput-wide p8, p0, Lla/w0;->g:J

    .line 17
    .line 18
    iput-boolean p10, p0, Lla/w0;->h:Z

    .line 19
    .line 20
    iput-boolean p11, p0, Lla/w0;->j:Z

    .line 21
    .line 22
    iput p12, p0, Lla/w0;->k:I

    .line 23
    .line 24
    iput p13, p0, Lla/w0;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lla/w0;->k:I

    .line 12
    .line 13
    or-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v12

    .line 19
    iget-object v0, p0, Lla/w0;->a:Lmh/w;

    .line 20
    .line 21
    iget-boolean v10, p0, Lla/w0;->j:Z

    .line 22
    .line 23
    iget v13, p0, Lla/w0;->l:I

    .line 24
    .line 25
    iget-object v1, p0, Lla/w0;->b:Loi/a;

    .line 26
    .line 27
    iget v2, p0, Lla/w0;->c:I

    .line 28
    .line 29
    iget-object v3, p0, Lla/w0;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget v4, p0, Lla/w0;->e:F

    .line 32
    .line 33
    iget-wide v5, p0, Lla/w0;->f:J

    .line 34
    .line 35
    iget-wide v7, p0, Lla/w0;->g:J

    .line 36
    .line 37
    iget-boolean v9, p0, Lla/w0;->h:Z

    .line 38
    .line 39
    invoke-static/range {v0 .. v13}, Lla/C0;->a(Lmh/w;Loi/a;ILjava/lang/String;FJJZZLz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
