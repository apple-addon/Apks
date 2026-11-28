.class public final synthetic LSb/k3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:J

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;IJLoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/k3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/k3;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LSb/k3;->c:I

    .line 9
    .line 10
    iput-wide p4, p0, LSb/k3;->d:J

    .line 11
    .line 12
    iput-object p6, p0, LSb/k3;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/16 p1, 0x187

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v7

    .line 15
    iget-wide v3, p0, LSb/k3;->d:J

    .line 16
    .line 17
    iget-object v5, p0, LSb/k3;->e:Loi/a;

    .line 18
    .line 19
    iget-object v0, p0, LSb/k3;->a:LO0/i;

    .line 20
    .line 21
    iget-object v1, p0, LSb/k3;->b:Ljava/lang/String;

    .line 22
    .line 23
    iget v2, p0, LSb/k3;->c:I

    .line 24
    .line 25
    invoke-static/range {v0 .. v7}, LSb/m3;->a(LO0/i;Ljava/lang/String;IJLoi/a;Lz0/n;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
