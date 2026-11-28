.class public Lr4/A$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq4/l$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr4/A;->c(Ljava/lang/String;Ljava/lang/Boolean;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Lcom/auraudio/eby/io/swagger/client/model/ProvidersMetadataRefreshMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Lq4/a;)Lb9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq4/a;

.field public final synthetic b:Lr4/A;


# direct methods
.method public constructor <init>(Lr4/A;Lq4/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr4/A$b;->b:Lr4/A;

    .line 2
    .line 3
    iput-object p2, p0, Lr4/A$b;->a:Lq4/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public update(JJZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lr4/A$b;->a:Lq4/a;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move v5, p5

    .line 6
    invoke-interface/range {v0 .. v5}, Lq4/a;->a(JJZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
