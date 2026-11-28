.class public final synthetic LVb/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LSb/i5;

.field public final synthetic f:Lmh/w;

.field public final synthetic g:Loi/l;

.field public final synthetic h:LG5/f;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Ljava/lang/String;Ljava/lang/String;LSb/i5;Lmh/w;Loi/l;LG5/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, LVb/e;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LVb/e;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LVb/e;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LVb/e;->e:LSb/i5;

    .line 13
    .line 14
    iput-object p6, p0, LVb/e;->f:Lmh/w;

    .line 15
    .line 16
    iput-object p7, p0, LVb/e;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, LVb/e;->h:LG5/f;

    .line 19
    .line 20
    iput p9, p0, LVb/e;->j:I

    .line 21
    .line 22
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
    iget p1, p0, LVb/e;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v9

    .line 17
    iget-object v0, p0, LVb/e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    iget-object v5, p0, LVb/e;->f:Lmh/w;

    .line 20
    .line 21
    iget-object v6, p0, LVb/e;->g:Loi/l;

    .line 22
    .line 23
    iget-object v7, p0, LVb/e;->h:LG5/f;

    .line 24
    .line 25
    iget-object v1, p0, LVb/e;->b:LO0/i;

    .line 26
    .line 27
    iget-object v2, p0, LVb/e;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, LVb/e;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v4, p0, LVb/e;->e:LSb/i5;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, LVb/h;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;LO0/i;Ljava/lang/String;Ljava/lang/String;LSb/i5;Lmh/w;Loi/l;LG5/f;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
