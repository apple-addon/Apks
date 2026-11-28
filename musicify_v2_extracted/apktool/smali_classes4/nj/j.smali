.class public final Lnj/j;
.super Lnj/a;
.source "MusicApp"


# instance fields
.field public final b:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Lnj/l;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ltj/l;Loi/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltj/l;",
            "Loi/a<",
            "+",
            "Lnj/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lnj/a;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lnj/i;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1, p2}, Lnj/i;-><init>(ILoi/a;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Ltj/l;->c(Loi/a;)Ltj/c$h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lnj/j;->b:Ltj/i;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final i()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lnj/j;->b:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnj/l;

    .line 8
    .line 9
    return-object p0
.end method
