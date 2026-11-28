.class public final LNi/K$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNi/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LNi/K$a$a;
    }
.end annotation


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LNi/K$a$a;
    .locals 1

    .line 1
    sget-object v0, LNi/K;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v0, LNi/K$a$a;

    .line 4
    .line 5
    invoke-static {p1}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p0, p1, p2, p3}, LNi/K$a$a;-><init>(Ljava/lang/String;Ldj/f;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
