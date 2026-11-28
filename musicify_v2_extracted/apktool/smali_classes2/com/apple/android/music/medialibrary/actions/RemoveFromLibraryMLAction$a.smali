.class public final Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->l()Landroid/view/View$OnClickListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$a;->a:Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$a;->a:Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 4
    .line 5
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0, p1}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
