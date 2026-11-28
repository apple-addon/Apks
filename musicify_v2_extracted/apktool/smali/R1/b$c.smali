.class public final LR1/b$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/b;-><init>(Landroid/content/Context;Lz0/x;ILh1/b;Landroid/view/View;Lo1/q0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LO0/i;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/E;

.field public final synthetic b:LO0/i;


# direct methods
.method public constructor <init>(Lo1/E;LO0/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/b$c;->a:Lo1/E;

    .line 2
    .line 3
    iput-object p2, p0, LR1/b$c;->b:LO0/i;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    iget-object v0, p0, LR1/b$c;->b:LO0/i;

    .line 4
    .line 5
    invoke-interface {p1, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p0, p0, LR1/b$c;->a:Lo1/E;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lo1/E;->j(LO0/i;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
