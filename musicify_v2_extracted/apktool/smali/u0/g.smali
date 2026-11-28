.class public final synthetic Lu0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lu0/m;

.field public final synthetic b:J

.field public final synthetic c:LO0/i;


# direct methods
.method public synthetic constructor <init>(Lu0/m;JLO0/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu0/g;->a:Lu0/m;

    .line 5
    .line 6
    iput-wide p2, p0, Lu0/g;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lu0/g;->c:LO0/i;

    .line 9
    .line 10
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
    const/16 p1, 0x181

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-wide v1, p0, Lu0/g;->b:J

    .line 16
    .line 17
    iget-object v3, p0, Lu0/g;->c:LO0/i;

    .line 18
    .line 19
    iget-object v0, p0, Lu0/g;->a:Lu0/m;

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lu0/h;->a(Lu0/m;JLO0/i;Lz0/n;I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
