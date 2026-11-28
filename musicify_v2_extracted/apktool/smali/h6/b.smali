.class public final Lh6/b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Ljk/w;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lh6/c;


# direct methods
.method public constructor <init>(Lh6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/b;->a:Lh6/c;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lh6/b;->a:Lh6/c;

    .line 2
    .line 3
    iget-object p0, p0, Lh6/c;->f:Ljk/t;

    .line 4
    .line 5
    const-string v0, "Content-Type"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object v0, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 14
    .line 15
    invoke-static {p0}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method
