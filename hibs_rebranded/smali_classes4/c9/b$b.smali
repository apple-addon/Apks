.class public Lc9/b$b;
.super Lc9/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc9/b;->S0()Lokio/BufferedSink;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# static fields
.field public static final synthetic c:Z


# instance fields
.field public final synthetic b:Lc9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lc9/b;Lokio/Sink;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc9/b$b;->b:Lc9/b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lc9/c;-><init>(Lokio/Sink;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/io/IOException;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lc9/b$b;->b:Lc9/b;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lc9/b;->J(Lc9/b;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method
