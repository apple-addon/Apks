.class public LF4/b$a;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF4/b;->q(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/io/File;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/io/File;

.field public final synthetic d:Ljava/io/File;

.field public final synthetic e:LF4/b;


# direct methods
.method public constructor <init>(LF4/b;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF4/b$a;->e:LF4/b;

    .line 2
    .line 3
    iput-object p2, p0, LF4/b$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LF4/b$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LF4/b$a;->c:Ljava/io/File;

    .line 8
    .line 9
    iput-object p5, p0, LF4/b$a;->d:Ljava/io/File;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    new-instance v0, LF4/d;

    .line 2
    .line 3
    invoke-direct {v0}, LF4/d;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LF4/b$a$a;

    .line 7
    .line 8
    invoke-direct {v1, p0}, LF4/b$a$a;-><init>(LF4/b$a;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, LF4/d;->f(LF4/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
