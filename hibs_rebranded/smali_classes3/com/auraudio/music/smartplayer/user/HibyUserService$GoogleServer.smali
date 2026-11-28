.class public interface abstract Lcom/auraudio/music/smartplayer/user/HibyUserService$GoogleServer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/user/HibyUserService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "GoogleServer"
.end annotation


# static fields
.field public static final ERR_ACTIVATE_MQA_FAIL:I = -0x12

.field public static final ERR_CHECK_SIGN_FAIL:I = -0x16

.field public static final ERR_EMAIL_FORMAT:I = -0x2

.field public static final ERR_EMAIL_NULL:I = -0x1

.field public static final ERR_GOOGLE_TOKEN_NOT_EXIST:I = -0x11

.field public static final ERR_MQA_EXIST:I = -0x10

.field public static final ERR_ORDER_EMAIL_NOT_MATCH:I = -0xf

.field public static final ERR_ORDER_EXIST:I = -0xa

.field public static final ERR_ORDER_ID_NOT_FOUND:I = -0xe

.field public static final ERR_ORDER_ID_NOT_MATCH:I = -0xc

.field public static final ERR_ORDER_ID_NULL:I = -0x7

.field public static final ERR_ORDER_NOT_PAY:I = -0x14

.field public static final ERR_ORDER_PURCHASE_TIME_NOT_MATCH:I = -0xd

.field public static final ERR_ORDER_TOKEN_NULL:I = -0x8

.field public static final ERR_ORDER_WIHH_SERVER_SCENE_NOT_MATCH:I = -0x13

.field public static final ERR_PARAMS_FORMAT_ERROR:I = -0x6

.field public static final ERR_PARAMS_IS_NULL:I = -0x5

.field public static final ERR_REQUEST_ERROR:I = -0x9

.field public static final ERR_RESULT_DO_ERROR:I = -0xb

.field public static final ERR_SERVER_ERROR:I = -0x64

.field public static final ERR_SIGN_ERR:I = -0x15

.field public static final ERR_USER_MQA_FAIL:I = -0x3

.field public static final ERR_USER_NOT_EXIST:I = -0x4

.field public static final SUCCESS:I = 0x0

.field public static final isUserTestServer:Z = false


# virtual methods
.method public abstract googleOrderCheck(Lokhttp3/RequestBody;)Lja/B;
    .param p1    # Lokhttp3/RequestBody;
        .annotation runtime Lretrofit2/http/Body;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            ")",
            "Lja/B<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/Headers;
        value = {
            "Content-Type: application/json"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "app/googleOrder/checkOrder"
    .end annotation
.end method
