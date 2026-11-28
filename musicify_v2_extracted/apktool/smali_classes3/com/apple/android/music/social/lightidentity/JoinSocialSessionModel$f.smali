.class public final Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$f;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->updateProfileImage(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$f;->a:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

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
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$f;->a:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
