.class public final Lv7/E$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/E$a;->P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/E$a;

.field public final synthetic b:Ljava/lang/Exception;


# direct methods
.method public constructor <init>(Lv7/E$a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/E$a$a;->a:Lv7/E$a;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/E$a$a;->b:Ljava/lang/Exception;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/E$a$a;->a:Lv7/E$a;

    .line 2
    .line 3
    iget-object v1, p0, Lv7/E$a$a;->b:Ljava/lang/Exception;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lv7/E$a;->O(Lv7/E$a;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
