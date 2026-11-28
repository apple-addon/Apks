.class public final synthetic Lׅ/ku1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/au1;


# instance fields
.field public final synthetic В:Lׅ/ou1;


# direct methods
.method public synthetic constructor <init>(Lׅ/ou1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ku1;->В:Lׅ/ou1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ku1;->В:Lׅ/ou1;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/ou1;->y:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/ou1;->Х()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/ou1;->В()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    iput-object v2, v0, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 23
    .line 24
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void
.end method
