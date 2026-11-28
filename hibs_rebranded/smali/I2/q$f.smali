.class public LI2/q$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le3/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public final a:Le3/m;


# direct methods
.method public constructor <init>(Le3/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI2/q$f;->a:Le3/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LI2/q$f;->a:Le3/m;

    .line 4
    .line 5
    invoke-virtual {p1}, Le3/m;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
