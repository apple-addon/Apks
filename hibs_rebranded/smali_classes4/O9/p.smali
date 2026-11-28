.class public interface abstract LO9/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LO9/p;

.field public static final b:LO9/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO9/m;

    .line 2
    .line 3
    invoke-direct {v0}, LO9/m;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LO9/m;->a()LO9/p;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LO9/p;->a:LO9/p;

    .line 11
    .line 12
    new-instance v0, LO9/d;

    .line 13
    .line 14
    invoke-direct {v0}, LO9/d;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, LO9/p;->b:LO9/p;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;)[B
.end method

.method public abstract b(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract c(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public abstract d([B)Ljava/lang/String;
.end method
