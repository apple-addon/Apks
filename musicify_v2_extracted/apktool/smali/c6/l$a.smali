.class public final Lc6/l$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc6/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/h$a<",
        "Landroid/net/Uri;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;Li6/k;)Lc6/h;
    .locals 1

    .line 1
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "android.resource"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, Lc6/l;

    .line 18
    .line 19
    invoke-direct {p0, p1, p2}, Lc6/l;-><init>(Landroid/net/Uri;Li6/k;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
