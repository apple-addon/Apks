.class public final Lp1/i1$c$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/i1$c;->a(Lp1/a;)Loi/a;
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
.field public final synthetic a:Lp1/a;

.field public final synthetic b:Lp1/i1$c$c;


# direct methods
.method public constructor <init>(Lp1/a;Lp1/i1$c$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/i1$c$a;->a:Lp1/a;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/i1$c$a;->b:Lp1/i1$c$c;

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
    iget-object v0, p0, Lp1/i1$c$a;->a:Lp1/a;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/i1$c$a;->b:Lp1/i1$c$c;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
