.class public final LEi/H;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEi/H$a;,
        LEi/H$b;
    }
.end annotation


# instance fields
.field public final a:Ltj/c;

.field public final b:LEi/D;

.field public final c:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "Ldj/c;",
            "LEi/I;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "LEi/H$a;",
            "LEi/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ltj/c;LEi/D;)V
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LEi/H;->a:Ltj/c;

    .line 10
    .line 11
    iput-object p2, p0, LEi/H;->b:LEi/D;

    .line 12
    .line 13
    new-instance p2, LEi/F;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {p2, p0, v0}, LEi/F;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iput-object p2, p0, LEi/H;->c:Ltj/g;

    .line 24
    .line 25
    new-instance p2, LEi/G;

    .line 26
    .line 27
    invoke-direct {p2, p0, v0}, LEi/G;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LEi/H;->d:Ltj/g;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final a(Ldj/b;Ljava/util/List;)LEi/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/b;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "LEi/e;"
        }
    .end annotation

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LEi/H$a;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LEi/H$a;-><init>(Ldj/b;Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LEi/H;->d:Ltj/g;

    .line 12
    .line 13
    check-cast p0, Ltj/c$k;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LEi/e;

    .line 20
    .line 21
    return-object p0
.end method
