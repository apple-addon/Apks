.class public final synthetic LSb/k1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:J

.field public final synthetic c:Loi/a;

.field public final synthetic d:LO0/i$a;

.field public final synthetic e:Z

.field public final synthetic f:LS/T0;

.field public final synthetic g:LH0/h;


# direct methods
.method public synthetic constructor <init>(ZJLoi/a;LO0/i$a;ZLS/T0;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LSb/k1;->a:Z

    .line 5
    .line 6
    iput-wide p2, p0, LSb/k1;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LSb/k1;->c:Loi/a;

    .line 9
    .line 10
    iput-object p5, p0, LSb/k1;->d:LO0/i$a;

    .line 11
    .line 12
    iput-boolean p6, p0, LSb/k1;->e:Z

    .line 13
    .line 14
    iput-object p7, p0, LSb/k1;->f:LS/T0;

    .line 15
    .line 16
    iput-object p8, p0, LSb/k1;->g:LH0/h;

    .line 17
    .line 18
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
    const p1, 0x6000001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    iget-object v7, p0, LSb/k1;->g:LH0/h;

    .line 17
    .line 18
    iget-boolean v0, p0, LSb/k1;->a:Z

    .line 19
    .line 20
    iget-wide v1, p0, LSb/k1;->b:J

    .line 21
    .line 22
    iget-object v3, p0, LSb/k1;->c:Loi/a;

    .line 23
    .line 24
    iget-object v4, p0, LSb/k1;->d:LO0/i$a;

    .line 25
    .line 26
    iget-boolean v5, p0, LSb/k1;->e:Z

    .line 27
    .line 28
    iget-object v6, p0, LSb/k1;->f:LS/T0;

    .line 29
    .line 30
    invoke-static/range {v0 .. v9}, LSb/l1;->a(ZJLoi/a;LO0/i$a;ZLS/T0;LH0/h;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
