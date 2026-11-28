.class public Lb3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb3/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LT2/l<",
        "LK2/a;",
        "LK2/a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;II)LN2/c;
    .locals 0

    .line 1
    check-cast p1, LK2/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lb3/g;->b(LK2/a;II)LN2/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(LK2/a;II)LN2/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK2/a;",
            "II)",
            "LN2/c<",
            "LK2/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p2, Lb3/g$a;

    .line 2
    .line 3
    invoke-direct {p2, p1}, Lb3/g$a;-><init>(LK2/a;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
