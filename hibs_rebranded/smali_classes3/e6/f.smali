.class public Le6/f;
.super Ld6/b;
.source "SourceFile"


# instance fields
.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "QobuzRequestCache"

    invoke-direct {p0, p1, v0}, Ld6/b;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 2
    iput-object v0, p0, Le6/f;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Ld6/b;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    const-string p1, "QobuzRequestCache"

    iput-object p1, p0, Le6/f;->h:Ljava/lang/String;

    return-void
.end method
