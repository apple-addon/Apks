.class public final synthetic LWb/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i$a;

.field public final synthetic b:I

.field public final synthetic c:LWb/s;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:Z

.field public final synthetic g:LWb/b;

.field public final synthetic h:LH0/h;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LO0/i$a;ILWb/s;Ljava/util/List;Ljava/util/List;ZLWb/b;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/g;->a:LO0/i$a;

    .line 5
    .line 6
    iput p2, p0, LWb/g;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LWb/g;->c:LWb/s;

    .line 9
    .line 10
    iput-object p4, p0, LWb/g;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LWb/g;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-boolean p6, p0, LWb/g;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, LWb/g;->g:LWb/b;

    .line 17
    .line 18
    iput-object p8, p0, LWb/g;->h:LH0/h;

    .line 19
    .line 20
    iput p9, p0, LWb/g;->j:I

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
    iget p1, p0, LWb/g;->j:I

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
    iget-object v7, p0, LWb/g;->h:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, LWb/g;->a:LO0/i$a;

    .line 20
    .line 21
    iget v1, p0, LWb/g;->b:I

    .line 22
    .line 23
    iget-object v2, p0, LWb/g;->c:LWb/s;

    .line 24
    .line 25
    iget-object v3, p0, LWb/g;->d:Ljava/util/List;

    .line 26
    .line 27
    iget-object v4, p0, LWb/g;->e:Ljava/util/List;

    .line 28
    .line 29
    iget-boolean v5, p0, LWb/g;->f:Z

    .line 30
    .line 31
    iget-object v6, p0, LWb/g;->g:LWb/b;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, LWb/r;->b(LO0/i$a;ILWb/s;Ljava/util/List;Ljava/util/List;ZLWb/b;LH0/h;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
