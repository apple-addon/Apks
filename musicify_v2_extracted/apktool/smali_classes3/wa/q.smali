.class public final synthetic Lwa/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

.field public final synthetic e:I

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Loi/a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Lcom/apple/android/music/mediaapi/models/MusicSummaries;ILjava/util/List;Ljava/util/List;Loi/l;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/q;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/q;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/q;->c:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/q;->d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 11
    .line 12
    iput p5, p0, Lwa/q;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lwa/q;->f:Ljava/util/List;

    .line 15
    .line 16
    iput-object p7, p0, Lwa/q;->g:Ljava/util/List;

    .line 17
    .line 18
    iput-object p8, p0, Lwa/q;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lwa/q;->j:Loi/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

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
    move-result v10

    .line 14
    iget-object v5, p0, Lwa/q;->f:Ljava/util/List;

    .line 15
    .line 16
    iget-object v6, p0, Lwa/q;->g:Ljava/util/List;

    .line 17
    .line 18
    iget-object v7, p0, Lwa/q;->h:Loi/l;

    .line 19
    .line 20
    iget-object v8, p0, Lwa/q;->j:Loi/a;

    .line 21
    .line 22
    iget-object v0, p0, Lwa/q;->a:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p0, Lwa/q;->b:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, p0, Lwa/q;->c:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 27
    .line 28
    iget-object v3, p0, Lwa/q;->d:Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 29
    .line 30
    iget v4, p0, Lwa/q;->e:I

    .line 31
    .line 32
    invoke-static/range {v0 .. v10}, Lwa/v;->c(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MusicSummaries;Lcom/apple/android/music/mediaapi/models/MusicSummaries;ILjava/util/List;Ljava/util/List;Loi/l;Loi/a;Lz0/n;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
