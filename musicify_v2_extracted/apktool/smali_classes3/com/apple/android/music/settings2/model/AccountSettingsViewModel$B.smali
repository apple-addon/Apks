.class public final Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->updateProfile(Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;->a:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    new-instance p1, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$D;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$D;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$B;->a:Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 9
    .line 10
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
