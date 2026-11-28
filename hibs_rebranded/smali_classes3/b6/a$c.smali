.class public Lb6/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb6/a;->standardSubscribe(Lja/B;Lja/J;Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/google/gson/JsonObject;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc6/a;

.field public final synthetic b:Lb6/a;


# direct methods
.method public constructor <init>(Lb6/a;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb6/a$c;->b:Lb6/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb6/a$c;->a:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/google/gson/JsonObject;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a$c;->b:Lb6/a;

    .line 2
    .line 3
    iget-object v1, p0, Lb6/a$c;->a:Lc6/a;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lb6/a;->b(Lb6/a;Lcom/google/gson/JsonObject;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/gson/JsonObject;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb6/a$c;->a(Lcom/google/gson/JsonObject;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
