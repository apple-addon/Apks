.class public Lv7/i;
.super Lv7/m;
.source "SourceFile"


# static fields
.field public static final o:Ljava/lang/String; = "GET"


# direct methods
.method public constructor <init>(Landroid/net/Uri;)V
    .locals 1

    .line 2
    const-string v0, "GET"

    invoke-direct {p0, p1, v0}, Lv7/m;-><init>(Landroid/net/Uri;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v0, "GET"

    invoke-direct {p0, p1, v0}, Lv7/m;-><init>(Landroid/net/Uri;Ljava/lang/String;)V

    return-void
.end method
