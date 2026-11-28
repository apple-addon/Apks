.class public final synthetic Ls7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ls7/a;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Loi/a;

.field public final synthetic e:LH0/h;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ls7/a;Ljava/util/List;Loi/a;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/c;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Ls7/c;->b:Ls7/a;

    .line 7
    .line 8
    iput-object p3, p0, Ls7/c;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Ls7/c;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Ls7/c;->e:LH0/h;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const p1, 0x180007

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    iget-object v4, p0, Ls7/c;->e:LH0/h;

    .line 17
    .line 18
    iget-object v0, p0, Ls7/c;->a:LO0/i;

    .line 19
    .line 20
    iget-object v1, p0, Ls7/c;->b:Ls7/a;

    .line 21
    .line 22
    iget-object v2, p0, Ls7/c;->c:Ljava/util/List;

    .line 23
    .line 24
    iget-object v3, p0, Ls7/c;->d:Loi/a;

    .line 25
    .line 26
    invoke-static/range {v0 .. v6}, Ls7/e;->a(LO0/i;Ls7/a;Ljava/util/List;Loi/a;LH0/h;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
