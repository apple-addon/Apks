.class public final Lc6/i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc6/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/h$a<",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;Li6/k;)Lc6/h;
    .locals 0

    .line 1
    check-cast p1, Ljava/io/File;

    .line 2
    .line 3
    new-instance p0, Lc6/i;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lc6/i;-><init>(Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
