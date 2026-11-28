.class public final Lqj/j;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqj/j$a;
    }
.end annotation


# static fields
.field public static final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ldj/b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lqj/l;

.field public final b:Ltj/h;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, LBi/s$a;->c:Ldj/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ldj/d;->g()Ldj/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ldj/b;

    .line 8
    .line 9
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 14
    .line 15
    invoke-virtual {v0}, Ldj/d;->f()Ldj/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {v1, v2, v0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lqj/j;->c:Ljava/util/Set;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lqj/l;)V
    .locals 2

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lqj/j;->a:Lqj/l;

    .line 10
    .line 11
    new-instance v0, LKi/n;

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    invoke-direct {v0, p0, v1}, LKi/n;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Lqj/l;->a:Ltj/c;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lqj/j;->b:Ltj/h;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Ldj/b;Lqj/h;)LEi/e;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lqj/j$a;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lqj/j$a;-><init>(Ldj/b;Lqj/h;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lqj/j;->b:Ltj/h;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LEi/e;

    .line 18
    .line 19
    return-object p0
.end method
