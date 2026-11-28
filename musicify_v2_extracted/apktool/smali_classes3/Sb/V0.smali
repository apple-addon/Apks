.class public final synthetic LSb/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:I

.field public final synthetic g:Lz1/X;

.field public final synthetic h:Loi/a;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Lz1/c;JJJILz1/X;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/V0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/V0;->b:Lz1/c;

    .line 7
    .line 8
    iput-wide p3, p0, LSb/V0;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, LSb/V0;->d:J

    .line 11
    .line 12
    iput-wide p7, p0, LSb/V0;->e:J

    .line 13
    .line 14
    iput p9, p0, LSb/V0;->f:I

    .line 15
    .line 16
    iput-object p10, p0, LSb/V0;->g:Lz1/X;

    .line 17
    .line 18
    iput-object p11, p0, LSb/V0;->h:Loi/a;

    .line 19
    .line 20
    iput p12, p0, LSb/V0;->j:I

    .line 21
    .line 22
    iput p13, p0, LSb/V0;->k:I

    .line 23
    .line 24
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
    iget v0, p0, LSb/V0;->j:I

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
    iget-object v9, p0, LSb/V0;->g:Lz1/X;

    .line 20
    .line 21
    iget-object v10, p0, LSb/V0;->h:Loi/a;

    .line 22
    .line 23
    iget v13, p0, LSb/V0;->k:I

    .line 24
    .line 25
    iget-object v0, p0, LSb/V0;->a:LO0/i;

    .line 26
    .line 27
    iget-object v1, p0, LSb/V0;->b:Lz1/c;

    .line 28
    .line 29
    iget-wide v2, p0, LSb/V0;->c:J

    .line 30
    .line 31
    iget-wide v4, p0, LSb/V0;->d:J

    .line 32
    .line 33
    iget-wide v6, p0, LSb/V0;->e:J

    .line 34
    .line 35
    iget v8, p0, LSb/V0;->f:I

    .line 36
    .line 37
    invoke-static/range {v0 .. v13}, LSb/W0;->a(LO0/i;Lz1/c;JJJILz1/X;Loi/a;Lz0/n;II)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
