.class public final synthetic Lw0/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/A;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:La0/a;

.field public final synthetic f:J


# direct methods
.method public synthetic constructor <init>(Lw0/A;LO0/i$a;FFLa0/a;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/y;->a:Lw0/A;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/y;->b:LO0/i$a;

    .line 7
    .line 8
    iput p3, p0, Lw0/y;->c:F

    .line 9
    .line 10
    iput p4, p0, Lw0/y;->d:F

    .line 11
    .line 12
    iput-object p5, p0, Lw0/y;->e:La0/a;

    .line 13
    .line 14
    iput-wide p6, p0, Lw0/y;->f:J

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
    const p1, 0x30001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v8

    .line 16
    iget-object v4, p0, Lw0/y;->e:La0/a;

    .line 17
    .line 18
    iget-wide v5, p0, Lw0/y;->f:J

    .line 19
    .line 20
    iget-object v0, p0, Lw0/y;->a:Lw0/A;

    .line 21
    .line 22
    iget-object v1, p0, Lw0/y;->b:LO0/i$a;

    .line 23
    .line 24
    iget v2, p0, Lw0/y;->c:F

    .line 25
    .line 26
    iget v3, p0, Lw0/y;->d:F

    .line 27
    .line 28
    invoke-virtual/range {v0 .. v8}, Lw0/A;->a(LO0/i$a;FFLa0/a;JLz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
