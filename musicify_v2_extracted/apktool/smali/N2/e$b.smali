.class public final LN2/e$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Landroidx/datastore/preferences/protobuf/J;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/datastore/preferences/protobuf/J<",
            "Ljava/lang/String;",
            "LN2/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Landroidx/datastore/preferences/protobuf/q0;->STRING:Landroidx/datastore/preferences/protobuf/q0;

    .line 2
    .line 3
    sget-object v1, Landroidx/datastore/preferences/protobuf/q0;->MESSAGE:Landroidx/datastore/preferences/protobuf/q0;

    .line 4
    .line 5
    invoke-static {}, LN2/g;->y()LN2/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Landroidx/datastore/preferences/protobuf/J;

    .line 10
    .line 11
    invoke-direct {v3, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/J;-><init>(Landroidx/datastore/preferences/protobuf/q0;Landroidx/datastore/preferences/protobuf/q0;LN2/g;)V

    .line 12
    .line 13
    .line 14
    sput-object v3, LN2/e$b;->a:Landroidx/datastore/preferences/protobuf/J;

    .line 15
    .line 16
    return-void
.end method
