.class public final Li1/f$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li1/f;->a(JLjava/util/List;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Li1/f;

.field public final synthetic b:LO0/i$c;


# direct methods
.method public constructor <init>(Li1/f;LO0/i$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li1/f$a;->a:Li1/f;

    .line 2
    .line 3
    iput-object p2, p0, Li1/f$a;->b:LO0/i$c;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Li1/f$a;->a:Li1/f;

    .line 2
    .line 3
    iget-object p0, p0, Li1/f$a;->b:LO0/i$c;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Li1/f;->d(LO0/i$c;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
