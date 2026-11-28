.class public final LVb/g$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LVb/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:LVb/b;

.field public b:LVb/g;

.field public c:J


# direct methods
.method public constructor <init>(LVb/b;LVb/g;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/g$a;->a:LVb/b;

    .line 5
    .line 6
    iput-object p2, p0, LVb/g$a;->b:LVb/g;

    .line 7
    .line 8
    iput-wide p3, p0, LVb/g$a;->c:J

    .line 9
    .line 10
    return-void
.end method
