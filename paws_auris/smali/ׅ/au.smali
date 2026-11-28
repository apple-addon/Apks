.class public final Lׅ/au;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Landroid/view/ViewGroup;

.field public final synthetic B:Lׅ/bu;

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lׅ/bu;Landroid/view/ViewGroup;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/au;->B:Lׅ/bu;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/au;->A:Landroid/view/ViewGroup;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/au;->X:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/au;->B:Lׅ/bu;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bu;->Х:Lׅ/u80;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/au;->A:Landroid/view/ViewGroup;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/au;->X:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lׅ/u80;->А(Landroid/view/ViewGroup;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 13
    .line 14
    return-object v0
.end method
