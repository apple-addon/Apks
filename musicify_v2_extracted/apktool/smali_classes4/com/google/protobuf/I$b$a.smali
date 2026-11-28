.class public final Lcom/google/protobuf/I$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/I$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/google/protobuf/I$b;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/I$b$a;->a:Lcom/google/protobuf/I$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$b$a;->a:Lcom/google/protobuf/I$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
