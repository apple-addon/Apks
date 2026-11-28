.class public final synthetic LA6/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/medialibrary/library/a;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/v;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/medialibrary/library/a;Lcom/apple/android/music/collection/mediaapi/viewmodel/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA6/l;->a:Lcom/apple/android/medialibrary/library/a;

    .line 5
    .line 6
    iput-object p2, p0, LA6/l;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/v;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LA6/l;->a:Lcom/apple/android/medialibrary/library/a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->C:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 4
    .line 5
    iget-object p0, p0, LA6/l;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/v;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;->release(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin$a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
