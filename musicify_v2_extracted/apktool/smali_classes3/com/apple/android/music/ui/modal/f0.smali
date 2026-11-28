.class public final synthetic Lcom/apple/android/music/ui/modal/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lxh/Q;

.field public final synthetic c:J

.field public final synthetic d:LH0/h;

.field public final synthetic e:J

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lxh/Q;JLH0/h;JLH0/h;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/f0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/f0;->b:Lxh/Q;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/ui/modal/f0;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/f0;->d:LH0/h;

    .line 11
    .line 12
    iput-wide p6, p0, Lcom/apple/android/music/ui/modal/f0;->e:J

    .line 13
    .line 14
    iput-object p8, p0, Lcom/apple/android/music/ui/modal/f0;->f:LH0/h;

    .line 15
    .line 16
    iput-object p9, p0, Lcom/apple/android/music/ui/modal/f0;->g:LH0/h;

    .line 17
    .line 18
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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const p1, 0x1b6c01

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v10

    .line 16
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/f0;->d:LH0/h;

    .line 17
    .line 18
    iget-object v7, p0, Lcom/apple/android/music/ui/modal/f0;->f:LH0/h;

    .line 19
    .line 20
    iget-object v8, p0, Lcom/apple/android/music/ui/modal/f0;->g:LH0/h;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/f0;->a:LO0/i;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/f0;->b:Lxh/Q;

    .line 25
    .line 26
    iget-wide v2, p0, Lcom/apple/android/music/ui/modal/f0;->c:J

    .line 27
    .line 28
    iget-wide v5, p0, Lcom/apple/android/music/ui/modal/f0;->e:J

    .line 29
    .line 30
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/ui/modal/p0;->a(LO0/i;Lxh/Q;JLH0/h;JLH0/h;LH0/h;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
