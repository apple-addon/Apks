.class public final Lcom/apple/android/music/library3/e0$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/e0;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lm1/y0$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU1/F;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(LU1/F;Ljava/util/List;Ljava/util/LinkedHashMap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/e0$a;->a:LU1/F;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/e0$a;->b:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/e0$a;->c:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library3/e0$a;->c:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library3/e0$a;->a:LU1/F;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/library3/e0$a;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {v1, p1, p0, v0}, LU1/F;->e(Lm1/y0$a;Ljava/util/List;Ljava/util/Map;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
