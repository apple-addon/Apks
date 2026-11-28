.class public final synthetic Lw0/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:Lz1/X;

.field public final synthetic c:J

.field public final synthetic d:LH0/h;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:LS/T0;


# direct methods
.method public synthetic constructor <init>(LH0/h;Lz1/X;JLH0/h;JJFLS/T0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/f0;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/f0;->b:Lz1/X;

    .line 7
    .line 8
    iput-wide p3, p0, Lw0/f0;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lw0/f0;->d:LH0/h;

    .line 11
    .line 12
    iput-wide p6, p0, Lw0/f0;->e:J

    .line 13
    .line 14
    iput-wide p8, p0, Lw0/f0;->f:J

    .line 15
    .line 16
    iput p10, p0, Lw0/f0;->g:F

    .line 17
    .line 18
    iput-object p11, p0, Lw0/f0;->h:LS/T0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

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
    move-result v12

    .line 14
    iget-object v0, p0, Lw0/f0;->a:LH0/h;

    .line 15
    .line 16
    iget v9, p0, Lw0/f0;->g:F

    .line 17
    .line 18
    iget-object v10, p0, Lw0/f0;->h:LS/T0;

    .line 19
    .line 20
    iget-object v1, p0, Lw0/f0;->b:Lz1/X;

    .line 21
    .line 22
    iget-wide v2, p0, Lw0/f0;->c:J

    .line 23
    .line 24
    iget-object v4, p0, Lw0/f0;->d:LH0/h;

    .line 25
    .line 26
    iget-wide v5, p0, Lw0/f0;->e:J

    .line 27
    .line 28
    iget-wide v7, p0, Lw0/f0;->f:J

    .line 29
    .line 30
    invoke-static/range {v0 .. v12}, Lw0/l0;->a(LH0/h;Lz1/X;JLH0/h;JJFLS/T0;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
