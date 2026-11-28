.class public final LTf/c$b;
.super LTf/c$j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LTf/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final b:LTf/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LTf/c$b;

    .line 2
    .line 3
    const-string v1, "CharMatcher.any()"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LTf/c$j;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LTf/c$b;->b:LTf/c$b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final c(C)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final d()LTf/c;
    .locals 0

    .line 1
    sget-object p0, LTf/c$m;->b:LTf/c$m;

    .line 2
    .line 3
    return-object p0
.end method
