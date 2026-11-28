.class public final synthetic Lwa/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/p;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/e;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/e;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/e;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/e;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lwa/e;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lwa/e;->f:Loi/p;

    .line 15
    .line 16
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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    iget-object v3, p0, Lwa/e;->d:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v4, p0, Lwa/e;->e:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v5, p0, Lwa/e;->f:Loi/p;

    .line 19
    .line 20
    iget-object v0, p0, Lwa/e;->a:LO0/i;

    .line 21
    .line 22
    iget-object v1, p0, Lwa/e;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, Lwa/e;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static/range {v0 .. v7}, Lwa/h;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/p;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
