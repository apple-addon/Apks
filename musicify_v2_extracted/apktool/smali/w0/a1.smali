.class public final synthetic Lw0/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/p1;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Lw0/H0;

.field public final synthetic d:Lw0/F0;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LH0/h;

.field public final synthetic g:Z

.field public final synthetic h:LT0/A;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lw0/p1;LO0/i;Lw0/H0;Lw0/F0;LH0/h;LH0/h;ZLT0/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/a1;->a:Lw0/p1;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/a1;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/a1;->c:Lw0/H0;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/a1;->d:Lw0/F0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/a1;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/a1;->f:LH0/h;

    .line 15
    .line 16
    iput-boolean p7, p0, Lw0/a1;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Lw0/a1;->h:LT0/A;

    .line 19
    .line 20
    iput p9, p0, Lw0/a1;->j:I

    .line 21
    .line 22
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
    iget p1, p0, Lw0/a1;->j:I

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
    iget-object v0, p0, Lw0/a1;->a:Lw0/p1;

    .line 18
    .line 19
    iget-object v3, p0, Lw0/a1;->d:Lw0/F0;

    .line 20
    .line 21
    iget-boolean v6, p0, Lw0/a1;->g:Z

    .line 22
    .line 23
    iget-object v7, p0, Lw0/a1;->h:LT0/A;

    .line 24
    .line 25
    iget-object v1, p0, Lw0/a1;->b:LO0/i;

    .line 26
    .line 27
    iget-object v2, p0, Lw0/a1;->c:Lw0/H0;

    .line 28
    .line 29
    iget-object v4, p0, Lw0/a1;->e:LH0/h;

    .line 30
    .line 31
    iget-object v5, p0, Lw0/a1;->f:LH0/h;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, Lw0/h1;->a(Lw0/p1;LO0/i;Lw0/H0;Lw0/F0;LH0/h;LH0/h;ZLT0/A;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
