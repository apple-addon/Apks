.class public final synthetic Lla/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lla/v0;

.field public final synthetic b:J

.field public final synthetic c:Lz0/D1;

.field public final synthetic d:LI/c;

.field public final synthetic e:F

.field public final synthetic f:Z

.field public final synthetic g:LH0/h;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lla/v0;JLz0/D1;LI/c;FZLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/X0;->a:Lla/v0;

    .line 5
    .line 6
    iput-wide p2, p0, Lla/X0;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lla/X0;->c:Lz0/D1;

    .line 9
    .line 10
    iput-object p5, p0, Lla/X0;->d:LI/c;

    .line 11
    .line 12
    iput p6, p0, Lla/X0;->e:F

    .line 13
    .line 14
    iput-boolean p7, p0, Lla/X0;->f:Z

    .line 15
    .line 16
    iput-object p8, p0, Lla/X0;->g:LH0/h;

    .line 17
    .line 18
    iput p9, p0, Lla/X0;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lla/X0;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v9

    .line 17
    iget-object v0, p0, Lla/X0;->a:Lla/v0;

    .line 18
    .line 19
    iget-object v3, p0, Lla/X0;->c:Lz0/D1;

    .line 20
    .line 21
    iget-object v4, p0, Lla/X0;->d:LI/c;

    .line 22
    .line 23
    iget-object v7, p0, Lla/X0;->g:LH0/h;

    .line 24
    .line 25
    iget-wide v1, p0, Lla/X0;->b:J

    .line 26
    .line 27
    iget v5, p0, Lla/X0;->e:F

    .line 28
    .line 29
    iget-boolean v6, p0, Lla/X0;->f:Z

    .line 30
    .line 31
    invoke-static/range {v0 .. v9}, Lla/n1;->a(Lla/v0;JLz0/D1;LI/c;FZLH0/h;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
