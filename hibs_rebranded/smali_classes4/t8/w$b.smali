.class public Lt8/w$b;
.super Lf8/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt8/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf8/e<",
        "LD8/a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>([LD8/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lf8/e;-><init>([Le8/d;)V

    return-void
.end method

.method public synthetic constructor <init>([LD8/a;Lt8/w$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lt8/w$b;-><init>([LD8/a;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic o()Le8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lt8/w$b;->p()LD8/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p()LD8/a;
    .locals 1

    .line 1
    new-instance v0, LD8/a;

    .line 2
    .line 3
    invoke-direct {v0}, LD8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
