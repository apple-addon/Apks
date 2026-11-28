.class public final synthetic Lla/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lla/U0;

.field public final synthetic b:Lla/a;

.field public final synthetic c:Z

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lla/U0;Lla/a;ZLoi/a;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/a1;->a:Lla/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lla/a1;->b:Lla/a;

    .line 7
    .line 8
    iput-boolean p3, p0, Lla/a1;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lla/a1;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lla/a1;->e:Loi/a;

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
    const/16 p1, 0x181

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget-object v0, p0, Lla/a1;->a:Lla/U0;

    .line 16
    .line 17
    iget-object v3, p0, Lla/a1;->d:Loi/a;

    .line 18
    .line 19
    iget-object v4, p0, Lla/a1;->e:Loi/a;

    .line 20
    .line 21
    iget-object v1, p0, Lla/a1;->b:Lla/a;

    .line 22
    .line 23
    iget-boolean v2, p0, Lla/a1;->c:Z

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, Lla/n1;->d(Lla/U0;Lla/a;ZLoi/a;Loi/a;Lz0/n;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
