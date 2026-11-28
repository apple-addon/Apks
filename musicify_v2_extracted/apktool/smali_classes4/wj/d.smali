.class public final Lwj/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# static fields
.field public static final a:Lwj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lwj/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lwj/d;->a:Lwj/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lwj/e;->a:Lwj/e;

    .line 2
    .line 3
    sget-object p0, LBi/g;->f:Lai/t;

    .line 4
    .line 5
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LBi/g;

    .line 10
    .line 11
    return-object p0
.end method
