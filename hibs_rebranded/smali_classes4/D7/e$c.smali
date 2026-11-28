.class public LD7/e$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final a:J

.field public final synthetic b:LD7/e;


# direct methods
.method public constructor <init>(LD7/e;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/e$c;->b:LD7/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iput-wide p1, p0, LD7/e$c;->a:J

    .line 11
    .line 12
    return-void
.end method
