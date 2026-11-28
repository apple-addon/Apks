.class public final synthetic LSb/D5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:F

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:LSb/A5;

.field public final synthetic h:LH0/h;

.field public final synthetic j:LH0/h;

.field public final synthetic k:LH0/h;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LO0/i;FJJFFLSb/A5;LH0/h;LH0/h;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/D5;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, LSb/D5;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, LSb/D5;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, LSb/D5;->d:J

    .line 11
    .line 12
    iput p7, p0, LSb/D5;->e:F

    .line 13
    .line 14
    iput p8, p0, LSb/D5;->f:F

    .line 15
    .line 16
    iput-object p9, p0, LSb/D5;->g:LSb/A5;

    .line 17
    .line 18
    iput-object p10, p0, LSb/D5;->h:LH0/h;

    .line 19
    .line 20
    iput-object p11, p0, LSb/D5;->j:LH0/h;

    .line 21
    .line 22
    iput-object p12, p0, LSb/D5;->k:LH0/h;

    .line 23
    .line 24
    iput p13, p0, LSb/D5;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v12, p1

    .line 2
    check-cast v12, Lz0/n;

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
    iget v0, p0, LSb/D5;->l:I

    .line 12
    .line 13
    or-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v13

    .line 19
    iget-object v10, p0, LSb/D5;->j:LH0/h;

    .line 20
    .line 21
    iget-object v11, p0, LSb/D5;->k:LH0/h;

    .line 22
    .line 23
    iget-object v0, p0, LSb/D5;->a:LO0/i;

    .line 24
    .line 25
    iget v1, p0, LSb/D5;->b:F

    .line 26
    .line 27
    iget-wide v2, p0, LSb/D5;->c:J

    .line 28
    .line 29
    iget-wide v4, p0, LSb/D5;->d:J

    .line 30
    .line 31
    iget v6, p0, LSb/D5;->e:F

    .line 32
    .line 33
    iget v7, p0, LSb/D5;->f:F

    .line 34
    .line 35
    iget-object v8, p0, LSb/D5;->g:LSb/A5;

    .line 36
    .line 37
    iget-object v9, p0, LSb/D5;->h:LH0/h;

    .line 38
    .line 39
    invoke-static/range {v0 .. v13}, LSb/I5;->a(LO0/i;FJJFFLSb/A5;LH0/h;LH0/h;LH0/h;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
