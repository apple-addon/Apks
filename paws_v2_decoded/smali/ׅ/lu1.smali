.class public final synthetic Lׅ/lu1;
.super Ljava/lang/Object;
.source "_"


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
    iput-object p1, p0, Lׅ/lu1;->В:Lׅ/ou1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(II)V
    .locals 1

    .line 1
    const/16 v0, 0xe75

    .line 2
    .line 3
    if-ne p1, v0, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/lu1;->В:Lׅ/ou1;

    .line 6
    .line 7
    iget-boolean v0, p1, Lׅ/ou1;->у:Z

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p1, Lׅ/ou1;->у:Z

    .line 16
    .line 17
    iget-object v0, p1, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 18
    .line 19
    invoke-static {v0}, Lׅ/cu1;->у(Lׅ/lu1;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    if-nez p2, :cond_2

    .line 23
    .line 24
    iget-object p2, p1, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 25
    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    iput-object v0, p1, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 31
    .line 32
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_1
    return-void
.end method
