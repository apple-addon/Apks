.class public final LT6/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT6/a$a;
    }
.end annotation


# static fields
.field public static final synthetic e:I


# instance fields
.field public final a:LU6/a;

.field public final b:Ljava/text/SimpleDateFormat;

.field public final c:Ljava/util/Date;

.field public final d:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "line.separator"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(LT6/a$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LT6/a$a;->a:Ljava/util/Date;

    .line 5
    .line 6
    iput-object v0, p0, LT6/a;->c:Ljava/util/Date;

    .line 7
    .line 8
    iget-object v0, p1, LT6/a$a;->b:Ljava/text/SimpleDateFormat;

    .line 9
    .line 10
    iput-object v0, p0, LT6/a;->b:Ljava/text/SimpleDateFormat;

    .line 11
    .line 12
    iget-object v0, p1, LT6/a$a;->c:LU6/a;

    .line 13
    .line 14
    iput-object v0, p0, LT6/a;->a:LU6/a;

    .line 15
    .line 16
    iget-object p1, p1, LT6/a$a;->d:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p1, p0, LT6/a;->d:Landroid/content/Context;

    .line 19
    .line 20
    return-void
.end method
