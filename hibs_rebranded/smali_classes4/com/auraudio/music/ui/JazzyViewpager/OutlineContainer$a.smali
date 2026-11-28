.class public Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$a;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getInterpolation(F)F
    .locals 2

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float/2addr p1, v0

    mul-float v1, p1, p1

    mul-float v1, v1, p1

    add-float/2addr v1, v0

    return v1
.end method
