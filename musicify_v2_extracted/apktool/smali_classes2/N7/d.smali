.class public final LN7/d;
.super Landroid/animation/ValueAnimator;
.source "MusicApp"

# interfaces
.implements LN7/c;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/animation/ValueAnimator;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN7/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getTag()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LN7/d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
