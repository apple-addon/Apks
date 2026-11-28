.class public interface abstract Lt5/U$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt5/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation


# virtual methods
.method public abstract cleanSearchEditText()V
.end method

.method public abstract getSearchString()Ljava/lang/String;
.end method

.method public abstract getViewPager()Landroidx/viewpager/widget/ViewPager;
.end method

.method public abstract openDrawer()V
.end method

.method public abstract updateFragmentDatas(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract updateMenuView(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract updateSearchEditTextString(Ljava/lang/String;)V
.end method

.method public abstract updateSelectPosition(I)V
.end method
