.class public final synthetic LBa/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LBa/C;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LS/R0;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LBa/C;LO0/i;LS/R0;Ljava/util/List;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/j;->a:LBa/C;

    .line 5
    .line 6
    iput-object p2, p0, LBa/j;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LBa/j;->c:LS/R0;

    .line 9
    .line 10
    iput-object p4, p0, LBa/j;->d:Ljava/util/List;

    .line 11
    .line 12
    iput p6, p0, LBa/j;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/16 p1, 0xc01

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v3, p0, LBa/j;->d:Ljava/util/List;

    .line 16
    .line 17
    iget v6, p0, LBa/j;->e:I

    .line 18
    .line 19
    iget-object v0, p0, LBa/j;->a:LBa/C;

    .line 20
    .line 21
    iget-object v1, p0, LBa/j;->b:LO0/i;

    .line 22
    .line 23
    iget-object v2, p0, LBa/j;->c:LS/R0;

    .line 24
    .line 25
    invoke-virtual/range {v0 .. v6}, LBa/C;->o(LO0/i;LS/R0;Ljava/util/List;Lz0/n;II)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
