.class public final Lcom/apple/android/music/common/B$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/B;->b(Loi/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/B;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lw6/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/B;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/B;",
            "Loi/l<",
            "-",
            "Lw6/c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/B$a;->a:Lcom/apple/android/music/common/B;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/B$a;->b:Loi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/B$a;->a:Lcom/apple/android/music/common/B;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/apple/android/music/common/B;->d:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/B$a;->b:Loi/l;

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 27
    .line 28
    sget-object v1, LWh/a;->c:LOh/f;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v1, Lcom/apple/android/music/common/C;

    .line 37
    .line 38
    invoke-direct {v1, v0, p0}, Lcom/apple/android/music/common/C;-><init>(Lcom/apple/android/music/common/B;Loi/l;)V

    .line 39
    .line 40
    .line 41
    new-instance p0, LDf/d;

    .line 42
    .line 43
    invoke-direct {p0, v0}, LDf/d;-><init>(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1, p0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    iput-object p0, v0, Lcom/apple/android/music/common/B;->a:LHh/i;

    .line 51
    .line 52
    :cond_1
    return-void
.end method
