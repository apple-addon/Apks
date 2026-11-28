.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz1/c;

.field public final synthetic b:Lv7/F;

.field public final synthetic c:LB7/c;


# direct methods
.method public constructor <init>(Lz1/c;Lv7/F;LB7/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;->a:Lz1/c;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;->b:Lv7/F;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;->c:LB7/c;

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
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;->c:LB7/c;

    .line 27
    .line 28
    iget-object v3, p1, LB7/c;->b:Lcom/apple/android/music/collection2/fragment/c;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;->b:Lv7/F;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;->a:Lz1/c;

    .line 33
    .line 34
    const/16 v5, 0x6c00

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-static/range {v0 .. v5}, Lv7/E;->b(LO0/i;Lz1/c;Lv7/F;Lcom/apple/android/music/collection2/fragment/c;Lz0/n;I)V

    .line 38
    .line 39
    .line 40
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
