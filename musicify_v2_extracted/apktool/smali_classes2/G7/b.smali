.class public final LG7/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG7/b$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LG7/b;->a:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 5
    .line 6
    const-class p1, LG7/b;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LG7/b;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method
