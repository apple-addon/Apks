.class public LI2/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/m;->e(LQ2/a;)LI2/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic c:LQ2/a;

.field public final synthetic d:LI2/m;


# direct methods
.method public constructor <init>(LI2/m;LQ2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m$a;->d:LI2/m;

    .line 2
    .line 3
    iput-object p2, p0, LI2/m$a;->c:LQ2/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public build()LQ2/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/m$a;->c:LQ2/a;

    .line 2
    .line 3
    return-object v0
.end method
