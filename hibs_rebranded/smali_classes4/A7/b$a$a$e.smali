.class public LA7/b$a$a$e;
.super Ls7/d$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/b$a$a;->onCompleted(Ljava/lang/Exception;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/b$a$a;


# direct methods
.method public constructor <init>(LA7/b$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b$a$a$e;->a:LA7/b$a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ls7/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ls7/d$a;->w(Lr7/I;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LA7/b$a$a$e;->a:LA7/b$a$a;

    .line 5
    .line 6
    iget-object p1, p1, LA7/d;->j:Lr7/A;

    .line 7
    .line 8
    invoke-interface {p1}, Lr7/I;->close()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
