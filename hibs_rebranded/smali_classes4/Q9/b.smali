.class public LQ9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ9/i;


# static fields
.field public static final b:Ljava/nio/charset/Charset;


# instance fields
.field public final a:LQ9/s;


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
    sput-object v0, LQ9/b;->b:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LN9/z;Ljava/security/Key;)V
    .locals 1

    .line 1
    sget-object v0, LQ9/d;->a:LQ9/t;

    invoke-direct {p0, v0, p1, p2}, LQ9/b;-><init>(LQ9/t;LN9/z;Ljava/security/Key;)V

    return-void
.end method

.method public constructor <init>(LQ9/t;LN9/z;Ljava/security/Key;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "SignerFactory argument cannot be null."

    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {p1, p2, p3}, LQ9/t;->a(LN9/z;Ljava/security/Key;)LQ9/s;

    move-result-object p1

    iput-object p1, p0, LQ9/b;->a:LQ9/s;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LQ9/b;->b:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LQ9/b;->a:LQ9/s;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LQ9/s;->a([B)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, LO9/p;->b:LO9/p;

    .line 14
    .line 15
    invoke-interface {v0, p1}, LO9/p;->d([B)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
