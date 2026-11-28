.class public final synthetic LTb/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:LX0/j;

.field public final synthetic e:F

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LO0/i;JJLX0/j;FII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTb/b;->a:LO0/i;

    .line 5
    .line 6
    iput-wide p2, p0, LTb/b;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, LTb/b;->c:J

    .line 9
    .line 10
    iput-object p6, p0, LTb/b;->d:LX0/j;

    .line 11
    .line 12
    iput p7, p0, LTb/b;->e:F

    .line 13
    .line 14
    iput p8, p0, LTb/b;->f:I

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
    const/16 p1, 0x1001

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v9

    .line 15
    iget-object v5, p0, LTb/b;->d:LX0/j;

    .line 16
    .line 17
    iget v6, p0, LTb/b;->e:F

    .line 18
    .line 19
    iget v7, p0, LTb/b;->f:I

    .line 20
    .line 21
    iget-object v0, p0, LTb/b;->a:LO0/i;

    .line 22
    .line 23
    iget-wide v1, p0, LTb/b;->b:J

    .line 24
    .line 25
    iget-wide v3, p0, LTb/b;->c:J

    .line 26
    .line 27
    invoke-static/range {v0 .. v9}, LTb/c;->a(LO0/i;JJLX0/j;FILz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
