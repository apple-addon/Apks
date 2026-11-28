.class public LA7/s$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/s$a;->a(LA7/c;LA7/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/e;

.field public final synthetic b:LA7/s$a;


# direct methods
.method public constructor <init>(LA7/s$a;LA7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/s$a$b;->b:LA7/s$a;

    .line 2
    .line 3
    iput-object p2, p0, LA7/s$a$b;->a:LA7/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iget-object p1, p0, LA7/s$a$b;->a:LA7/e;

    .line 2
    .line 3
    invoke-interface {p1}, LA7/e;->end()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
