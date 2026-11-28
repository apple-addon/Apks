.class public Lcom/maxmpz/widget/base/TextView;
.super Landroid/widget/TextView;
.source "_"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "AppCompatCustomView"
    }
.end annotation

.annotation runtime Landroid/widget/RemoteViews$RemoteView;
.end annotation


# instance fields
.field public B:Lׅ/z4;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const v0, 0x1010084

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 2
    invoke-virtual {p0, p1, v2, v0, v1}, Lcom/maxmpz/widget/base/TextView;->В(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const v0, 0x1010084

    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/maxmpz/widget/base/TextView;->В(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/maxmpz/widget/base/TextView;->В(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/TextView;->В(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final setAllCaps(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lׅ/z4;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, p0, v1}, Lׅ/z4;-><init>(Landroid/widget/TextView;Z)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lׅ/yn1;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lׅ/yn1;->m(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v0, 0x0

    .line 32
    const-string v1, "base.TextView"

    .line 33
    .line 34
    invoke-static {v1, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final setFilters([Landroid/text/InputFilter;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/z4;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/z4;-><init>(Landroid/widget/TextView;Z)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/z4;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/yn1;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lׅ/yn1;->H([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    .line 20
    .line 21
    .line 22
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    const-string v2, "base.TextView"

    .line 31
    .line 32
    invoke-static {v2, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/TextView;->setFilters([Landroid/text/InputFilter;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final В(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 4

    .line 1
    const-string v0, "base.TextView"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v3, 0x1a

    .line 7
    .line 8
    if-ge v2, v3, :cond_0

    .line 9
    .line 10
    invoke-static {p0, p1, p2, p3, p4}, Lׅ/t02;->В(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Lׅ/t02;->B(Landroid/widget/TextView;Landroid/content/Context;Landroid/util/AttributeSet;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 25
    .line 26
    .line 27
    :goto_1
    :try_start_1
    iget-object p1, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    new-instance p1, Lׅ/z4;

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    invoke-direct {p1, p0, p2}, Lׅ/z4;-><init>(Landroid/widget/TextView;Z)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 38
    .line 39
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/base/TextView;->B:Lׅ/z4;

    .line 40
    .line 41
    iget-object p1, p1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lׅ/yn1;

    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/yn1;->r()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :goto_2
    return-void
.end method
