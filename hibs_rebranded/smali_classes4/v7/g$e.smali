.class public Lv7/g$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public a:LD7/q;

.field public b:Lv7/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LD7/q;

    .line 5
    .line 6
    invoke-direct {v0}, LD7/q;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lv7/g$e;->a:LD7/q;

    .line 10
    .line 11
    return-void
.end method
