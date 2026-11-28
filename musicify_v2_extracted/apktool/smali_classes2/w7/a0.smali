.class public final synthetic Lw7/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ln7/a$a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ln7/a$a;Ljava/lang/String;ZLoi/l;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/a0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/a0;->b:Ln7/a$a;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/a0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw7/a0;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lw7/a0;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lw7/a0;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    move-result v7

    .line 14
    iget-object v1, p0, Lw7/a0;->b:Ln7/a$a;

    .line 15
    .line 16
    iget-object v4, p0, Lw7/a0;->e:Loi/l;

    .line 17
    .line 18
    iget-object v5, p0, Lw7/a0;->f:Loi/a;

    .line 19
    .line 20
    iget-object v0, p0, Lw7/a0;->a:LO0/i;

    .line 21
    .line 22
    iget-object v2, p0, Lw7/a0;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-boolean v3, p0, Lw7/a0;->d:Z

    .line 25
    .line 26
    invoke-static/range {v0 .. v7}, Lw7/c0;->a(LO0/i;Ln7/a$a;Ljava/lang/String;ZLoi/l;Loi/a;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
