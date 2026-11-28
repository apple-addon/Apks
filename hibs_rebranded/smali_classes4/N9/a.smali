.class public abstract LN9/a;
.super LN9/q;
.source "SourceFile"


# static fields
.field public static final c:Ljava/lang/String; = "Expected %s claim to be: %s, but was: %s."

.field public static final d:Ljava/lang/String; = "Expected %s claim to be: %s, but was not present in the JWT claims."


# instance fields
.field public final a:LN9/j;

.field public final b:LN9/b;


# direct methods
.method public constructor <init>(LN9/j;LN9/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3}, LN9/q;-><init>(Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, LN9/a;->a:LN9/j;

    .line 3
    iput-object p2, p0, LN9/a;->b:LN9/b;

    return-void
.end method

.method public constructor <init>(LN9/j;LN9/b;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 4
    invoke-direct {p0, p3, p4}, LN9/q;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    iput-object p1, p0, LN9/a;->a:LN9/j;

    .line 6
    iput-object p2, p0, LN9/a;->b:LN9/b;

    return-void
.end method


# virtual methods
.method public a()LN9/b;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/a;->b:LN9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LN9/j;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/a;->a:LN9/j;

    .line 2
    .line 3
    return-object v0
.end method
