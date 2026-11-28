.class public final LL4/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LTf/q;

.field public static final b:LTf/q;

.field public static final c:LTf/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "\n"

    .line 2
    .line 3
    invoke-static {v0}, LTf/q;->a(Ljava/lang/String;)LTf/q;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sput-object v1, LL4/a;->a:LTf/q;

    .line 8
    .line 9
    const-string v1, "\r\n"

    .line 10
    .line 11
    invoke-static {v1}, LTf/q;->a(Ljava/lang/String;)LTf/q;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sput-object v1, LL4/a;->b:LTf/q;

    .line 16
    .line 17
    new-instance v1, LTf/f;

    .line 18
    .line 19
    invoke-direct {v1, v0}, LTf/f;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v1, LL4/a;->c:LTf/f;

    .line 23
    .line 24
    return-void
.end method
