.class public Lb4/b$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb4/b;


# direct methods
.method public constructor <init>(Lb4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/b$d;->a:Lb4/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lb4/b$d;->a:Lb4/b;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lb4/b;->a(Lb4/b;J)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lb4/b$d;->a:Lb4/b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, Lb4/b;->b(Lb4/b;Z)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
