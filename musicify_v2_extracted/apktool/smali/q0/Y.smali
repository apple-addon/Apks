.class public final synthetic Lq0/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:La0/a;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:Lq0/F;


# direct methods
.method public synthetic constructor <init>(Loi/a;LO0/i$a;La0/a;JJLq0/F;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/Y;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/Y;->b:LO0/i$a;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/Y;->c:La0/a;

    .line 9
    .line 10
    iput-wide p4, p0, Lq0/Y;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lq0/Y;->e:J

    .line 13
    .line 14
    iput-object p8, p0, Lq0/Y;->f:Lq0/F;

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
    const/4 p1, 0x7

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v9

    .line 14
    iget-wide v5, p0, Lq0/Y;->e:J

    .line 15
    .line 16
    iget-object v7, p0, Lq0/Y;->f:Lq0/F;

    .line 17
    .line 18
    iget-object v0, p0, Lq0/Y;->a:Loi/a;

    .line 19
    .line 20
    iget-object v1, p0, Lq0/Y;->b:LO0/i$a;

    .line 21
    .line 22
    iget-object v2, p0, Lq0/Y;->c:La0/a;

    .line 23
    .line 24
    iget-wide v3, p0, Lq0/Y;->d:J

    .line 25
    .line 26
    invoke-static/range {v0 .. v9}, Lq0/c0;->a(Loi/a;LO0/i$a;La0/a;JJLq0/F;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
