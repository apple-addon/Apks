.class public Lv7/w$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public a:I

.field public b:LD7/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD7/b<",
            "Lv7/g$a;",
            ">;"
        }
    .end annotation
.end field

.field public c:LD7/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD7/b<",
            "Lv7/w$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LD7/b;

    .line 5
    .line 6
    invoke-direct {v0}, LD7/b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lv7/w$d;->b:LD7/b;

    .line 10
    .line 11
    new-instance v0, LD7/b;

    .line 12
    .line 13
    invoke-direct {v0}, LD7/b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lv7/w$d;->c:LD7/b;

    .line 17
    .line 18
    return-void
.end method
