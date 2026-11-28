.class public Lr7/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/a;->S(Ljava/lang/String;ILjava/nio/ByteBuffer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Ljava/nio/ByteBuffer;

.field public final synthetic d:Lr7/a;


# direct methods
.method public constructor <init>(Lr7/a;Ljava/lang/String;ILjava/nio/ByteBuffer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/a$a;->d:Lr7/a;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/a$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lr7/a$a;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Lr7/a$a;->c:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr7/a$a;->d:Lr7/a;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/a$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lr7/a$a;->b:I

    .line 6
    .line 7
    iget-object v3, p0, Lr7/a$a;->c:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, v3}, Lr7/a;->S(Ljava/lang/String;ILjava/nio/ByteBuffer;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
