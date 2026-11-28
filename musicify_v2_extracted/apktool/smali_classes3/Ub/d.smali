.class public final synthetic LUb/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:LI/M;

.field public final synthetic g:Ljava/util/Map;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Lz1/c;IIZLI/M;Ljava/util/Map;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUb/d;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LUb/d;->b:Lz1/c;

    .line 7
    .line 8
    iput p3, p0, LUb/d;->c:I

    .line 9
    .line 10
    iput p4, p0, LUb/d;->d:I

    .line 11
    .line 12
    iput-boolean p5, p0, LUb/d;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, LUb/d;->f:LI/M;

    .line 15
    .line 16
    iput-object p7, p0, LUb/d;->g:Ljava/util/Map;

    .line 17
    .line 18
    iput p8, p0, LUb/d;->h:I

    .line 19
    .line 20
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
    iget p1, p0, LUb/d;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-object v5, p0, LUb/d;->f:LI/M;

    .line 18
    .line 19
    iget-object v6, p0, LUb/d;->g:Ljava/util/Map;

    .line 20
    .line 21
    iget-object v0, p0, LUb/d;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LUb/d;->b:Lz1/c;

    .line 24
    .line 25
    iget v2, p0, LUb/d;->c:I

    .line 26
    .line 27
    iget v3, p0, LUb/d;->d:I

    .line 28
    .line 29
    iget-boolean v4, p0, LUb/d;->e:Z

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, LUb/p;->c(LO0/i;Lz1/c;IIZLI/M;Ljava/util/Map;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
