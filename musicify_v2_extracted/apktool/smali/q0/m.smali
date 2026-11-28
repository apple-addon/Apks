.class public final synthetic Lq0/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LV0/f0;

.field public final synthetic d:Lq0/y;

.field public final synthetic e:LS/R0;

.field public final synthetic f:LH0/h;


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i;LR6/b;LV0/f0;Lq0/y;LS/R0;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/m;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/m;->b:LO0/i;

    .line 7
    .line 8
    iput-object p4, p0, Lq0/m;->c:LV0/f0;

    .line 9
    .line 10
    iput-object p5, p0, Lq0/m;->d:Lq0/y;

    .line 11
    .line 12
    iput-object p6, p0, Lq0/m;->e:LS/R0;

    .line 13
    .line 14
    iput-object p7, p0, Lq0/m;->f:LH0/h;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const p1, 0x30000001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v8

    .line 16
    iget-object v4, p0, Lq0/m;->d:Lq0/y;

    .line 17
    .line 18
    iget-object v6, p0, Lq0/m;->f:LH0/h;

    .line 19
    .line 20
    iget-object v0, p0, Lq0/m;->a:Loi/a;

    .line 21
    .line 22
    iget-object v1, p0, Lq0/m;->b:LO0/i;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    iget-object v3, p0, Lq0/m;->c:LV0/f0;

    .line 26
    .line 27
    iget-object v5, p0, Lq0/m;->e:LS/R0;

    .line 28
    .line 29
    invoke-static/range {v0 .. v8}, Lq0/n;->a(Loi/a;LO0/i;LR6/b;LV0/f0;Lq0/y;LS/R0;LH0/h;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
