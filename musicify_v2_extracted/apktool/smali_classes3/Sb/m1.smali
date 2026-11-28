.class public interface abstract LSb/m1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static synthetic a(LSb/m1;Ljava/lang/String;I)V
    .locals 1

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    invoke-interface {p0, p1, v0}, LSb/m1;->b(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract b(Ljava/lang/String;Ljava/lang/Integer;)V
.end method
