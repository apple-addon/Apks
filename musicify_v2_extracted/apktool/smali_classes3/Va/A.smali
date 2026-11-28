.class public final synthetic LVa/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LI/c;

.field public final synthetic b:LI/c;

.field public final synthetic c:LI/c;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Loi/a;

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic j:Loi/a;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(LI/c;LI/c;LI/c;Ljava/util/List;Loi/a;Loi/a;FFLoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVa/A;->a:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, LVa/A;->b:LI/c;

    .line 7
    .line 8
    iput-object p3, p0, LVa/A;->c:LI/c;

    .line 9
    .line 10
    iput-object p4, p0, LVa/A;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LVa/A;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, LVa/A;->f:Loi/a;

    .line 15
    .line 16
    iput p7, p0, LVa/A;->g:F

    .line 17
    .line 18
    iput p8, p0, LVa/A;->h:F

    .line 19
    .line 20
    iput-object p9, p0, LVa/A;->j:Loi/a;

    .line 21
    .line 22
    iput p10, p0, LVa/A;->k:I

    .line 23
    .line 24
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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LVa/A;->k:I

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
    iget-object v0, p0, LVa/A;->a:LI/c;

    .line 18
    .line 19
    iget-object v1, p0, LVa/A;->b:LI/c;

    .line 20
    .line 21
    iget-object v2, p0, LVa/A;->c:LI/c;

    .line 22
    .line 23
    iget-object v3, p0, LVa/A;->d:Ljava/util/List;

    .line 24
    .line 25
    iget-object v4, p0, LVa/A;->e:Loi/a;

    .line 26
    .line 27
    iget-object v5, p0, LVa/A;->f:Loi/a;

    .line 28
    .line 29
    iget v6, p0, LVa/A;->g:F

    .line 30
    .line 31
    iget v7, p0, LVa/A;->h:F

    .line 32
    .line 33
    iget-object v8, p0, LVa/A;->j:Loi/a;

    .line 34
    .line 35
    invoke-static/range {v0 .. v10}, LVa/B;->b(LI/c;LI/c;LI/c;Ljava/util/List;Loi/a;Loi/a;FFLoi/a;Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
