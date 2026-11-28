.class public final Ll0/o1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ll0/m1;

.field public final synthetic b:Ll0/h;


# direct methods
.method public constructor <init>(Ll0/m1;Ll0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/o1;->a:Ll0/m1;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/o1;->b:Ll0/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Ll0/o1;->a:Ll0/m1;

    .line 4
    .line 5
    iget-object p1, p1, Ll0/m1;->a:Lk0/e;

    .line 6
    .line 7
    iget-object p1, p1, Lk0/e;->f:LB0/c;

    .line 8
    .line 9
    iget-object p0, p0, Ll0/o1;->b:Ll0/h;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
