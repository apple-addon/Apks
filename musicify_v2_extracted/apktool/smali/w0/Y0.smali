.class public final synthetic Lw0/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Lx0/M;

.field public final synthetic e:Lui/f;

.field public final synthetic f:Lw0/H0;

.field public final synthetic g:Lw0/Z3;

.field public final synthetic h:Lw0/F0;

.field public final synthetic j:LT0/A;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Loi/p;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/Y0;->a:Ljava/lang/Long;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Y0;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Y0;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/Y0;->d:Lx0/M;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/Y0;->e:Lui/f;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/Y0;->f:Lw0/H0;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/Y0;->g:Lw0/Z3;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/Y0;->h:Lw0/F0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/Y0;->j:LT0/A;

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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v10

    .line 14
    iget-object v7, p0, Lw0/Y0;->h:Lw0/F0;

    .line 15
    .line 16
    iget-object v8, p0, Lw0/Y0;->j:LT0/A;

    .line 17
    .line 18
    iget-object v0, p0, Lw0/Y0;->a:Ljava/lang/Long;

    .line 19
    .line 20
    iget-object v1, p0, Lw0/Y0;->b:Ljava/lang/Long;

    .line 21
    .line 22
    iget-object v2, p0, Lw0/Y0;->c:Loi/p;

    .line 23
    .line 24
    iget-object v3, p0, Lw0/Y0;->d:Lx0/M;

    .line 25
    .line 26
    iget-object v4, p0, Lw0/Y0;->e:Lui/f;

    .line 27
    .line 28
    iget-object v5, p0, Lw0/Y0;->f:Lw0/H0;

    .line 29
    .line 30
    iget-object v6, p0, Lw0/Y0;->g:Lw0/Z3;

    .line 31
    .line 32
    invoke-static/range {v0 .. v10}, Lw0/Z0;->a(Ljava/lang/Long;Ljava/lang/Long;Loi/p;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;Lz0/n;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
