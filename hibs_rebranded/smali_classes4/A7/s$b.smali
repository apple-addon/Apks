.class public LA7/s$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA7/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/io/InputStream;

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/io/InputStream;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LA7/s$b;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LA7/s$b;->b:Ljava/io/InputStream;

    .line 7
    .line 8
    iput-object p3, p0, LA7/s$b;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method
