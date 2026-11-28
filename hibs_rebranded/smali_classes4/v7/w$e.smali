.class public Lv7/w$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public a:Lr7/A;

.field public b:J

.field public final synthetic c:Lv7/w;


# direct methods
.method public constructor <init>(Lv7/w;Lr7/A;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lv7/w$e;->c:Lv7/w;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lv7/w$e;->b:J

    .line 11
    .line 12
    iput-object p2, p0, Lv7/w$e;->a:Lr7/A;

    .line 13
    .line 14
    return-void
.end method
