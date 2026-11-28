.class public final LR1/b$k;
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
        "Loi/l<",
        "-",
        "LU0/d;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR1/s;


# direct methods
.method public constructor <init>(LR1/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/b$k;->a:LR1/s;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Loi/l;

    .line 2
    .line 3
    iget-object p0, p0, LR1/b$k;->a:LR1/s;

    .line 4
    .line 5
    iput-object p1, p0, LR1/b;->Q:Loi/l;

    .line 6
    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    return-object p0
.end method
