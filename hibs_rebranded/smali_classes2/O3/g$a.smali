.class public final LO3/g$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO3/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LO3/D;

.field public final b:Ljava/lang/reflect/Field;

.field public c:LO3/n;


# direct methods
.method public constructor <init>(LO3/D;Ljava/lang/reflect/Field;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/g$a;->a:LO3/D;

    .line 5
    .line 6
    iput-object p2, p0, LO3/g$a;->b:Ljava/lang/reflect/Field;

    .line 7
    .line 8
    invoke-static {}, LO3/n;->e()LO3/n;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LO3/g$a;->c:LO3/n;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()LO3/f;
    .locals 4

    .line 1
    new-instance v0, LO3/f;

    .line 2
    .line 3
    iget-object v1, p0, LO3/g$a;->a:LO3/D;

    .line 4
    .line 5
    iget-object v2, p0, LO3/g$a;->b:Ljava/lang/reflect/Field;

    .line 6
    .line 7
    iget-object v3, p0, LO3/g$a;->c:LO3/n;

    .line 8
    .line 9
    invoke-virtual {v3}, LO3/n;->b()LO3/p;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-direct {v0, v1, v2, v3}, LO3/f;-><init>(LO3/D;Ljava/lang/reflect/Field;LO3/p;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
