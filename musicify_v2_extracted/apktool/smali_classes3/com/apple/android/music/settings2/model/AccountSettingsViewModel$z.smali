.class public final Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$z;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->signOut(Loi/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Loi/a;


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$z;->a:Loi/a;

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
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel$z;->a:Loi/a;

    .line 5
    .line 6
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method
