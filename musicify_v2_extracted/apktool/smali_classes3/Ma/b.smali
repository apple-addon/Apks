.class public final LMa/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMa/b$a;,
        LMa/b$b;
    }
.end annotation


# static fields
.field public static final a:Landroid/content/res/Resources;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LMa/b;->a:Landroid/content/res/Resources;

    .line 12
    .line 13
    return-void
.end method
