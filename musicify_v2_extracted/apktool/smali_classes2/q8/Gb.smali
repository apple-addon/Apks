.class public abstract Lq8/Gb;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/Monogram;

.field public final Y:Lcom/apple/android/music/common/CustomImageView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

.field public final a0:Lcom/apple/android/music/common/CustomImageView;

.field public final b0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public d0:Lcom/apple/android/music/model/SocialProfile;

.field public e0:Lcom/apple/android/music/common/R0;

.field public f0:I

.field public g0:F


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/Monogram;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextToggleButton;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/Gb;->X:Lcom/apple/android/music/common/views/Monogram;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/Gb;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/Gb;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/Gb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/Gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/Gb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/SocialProfile;)V
.end method

.method public abstract p0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract q0(F)V
.end method

.method public abstract setPosition(I)V
.end method
