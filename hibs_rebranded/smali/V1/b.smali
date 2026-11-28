.class public LV1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV1/a;


# static fields
.field public static a:LV1/a;

.field public static b:LP1/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;)LV1/a;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    sget-object v0, LV1/b;->a:LV1/a;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-static {p0, p1}, LP1/d;->a(Landroid/content/Context;Ljava/lang/String;)LP1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sput-object p0, LV1/b;->b:LP1/a;

    .line 14
    .line 15
    new-instance p0, LV1/b;

    .line 16
    .line 17
    invoke-direct {p0}, LV1/b;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object p0, LV1/b;->a:LV1/a;

    .line 21
    .line 22
    :cond_1
    sget-object p0, LV1/b;->a:LV1/a;

    .line 23
    .line 24
    return-object p0
.end method


# virtual methods
.method public a(LT1/d;)LT1/c;
    .locals 1

    .line 1
    invoke-static {p1}, LT1/b;->b(LT1/d;)Lcom/alipay/tscenter/biz/rpc/report/general/model/DataReportRequest;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, LV1/b;->b:LP1/a;

    .line 6
    .line 7
    invoke-interface {v0, p1}, LP1/a;->a(Lcom/alipay/tscenter/biz/rpc/report/general/model/DataReportRequest;)Lcom/alipay/tscenter/biz/rpc/report/general/model/DataReportResult;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, LT1/b;->a(Lcom/alipay/tscenter/biz/rpc/report/general/model/DataReportResult;)LT1/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public logCollect(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, LV1/b;->b:LP1/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LP1/a;->logCollect(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
