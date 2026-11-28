.class public final LQi/k$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQi/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQi/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LQi/k$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LQi/k$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQi/k$a;->a:LQi/k$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LUi/x;)LEi/g0;
    .locals 0

    .line 1
    const-string p0, "javaTypeParameter"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method
