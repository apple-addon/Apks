.class public final synthetic Lu0/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lu0/m;

.field public final synthetic c:LO0/i;

.field public final synthetic d:J

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(ZLu0/m;LO0/i;JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lu0/e;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lu0/e;->b:Lu0/m;

    .line 7
    .line 8
    iput-object p3, p0, Lu0/e;->c:LO0/i;

    .line 9
    .line 10
    iput-wide p4, p0, Lu0/e;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lu0/e;->e:J

    .line 13
    .line 14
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
    const/16 p1, 0x41

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v8

    .line 15
    iget-wide v3, p0, Lu0/e;->d:J

    .line 16
    .line 17
    iget-wide v5, p0, Lu0/e;->e:J

    .line 18
    .line 19
    iget-boolean v0, p0, Lu0/e;->a:Z

    .line 20
    .line 21
    iget-object v1, p0, Lu0/e;->b:Lu0/m;

    .line 22
    .line 23
    iget-object v2, p0, Lu0/e;->c:LO0/i;

    .line 24
    .line 25
    invoke-static/range {v0 .. v8}, Lu0/h;->b(ZLu0/m;LO0/i;JJLz0/n;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
