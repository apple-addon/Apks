.class public LV7/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:LT7/e;

.field public final b:LV7/a$a;


# direct methods
.method public constructor <init>(LT7/e;LV7/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV7/a$b;->a:LT7/e;

    .line 5
    .line 6
    iput-object p2, p0, LV7/a$b;->b:LV7/a$a;

    .line 7
    .line 8
    return-void
.end method
