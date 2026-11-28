.class public final synthetic Lw0/Y4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/N4;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LV0/f0;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lw0/N4;LO0/i;LV0/f0;JJJJJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Y4;->a:Lw0/N4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Y4;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Y4;->c:LV0/f0;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/Y4;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lw0/Y4;->e:J

    .line 13
    .line 14
    iput-wide p8, p0, Lw0/Y4;->f:J

    .line 15
    .line 16
    iput-wide p10, p0, Lw0/Y4;->g:J

    .line 17
    .line 18
    iput-wide p12, p0, Lw0/Y4;->h:J

    .line 19
    .line 20
    iput p14, p0, Lw0/Y4;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v1, v0, Lw0/Y4;->j:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v14

    .line 22
    iget-wide v9, v0, Lw0/Y4;->g:J

    .line 23
    .line 24
    iget-wide v11, v0, Lw0/Y4;->h:J

    .line 25
    .line 26
    iget-object v1, v0, Lw0/Y4;->a:Lw0/N4;

    .line 27
    .line 28
    move-object v2, v1

    .line 29
    iget-object v1, v0, Lw0/Y4;->b:LO0/i;

    .line 30
    .line 31
    move-object v3, v2

    .line 32
    iget-object v2, v0, Lw0/Y4;->c:LV0/f0;

    .line 33
    .line 34
    move-object v5, v3

    .line 35
    iget-wide v3, v0, Lw0/Y4;->d:J

    .line 36
    .line 37
    move-object v7, v5

    .line 38
    iget-wide v5, v0, Lw0/Y4;->e:J

    .line 39
    .line 40
    move-object v8, v1

    .line 41
    iget-wide v0, v0, Lw0/Y4;->f:J

    .line 42
    .line 43
    move-wide v15, v0

    .line 44
    move-object v0, v7

    .line 45
    move-object v1, v8

    .line 46
    move-wide v7, v15

    .line 47
    invoke-static/range {v0 .. v14}, Lw0/i5;->c(Lw0/N4;LO0/i;LV0/f0;JJJJJLz0/n;I)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object v0
.end method
