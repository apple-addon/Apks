.class public LQ9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ9/h;


# static fields
.field public static final b:Ljava/nio/charset/Charset;


# instance fields
.field public final a:LQ9/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "US-ASCII"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LQ9/a;->b:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LN9/z;Ljava/security/Key;)V
    .locals 1

    .line 1
    sget-object v0, LQ9/c;->a:LQ9/r;

    invoke-direct {p0, v0, p1, p2}, LQ9/a;-><init>(LQ9/r;LN9/z;Ljava/security/Key;)V

    return-void
.end method

.method public constructor <init>(LQ9/r;LN9/z;Ljava/security/Key;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "SignerFactory argument cannot be null."

    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {p1, p2, p3}, LQ9/r;->a(LN9/z;Ljava/security/Key;)LQ9/q;

    move-result-object p1

    iput-object p1, p0, LQ9/a;->a:LQ9/q;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, LQ9/a;->b:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, LO9/p;->b:LO9/p;

    .line 8
    .line 9
    invoke-interface {v0, p2}, LO9/p;->a(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget-object v0, p0, LQ9/a;->a:LQ9/q;

    .line 14
    .line 15
    invoke-interface {v0, p1, p2}, LQ9/q;->b([B[B)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method
