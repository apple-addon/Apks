.class public final synthetic Lv7/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# instance fields
.field public final synthetic a:Lv7/w;

.field public final synthetic b:Lv7/g$a;

.field public final synthetic c:Landroid/net/Uri;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lv7/w;Lv7/g$a;Landroid/net/Uri;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/u;->a:Lv7/w;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/u;->b:Lv7/g$a;

    .line 7
    .line 8
    iput-object p3, p0, Lv7/u;->c:Landroid/net/Uri;

    .line 9
    .line 10
    iput p4, p0, Lv7/u;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lv7/u;->a:Lv7/w;

    .line 2
    .line 3
    iget-object v1, p0, Lv7/u;->b:Lv7/g$a;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/u;->c:Landroid/net/Uri;

    .line 6
    .line 7
    iget v3, p0, Lv7/u;->d:I

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    check-cast v5, Lr7/A;

    .line 11
    .line 12
    move-object v4, p1

    .line 13
    invoke-static/range {v0 .. v5}, Lv7/w;->j(Lv7/w;Lv7/g$a;Landroid/net/Uri;ILjava/lang/Exception;Lr7/A;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
