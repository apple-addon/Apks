.class public LLb/j0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LLb/j0;->r(Ldb/d;Ljava/lang/String;IZZ)LLb/h0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Ldb/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LLb/j0;


# direct methods
.method public constructor <init>(LLb/j0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/j0$a;->a:LLb/j0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ldb/b;Ldb/b;)I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/j0$a;->a:LLb/j0;

    .line 2
    .line 3
    iget-object v0, v0, LLb/j0;->d:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {p1}, Ldb/b;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v0, p0, LLb/j0$a;->a:LLb/j0;

    .line 16
    .line 17
    iget-object v0, v0, LLb/j0;->d:Ljava/util/Map;

    .line 18
    .line 19
    invoke-interface {p2}, Ldb/b;->e()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Ljava/lang/Integer;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    move-object p1, v0

    .line 37
    :cond_0
    if-nez p2, :cond_1

    .line 38
    .line 39
    move-object p2, v0

    .line 40
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ldb/b;

    .line 2
    .line 3
    check-cast p2, Ldb/b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LLb/j0$a;->a(Ldb/b;Ldb/b;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
