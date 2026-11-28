.class public final synthetic LSb/T5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LSb/B5$c;

.field public final synthetic d:LSb/X5;

.field public final synthetic e:LSb/X5;

.field public final synthetic f:LSb/X5;

.field public final synthetic g:J

.field public final synthetic h:Z

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LO0/i;LSb/B5$c;LSb/X5;LSb/X5;LSb/X5;JZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/T5;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/T5;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LSb/T5;->c:LSb/B5$c;

    .line 9
    .line 10
    iput-object p4, p0, LSb/T5;->d:LSb/X5;

    .line 11
    .line 12
    iput-object p5, p0, LSb/T5;->e:LSb/X5;

    .line 13
    .line 14
    iput-object p6, p0, LSb/T5;->f:LSb/X5;

    .line 15
    .line 16
    iput-wide p7, p0, LSb/T5;->g:J

    .line 17
    .line 18
    iput-boolean p9, p0, LSb/T5;->h:Z

    .line 19
    .line 20
    iput p10, p0, LSb/T5;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    iget p1, p0, LSb/T5;->j:I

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
    iget-object v4, p0, LSb/T5;->e:LSb/X5;

    .line 18
    .line 19
    iget-wide v6, p0, LSb/T5;->g:J

    .line 20
    .line 21
    iget-boolean v8, p0, LSb/T5;->h:Z

    .line 22
    .line 23
    iget-object v0, p0, LSb/T5;->a:LO0/i;

    .line 24
    .line 25
    iget-object v1, p0, LSb/T5;->b:LO0/i;

    .line 26
    .line 27
    iget-object v2, p0, LSb/T5;->c:LSb/B5$c;

    .line 28
    .line 29
    iget-object v3, p0, LSb/T5;->d:LSb/X5;

    .line 30
    .line 31
    iget-object v5, p0, LSb/T5;->f:LSb/X5;

    .line 32
    .line 33
    invoke-static/range {v0 .. v10}, LSb/W5;->f(LO0/i;LO0/i;LSb/B5$c;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
