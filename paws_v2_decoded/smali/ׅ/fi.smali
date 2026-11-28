.class public final synthetic Lׅ/fi;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic B:I

.field public final synthetic K:Lcom/maxmpz/widget/base/BusActionBehavior;

.field public final synthetic X:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic x:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic y:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public synthetic constructor <init>(ILandroid/view/View;ILkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroid/content/Context;ILcom/maxmpz/widget/MsgBus;Lcom/maxmpz/widget/base/BusActionBehavior;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lׅ/fi;->B:I

    .line 5
    .line 6
    iput-object p4, p0, Lׅ/fi;->A:Lkotlin/jvm/internal/Ref$IntRef;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/fi;->X:Lkotlin/jvm/internal/Ref$IntRef;

    .line 9
    .line 10
    iput-object p6, p0, Lׅ/fi;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 11
    .line 12
    iput-object p9, p0, Lׅ/fi;->y:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    iput-object p10, p0, Lׅ/fi;->K:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/fi;->A:Lkotlin/jvm/internal/Ref$IntRef;

    .line 2
    .line 3
    iget v4, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/fi;->X:Lkotlin/jvm/internal/Ref$IntRef;

    .line 6
    .line 7
    iget v5, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/fi;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 10
    .line 11
    iget-object v6, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/fi;->y:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/fi;->K:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 16
    .line 17
    iget v3, p0, Lׅ/fi;->B:I

    .line 18
    .line 19
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
