.class public final Lcom/apple/android/music/common/fragment/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a$a;->a:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a$a;->a:Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->reload()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
