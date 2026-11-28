.class public final synthetic LSb/R5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LSb/B5;

.field public final synthetic d:LSb/X5;

.field public final synthetic e:LSb/X5;

.field public final synthetic f:LSb/X5;

.field public final synthetic g:J

.field public final synthetic h:Z

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LO0/i;LSb/B5;LSb/X5;LSb/X5;LSb/X5;JZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/R5;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/R5;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LSb/R5;->c:LSb/B5;

    .line 9
    .line 10
    iput-object p4, p0, LSb/R5;->d:LSb/X5;

    .line 11
    .line 12
    iput-object p5, p0, LSb/R5;->e:LSb/X5;

    .line 13
    .line 14
    iput-object p6, p0, LSb/R5;->f:LSb/X5;

    .line 15
    .line 16
    iput-wide p7, p0, LSb/R5;->g:J

    .line 17
    .line 18
    iput-boolean p9, p0, LSb/R5;->h:Z

    .line 19
    .line 20
    iput p11, p0, LSb/R5;->j:I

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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v10

    .line 14
    iget-object v3, p0, LSb/R5;->d:LSb/X5;

    .line 15
    .line 16
    iget-boolean v8, p0, LSb/R5;->h:Z

    .line 17
    .line 18
    iget v11, p0, LSb/R5;->j:I

    .line 19
    .line 20
    iget-object v0, p0, LSb/R5;->a:LO0/i;

    .line 21
    .line 22
    iget-object v1, p0, LSb/R5;->b:LO0/i;

    .line 23
    .line 24
    iget-object v2, p0, LSb/R5;->c:LSb/B5;

    .line 25
    .line 26
    iget-object v4, p0, LSb/R5;->e:LSb/X5;

    .line 27
    .line 28
    iget-object v5, p0, LSb/R5;->f:LSb/X5;

    .line 29
    .line 30
    iget-wide v6, p0, LSb/R5;->g:J

    .line 31
    .line 32
    invoke-static/range {v0 .. v11}, LSb/W5;->e(LO0/i;LO0/i;LSb/B5;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;II)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
