.class public final synthetic Lw0/e2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LI/b0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:LK/p1;

.field public final synthetic e:LV0/f0;

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic j:LH0/h;


# direct methods
.method public synthetic constructor <init>(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/e2;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/e2;->b:LI/b0;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/e2;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/e2;->d:LK/p1;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/e2;->e:LV0/f0;

    .line 13
    .line 14
    iput-wide p6, p0, Lw0/e2;->f:J

    .line 15
    .line 16
    iput p8, p0, Lw0/e2;->g:F

    .line 17
    .line 18
    iput p9, p0, Lw0/e2;->h:F

    .line 19
    .line 20
    iput-object p10, p0, Lw0/e2;->j:LH0/h;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    const/16 p1, 0x181

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v11

    .line 15
    iget-object v1, p0, Lw0/e2;->b:LI/b0;

    .line 16
    .line 17
    iget-object v9, p0, Lw0/e2;->j:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, Lw0/e2;->a:LO0/i;

    .line 20
    .line 21
    iget-object v2, p0, Lw0/e2;->c:Lz0/t0;

    .line 22
    .line 23
    iget-object v3, p0, Lw0/e2;->d:LK/p1;

    .line 24
    .line 25
    iget-object v4, p0, Lw0/e2;->e:LV0/f0;

    .line 26
    .line 27
    iget-wide v5, p0, Lw0/e2;->f:J

    .line 28
    .line 29
    iget v7, p0, Lw0/e2;->g:F

    .line 30
    .line 31
    iget v8, p0, Lw0/e2;->h:F

    .line 32
    .line 33
    invoke-static/range {v0 .. v11}, Lw0/j2;->a(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
