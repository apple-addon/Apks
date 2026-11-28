.class public final synthetic Lw0/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lx0/P;

.field public final synthetic b:Loi/l;

.field public final synthetic c:J

.field public final synthetic d:Ljava/lang/Long;

.field public final synthetic e:Ljava/lang/Long;

.field public final synthetic f:Lw0/a4;

.field public final synthetic g:Lw0/H0;

.field public final synthetic h:Lw0/Z3;

.field public final synthetic j:Lw0/F0;

.field public final synthetic k:Ljava/util/Locale;


# direct methods
.method public synthetic constructor <init>(Lx0/P;Loi/l;JLjava/lang/Long;Ljava/lang/Long;Lw0/a4;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/Locale;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/K0;->a:Lx0/P;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/K0;->b:Loi/l;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/K0;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lw0/K0;->d:Ljava/lang/Long;

    .line 11
    .line 12
    iput-object p6, p0, Lw0/K0;->e:Ljava/lang/Long;

    .line 13
    .line 14
    iput-object p7, p0, Lw0/K0;->f:Lw0/a4;

    .line 15
    .line 16
    iput-object p8, p0, Lw0/K0;->g:Lw0/H0;

    .line 17
    .line 18
    iput-object p9, p0, Lw0/K0;->h:Lw0/Z3;

    .line 19
    .line 20
    iput-object p10, p0, Lw0/K0;->j:Lw0/F0;

    .line 21
    .line 22
    iput-object p11, p0, Lw0/K0;->k:Ljava/util/Locale;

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
    iget-object v9, p0, Lw0/K0;->j:Lw0/F0;

    .line 15
    .line 16
    iget-object v10, p0, Lw0/K0;->k:Ljava/util/Locale;

    .line 17
    .line 18
    iget-object v0, p0, Lw0/K0;->a:Lx0/P;

    .line 19
    .line 20
    iget-object v1, p0, Lw0/K0;->b:Loi/l;

    .line 21
    .line 22
    iget-wide v2, p0, Lw0/K0;->c:J

    .line 23
    .line 24
    iget-object v4, p0, Lw0/K0;->d:Ljava/lang/Long;

    .line 25
    .line 26
    iget-object v5, p0, Lw0/K0;->e:Ljava/lang/Long;

    .line 27
    .line 28
    iget-object v6, p0, Lw0/K0;->f:Lw0/a4;

    .line 29
    .line 30
    iget-object v7, p0, Lw0/K0;->g:Lw0/H0;

    .line 31
    .line 32
    iget-object v8, p0, Lw0/K0;->h:Lw0/Z3;

    .line 33
    .line 34
    invoke-static/range {v0 .. v12}, Lw0/U0;->f(Lx0/P;Loi/l;JLjava/lang/Long;Ljava/lang/Long;Lw0/a4;Lw0/H0;Lw0/Z3;Lw0/F0;Ljava/util/Locale;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
