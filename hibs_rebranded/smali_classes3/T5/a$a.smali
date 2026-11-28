.class public LT5/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR5/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT5/a;->a(Ljava/io/File;Lokhttp3/MediaType;Ljava/lang/String;LT5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LT5/b;

.field public final synthetic b:LT5/a;


# direct methods
.method public constructor <init>(LT5/a;LT5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT5/a$a;->b:LT5/a;

    .line 2
    .line 3
    iput-object p2, p0, LT5/a$a;->a:LT5/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onProgress(JJ)V
    .locals 1

    .line 1
    iget-object v0, p0, LT5/a$a;->a:LT5/b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, LT5/b;->a(JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
