.class public abstract Lׅ/dm0;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static В(Lׅ/zj0;)Lׅ/fm0;
    .locals 2

    .line 1
    new-instance v0, Lׅ/fm0;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    check-cast v1, Lׅ/x72;

    .line 5
    .line 6
    invoke-interface {v1}, Lׅ/x72;->getViewModelStore()Lׅ/w72;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p0, v1}, Lׅ/fm0;-><init>(Lׅ/zj0;Lׅ/w72;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
