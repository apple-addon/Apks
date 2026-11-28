.class public final synthetic Lw0/c1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:J

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Lx0/M;

.field public final synthetic g:Lui/f;

.field public final synthetic h:Lw0/H0;

.field public final synthetic j:Lw0/Z3;

.field public final synthetic k:Lw0/F0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;JLoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/c1;->a:Ljava/lang/Long;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/c1;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/c1;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lw0/c1;->d:Loi/p;

    .line 11
    .line 12
    iput-object p6, p0, Lw0/c1;->e:Loi/l;

    .line 13
    .line 14
    iput-object p7, p0, Lw0/c1;->f:Lx0/M;

    .line 15
    .line 16
    iput-object p8, p0, Lw0/c1;->g:Lui/f;

    .line 17
    .line 18
    iput-object p9, p0, Lw0/c1;->h:Lw0/H0;

    .line 19
    .line 20
    iput-object p10, p0, Lw0/c1;->j:Lw0/Z3;

    .line 21
    .line 22
    iput-object p11, p0, Lw0/c1;->k:Lw0/F0;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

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
    move-result v12

    .line 14
    iget-object v10, p0, Lw0/c1;->k:Lw0/F0;

    .line 15
    .line 16
    iget-object v0, p0, Lw0/c1;->a:Ljava/lang/Long;

    .line 17
    .line 18
    iget-object v1, p0, Lw0/c1;->b:Ljava/lang/Long;

    .line 19
    .line 20
    iget-wide v2, p0, Lw0/c1;->c:J

    .line 21
    .line 22
    iget-object v4, p0, Lw0/c1;->d:Loi/p;

    .line 23
    .line 24
    iget-object v5, p0, Lw0/c1;->e:Loi/l;

    .line 25
    .line 26
    iget-object v6, p0, Lw0/c1;->f:Lx0/M;

    .line 27
    .line 28
    iget-object v7, p0, Lw0/c1;->g:Lui/f;

    .line 29
    .line 30
    iget-object v8, p0, Lw0/c1;->h:Lw0/H0;

    .line 31
    .line 32
    iget-object v9, p0, Lw0/c1;->j:Lw0/Z3;

    .line 33
    .line 34
    invoke-static/range {v0 .. v12}, Lw0/h1;->b(Ljava/lang/Long;Ljava/lang/Long;JLoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
