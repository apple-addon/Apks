.class public final Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$m;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$m;->a:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$i;->a:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$i;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel$m;->a:Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 4
    .line 5
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->access$get_profileShareUrl$p(Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
