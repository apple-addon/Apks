.class public LY9/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation build Ledu/umd/cs/findbugs/annotations/SuppressFBWarnings;
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LY9/a$a;

.field public final synthetic c:LY9/a;


# direct methods
.method public constructor <init>(LY9/a;LY9/a$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY9/a$b;->c:LY9/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LY9/a$b;->b:LY9/a$a;

    .line 7
    .line 8
    iput-object p3, p0, LY9/a$b;->a:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method
