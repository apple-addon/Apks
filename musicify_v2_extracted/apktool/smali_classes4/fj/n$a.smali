.class public final Lfj/n$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfj/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lfj/n$a$a;
    }
.end annotation


# direct methods
.method public static a(Loi/l;)Lfj/q;
    .locals 1

    .line 1
    const-string v0, "changeOptions"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lfj/w;

    .line 7
    .line 8
    invoke-direct {v0}, Lfj/w;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    iput-boolean p0, v0, Lfj/w;->a:Z

    .line 16
    .line 17
    new-instance p0, Lfj/q;

    .line 18
    .line 19
    invoke-direct {p0, v0}, Lfj/q;-><init>(Lfj/w;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
