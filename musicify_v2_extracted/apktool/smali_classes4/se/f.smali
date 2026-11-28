.class public final Lse/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static a:Ljava/lang/String;

.field public static b:Ljava/lang/Boolean;


# direct methods
.method public static a()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lse/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/app/Application;->getProcessName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lse/f;->a:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lse/f;->a:Ljava/lang/String;

    .line 12
    .line 13
    return-object v0
.end method
