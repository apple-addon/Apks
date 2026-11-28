.class public abstract LN3/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LN3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    :try_start_0
    const-class v0, LN3/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, La4/h;->l(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LN3/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    sput-object v0, LN3/h;->a:LN3/h;

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static d()LN3/h;
    .locals 1

    .line 1
    sget-object v0, LN3/h;->a:LN3/h;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public abstract a(LO3/l;)LG3/y;
.end method

.method public abstract b(LO3/a;)Ljava/lang/Boolean;
.end method

.method public abstract c(LO3/a;)Ljava/lang/Boolean;
.end method
