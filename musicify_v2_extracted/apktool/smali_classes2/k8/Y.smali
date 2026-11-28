.class public final synthetic Lk8/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LS/A;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lw0/p1;

.field public final synthetic d:LU/L;


# direct methods
.method public synthetic constructor <init>(LS/A;Lz0/t0;Lw0/p1;LU/L;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/Y;->a:LS/A;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/Y;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/Y;->c:Lw0/p1;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/Y;->d:LU/L;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    const/16 p1, 0x31

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v1, p0, Lk8/Y;->b:Lz0/t0;

    .line 16
    .line 17
    iget-object v2, p0, Lk8/Y;->c:Lw0/p1;

    .line 18
    .line 19
    iget-object v3, p0, Lk8/Y;->d:LU/L;

    .line 20
    .line 21
    iget-object v0, p0, Lk8/Y;->a:LS/A;

    .line 22
    .line 23
    invoke-static/range {v0 .. v5}, Lk8/d0;->a(LS/A;Lz0/t0;Lw0/p1;LU/L;Lz0/n;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
