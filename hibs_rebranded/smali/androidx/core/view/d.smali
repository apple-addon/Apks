.class public final synthetic Landroidx/core/view/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/F;


# instance fields
.field public final synthetic a:Ljava/util/function/Predicate;


# direct methods
.method public synthetic constructor <init>(Ljava/util/function/Predicate;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/core/view/d;->a:Ljava/util/function/Predicate;

    return-void
.end method


# virtual methods
.method public synthetic a(Lh0/F;)Lh0/F;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lh0/E;->a(Lh0/F;Lh0/F;)Lh0/F;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public synthetic b(Lh0/F;)Lh0/F;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lh0/E;->c(Lh0/F;Lh0/F;)Lh0/F;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public synthetic negate()Lh0/F;
    .locals 1

    .line 1
    invoke-static {p0}, Lh0/E;->b(Lh0/F;)Lh0/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/d;->a:Ljava/util/function/Predicate;

    check-cast p1, Landroid/content/ClipData$Item;

    invoke-interface {v0, p1}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
