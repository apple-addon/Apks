.class public final Lׅ/ua;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/xx0;


# static fields
.field public static final В:Lׅ/ua;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ua;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ua;->В:Lׅ/ua;

    .line 7
    .line 8
    const-string v0, "clientMetrics"

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/u30;->В(Ljava/lang/String;)Lׅ/u30;

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/hw1;->x(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    throw p1
.end method
