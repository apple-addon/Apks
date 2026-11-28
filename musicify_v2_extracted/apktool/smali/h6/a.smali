.class public final Lh6/a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Ljk/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lh6/c;


# direct methods
.method public constructor <init>(Lh6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/a;->a:Lh6/c;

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
    sget-object v0, Ljk/d;->n:Ljk/d;

    .line 2
    .line 3
    iget-object p0, p0, Lh6/a;->a:Lh6/c;

    .line 4
    .line 5
    iget-object p0, p0, Lh6/c;->f:Ljk/t;

    .line 6
    .line 7
    invoke-static {p0}, Ljk/d$b;->a(Ljk/t;)Ljk/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
