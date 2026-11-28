.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/Integer;

.field public final synthetic c:Lv7/F;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Lv7/F;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->b:Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->c:Lv7/F;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->c:Lv7/F;

    .line 27
    .line 28
    iget-object v3, p1, Lv7/F;->b:Lz1/X;

    .line 29
    .line 30
    sget p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->d:Lz0/t0;

    .line 33
    .line 34
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    move-object v4, p1

    .line 39
    check-cast v4, Loi/l;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->a:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;->b:Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-static/range {v0 .. v6}, LSb/N;->c(LO0/i$a;Ljava/lang/String;Ljava/lang/Integer;Lz1/X;Loi/l;Lz0/n;I)V

    .line 48
    .line 49
    .line 50
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method
