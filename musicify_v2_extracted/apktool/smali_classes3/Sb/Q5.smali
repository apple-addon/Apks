.class public final synthetic LSb/Q5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LSb/X5;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:Z

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LSb/X5;JJZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/Q5;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/Q5;->b:LSb/X5;

    .line 7
    .line 8
    iput-wide p3, p0, LSb/Q5;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, LSb/Q5;->d:J

    .line 11
    .line 12
    iput-boolean p7, p0, LSb/Q5;->e:Z

    .line 13
    .line 14
    iput p8, p0, LSb/Q5;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    iget p1, p0, LSb/Q5;->f:I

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
    iget-object v1, p0, LSb/Q5;->b:LSb/X5;

    .line 18
    .line 19
    iget-wide v4, p0, LSb/Q5;->d:J

    .line 20
    .line 21
    iget-boolean v6, p0, LSb/Q5;->e:Z

    .line 22
    .line 23
    iget-object v0, p0, LSb/Q5;->a:LO0/i;

    .line 24
    .line 25
    iget-wide v2, p0, LSb/Q5;->c:J

    .line 26
    .line 27
    invoke-static/range {v0 .. v8}, LSb/W5;->c(LO0/i;LSb/X5;JJZLz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
