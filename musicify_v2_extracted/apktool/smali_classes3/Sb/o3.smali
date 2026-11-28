.class public final synthetic LSb/o3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:La0/g;

.field public final synthetic d:J

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;La0/g;JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/o3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/o3;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/o3;->c:La0/g;

    .line 9
    .line 10
    iput-wide p4, p0, LSb/o3;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, LSb/o3;->e:J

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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    iget-wide v3, p0, LSb/o3;->d:J

    .line 15
    .line 16
    iget-wide v5, p0, LSb/o3;->e:J

    .line 17
    .line 18
    iget-object v0, p0, LSb/o3;->a:LO0/i;

    .line 19
    .line 20
    iget-object v1, p0, LSb/o3;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, LSb/o3;->c:La0/g;

    .line 23
    .line 24
    invoke-static/range {v0 .. v8}, LSb/p3;->a(LO0/i;Ljava/lang/String;La0/g;JJLz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
