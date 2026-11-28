.class public LY9/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final synthetic c:LY9/a;


# direct methods
.method public constructor <init>(LY9/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY9/a$a;->c:LY9/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LY9/a$a;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LY9/a$a;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)LY9/a$b;
    .locals 2

    .line 1
    new-instance v0, LY9/a$b;

    .line 2
    .line 3
    iget-object v1, p0, LY9/a$a;->c:LY9/a;

    .line 4
    .line 5
    invoke-direct {v0, v1, p0, p1}, LY9/a$b;-><init>(LY9/a;LY9/a$a;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method
