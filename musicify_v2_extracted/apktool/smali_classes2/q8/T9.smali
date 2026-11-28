.class public abstract Lq8/T9;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomTextView;

.field public Y:Ljava/lang/String;

.field public Z:Landroid/graphics/drawable/Drawable;

.field public a0:Z

.field public b0:Z

.field public c0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public abstract o0(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract p0(Z)V
.end method

.method public abstract q0(Z)V
.end method

.method public abstract r0(Loi/l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
