.class public final synthetic Lq0/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:La0/a;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:Lq0/F;

.field public final synthetic g:LH0/h;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;La0/a;JJLq0/F;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/a0;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/a0;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/a0;->c:La0/a;

    .line 9
    .line 10
    iput-wide p4, p0, Lq0/a0;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lq0/a0;->e:J

    .line 13
    .line 14
    iput-object p8, p0, Lq0/a0;->f:Lq0/F;

    .line 15
    .line 16
    iput-object p9, p0, Lq0/a0;->g:LH0/h;

    .line 17
    .line 18
    iput p10, p0, Lq0/a0;->h:I

    .line 19
    .line 20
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
    iget p1, p0, Lq0/a0;->h:I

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
    iget-object v8, p0, Lq0/a0;->g:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, Lq0/a0;->a:Loi/a;

    .line 20
    .line 21
    iget-object v1, p0, Lq0/a0;->b:LO0/i;

    .line 22
    .line 23
    iget-object v2, p0, Lq0/a0;->c:La0/a;

    .line 24
    .line 25
    iget-wide v3, p0, Lq0/a0;->d:J

    .line 26
    .line 27
    iget-wide v5, p0, Lq0/a0;->e:J

    .line 28
    .line 29
    iget-object v7, p0, Lq0/a0;->f:Lq0/F;

    .line 30
    .line 31
    invoke-static/range {v0 .. v10}, Lq0/c0;->b(Loi/a;LO0/i;La0/a;JJLq0/F;LH0/h;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
