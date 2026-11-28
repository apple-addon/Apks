.class public Lw4/e$v1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv4/i$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw4/e;->Y0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lv4/a;)Lb9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv4/a;

.field public final synthetic b:Lw4/e;


# direct methods
.method public constructor <init>(Lw4/e;Lv4/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw4/e$v1;->b:Lw4/e;

    .line 2
    .line 3
    iput-object p2, p0, Lw4/e$v1;->a:Lv4/a;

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
    iget-object v0, p0, Lw4/e$v1;->a:Lv4/a;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move-wide v3, p3

    .line 5
    move v5, p5

    .line 6
    invoke-interface/range {v0 .. v5}, Lv4/a;->a(JJZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
