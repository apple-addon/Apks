.class public final synthetic Lw0/a5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:Lz1/X;

.field public final synthetic e:J

.field public final synthetic f:J


# direct methods
.method public synthetic constructor <init>(LH0/h;LH0/h;LH0/h;Lz1/X;JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/a5;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/a5;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/a5;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/a5;->d:Lz1/X;

    .line 11
    .line 12
    iput-wide p5, p0, Lw0/a5;->e:J

    .line 13
    .line 14
    iput-wide p7, p0, Lw0/a5;->f:J

    .line 15
    .line 16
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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v9

    .line 14
    iget-object v0, p0, Lw0/a5;->a:LH0/h;

    .line 15
    .line 16
    iget-wide v4, p0, Lw0/a5;->e:J

    .line 17
    .line 18
    iget-wide v6, p0, Lw0/a5;->f:J

    .line 19
    .line 20
    iget-object v1, p0, Lw0/a5;->b:LH0/h;

    .line 21
    .line 22
    iget-object v2, p0, Lw0/a5;->c:LH0/h;

    .line 23
    .line 24
    iget-object v3, p0, Lw0/a5;->d:Lz1/X;

    .line 25
    .line 26
    invoke-static/range {v0 .. v9}, Lw0/i5;->a(LH0/h;LH0/h;LH0/h;Lz1/X;JJLz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
