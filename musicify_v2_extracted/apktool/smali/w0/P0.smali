.class public final synthetic Lw0/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Lb1/d;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Loi/a;Lb1/d;Ljava/lang/String;LO0/i;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/P0;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/P0;->b:Lb1/d;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/P0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/P0;->d:LO0/i;

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/P0;->e:Z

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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v6

    .line 14
    iget-object v1, p0, Lw0/P0;->b:Lb1/d;

    .line 15
    .line 16
    iget-object v3, p0, Lw0/P0;->d:LO0/i;

    .line 17
    .line 18
    iget-boolean v4, p0, Lw0/P0;->e:Z

    .line 19
    .line 20
    iget-object v0, p0, Lw0/P0;->a:Loi/a;

    .line 21
    .line 22
    iget-object v2, p0, Lw0/P0;->c:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static/range {v0 .. v6}, Lw0/U0;->e(Loi/a;Lb1/d;Ljava/lang/String;LO0/i;ZLz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
