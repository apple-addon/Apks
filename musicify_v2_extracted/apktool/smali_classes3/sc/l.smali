.class public final synthetic Lsc/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i$a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsc/l;->a:LO0/i$a;

    .line 5
    .line 6
    iput-object p2, p0, Lsc/l;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lsc/l;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lsc/l;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lsc/l;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, Lsc/l;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput p7, p0, Lsc/l;->g:I

    .line 17
    .line 18
    iput-object p8, p0, Lsc/l;->h:Ljava/lang/String;

    .line 19
    .line 20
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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v9

    .line 14
    iget v6, p0, Lsc/l;->g:I

    .line 15
    .line 16
    iget-object v7, p0, Lsc/l;->h:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, p0, Lsc/l;->a:LO0/i$a;

    .line 19
    .line 20
    iget-object v1, p0, Lsc/l;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lsc/l;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lsc/l;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, Lsc/l;->e:Ljava/util/List;

    .line 27
    .line 28
    iget-object v5, p0, Lsc/l;->f:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static/range {v0 .. v9}, Lsc/n;->a(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
