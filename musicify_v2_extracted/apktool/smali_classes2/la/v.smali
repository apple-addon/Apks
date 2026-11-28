.class public final synthetic Lla/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LN8/d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LN8/d;Ljava/lang/String;ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/v;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/v;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lla/v;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lla/v;->d:Ljava/lang/String;

    .line 11
    .line 12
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
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget v2, p0, Lla/v;->c:I

    .line 15
    .line 16
    iget-object v3, p0, Lla/v;->d:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, p0, Lla/v;->a:LN8/d;

    .line 19
    .line 20
    iget-object v1, p0, Lla/v;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lla/I;->f(LN8/d;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
