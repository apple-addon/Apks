.class public abstract Ly5/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/database/DataSetObservable;

.field public b:Landroid/database/DataSetObserver;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/database/DataSetObservable;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/database/DataSetObservable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ly5/a;->a:Landroid/database/DataSetObservable;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract a(ILjava/lang/Object;)V
.end method

.method public abstract b()V
.end method

.method public abstract c()I
.end method

.method public d(Ljava/lang/Object;)I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public abstract e(I)Ljava/lang/String;
.end method

.method public abstract f(Landroidx/viewpager/widget/ViewPager;I)Landroidx/fragment/app/o;
.end method

.method public abstract g(Landroid/view/View;Ljava/lang/Object;)Z
.end method

.method public abstract h(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V
.end method

.method public abstract i()Landroid/os/Parcelable;
.end method

.method public abstract j(Ljava/lang/Object;)V
.end method

.method public abstract k(Landroidx/viewpager/widget/ViewPager;)V
.end method
