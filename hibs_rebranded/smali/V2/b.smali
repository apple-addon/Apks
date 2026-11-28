.class public LV2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV2/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LT2/l<",
        "LT2/d;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LT2/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/k<",
            "LT2/d;",
            "LT2/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LV2/b;-><init>(LT2/k;)V

    return-void
.end method

.method public constructor <init>(LT2/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/k<",
            "LT2/d;",
            "LT2/d;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LV2/b;->a:LT2/k;

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;II)LN2/c;
    .locals 0

    .line 1
    check-cast p1, LT2/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LV2/b;->b(LT2/d;II)LN2/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(LT2/d;II)LN2/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/d;",
            "II)",
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, LV2/b;->a:LT2/k;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    invoke-virtual {p2, p1, p3, p3}, LT2/k;->a(Ljava/lang/Object;II)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, LT2/d;

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    iget-object p2, p0, LV2/b;->a:LT2/k;

    .line 15
    .line 16
    invoke-virtual {p2, p1, p3, p3, p1}, LT2/k;->b(Ljava/lang/Object;IILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, p2

    .line 21
    :cond_1
    :goto_0
    new-instance p2, LN2/g;

    .line 22
    .line 23
    invoke-direct {p2, p1}, LN2/g;-><init>(LT2/d;)V

    .line 24
    .line 25
    .line 26
    return-object p2
.end method
