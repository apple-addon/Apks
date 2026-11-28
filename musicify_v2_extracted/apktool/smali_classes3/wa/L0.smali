.class public final synthetic Lwa/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lwa/L0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p1, p0, Lwa/L0;->b:I

    .line 7
    .line 8
    iput-object p4, p0, Lwa/L0;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p5, p0, Lwa/L0;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p6, p0, Lwa/L0;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    move-result v1

    .line 14
    iget-object v3, p0, Lwa/L0;->c:Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object v4, p0, Lwa/L0;->d:Ljava/util/List;

    .line 17
    .line 18
    iget-object v5, p0, Lwa/L0;->e:Loi/a;

    .line 19
    .line 20
    iget-object v2, p0, Lwa/L0;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget v0, p0, Lwa/L0;->b:I

    .line 23
    .line 24
    invoke-static/range {v0 .. v6}, Lwa/N0;->b(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;Lz0/n;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
