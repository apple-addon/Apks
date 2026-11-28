.class public final Lcom/apple/android/music/settings2/model/SettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/SettingsViewModel$j;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0019\u0008\u0007\u0018\u0000 \u00a4\u00012\u00020\u0001:\u0002\u00a5\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u00b3\u0003\u0010+\u001a\u0008\u0012\u0004\u0012\u00020*0)2\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000e\u0008\u0002\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000e\u0008\u0002\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000e\u0008\u0002\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0014\u0008\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00112 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u00112\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0014\u0008\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u000e\u0008\u0002\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000e\u0008\u0002\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0014\u0008\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0014\u0008\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u00062\u0008\u0008\u0002\u0010 \u001a\u00020\u00062\u0008\u0008\u0002\u0010!\u001a\u00020\u00062\u0008\u0008\u0002\u0010\"\u001a\u00020\u00142\u0008\u0008\u0002\u0010#\u001a\u00020\u00062\u0008\u0008\u0002\u0010$\u001a\u00020\u00062\u0008\u0008\u0002\u0010%\u001a\u00020\u00062\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00062\u0008\u0008\u0002\u0010(\u001a\u00020\u0006\u00a2\u0006\u0004\u0008+\u0010,J\u0013\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0-\u00a2\u0006\u0004\u0008/\u00100J\u0013\u00101\u001a\u0008\u0012\u0004\u0012\u00020.0-\u00a2\u0006\u0004\u00081\u00100J\u0013\u00102\u001a\u0008\u0012\u0004\u0012\u00020.0-\u00a2\u0006\u0004\u00082\u00100J\u0013\u00103\u001a\u0008\u0012\u0004\u0012\u00020.0-\u00a2\u0006\u0004\u00083\u00100J\u0013\u00104\u001a\u0008\u0012\u0004\u0012\u00020.0-\u00a2\u0006\u0004\u00084\u00100J\r\u00105\u001a\u00020\t\u00a2\u0006\u0004\u00085\u00106J\u0015\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0006\u00a2\u0006\u0004\u00088\u00109J\r\u0010:\u001a\u00020\t\u00a2\u0006\u0004\u0008:\u00106J\r\u0010;\u001a\u00020\t\u00a2\u0006\u0004\u0008;\u00106J\u0017\u0010>\u001a\u00020*2\u0006\u0010=\u001a\u00020<H\u0002\u00a2\u0006\u0004\u0008>\u0010?J+\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0011H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ#\u0010E\u001a\u00020B2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0011H\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\u001d\u0010G\u001a\u00020B2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0002\u00a2\u0006\u0004\u0008G\u0010HJM\u0010I\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00112\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0002\u00a2\u0006\u0004\u0008I\u0010JJ\'\u0010L\u001a\u00020B2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0008\u0008\u0002\u0010K\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008L\u0010MJE\u0010N\u001a\u00020B2 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\t0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0011H\u0002\u00a2\u0006\u0004\u0008N\u0010OJ\u000f\u0010P\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008P\u0010QJ5\u0010R\u001a\u00020B2\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008R\u0010SJQ\u0010T\u001a\u00020B2\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008T\u0010UJa\u0010V\u001a\u00020B2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008V\u0010WJ\u001d\u0010X\u001a\u00020B2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0002\u00a2\u0006\u0004\u0008X\u0010HJ+\u0010Z\u001a\u00020B2\u0006\u0010A\u001a\u00020@2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0011H\u0002\u00a2\u0006\u0004\u0008Z\u0010DJ\u001f\u0010[\u001a\u00020B2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008^\u0010_J\u000f\u0010`\u001a\u00020BH\u0002\u00a2\u0006\u0004\u0008`\u0010aJ=\u0010f\u001a\u00020\u00142\u000c\u0010b\u001a\u0008\u0012\u0004\u0012\u00020.0-2\u0008\u0010A\u001a\u0004\u0018\u00010@2\u000c\u0010d\u001a\u0008\u0012\u0004\u0012\u00020\u00180c2\u0006\u0010e\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008f\u0010gJ\u000f\u0010h\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008h\u0010iJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008j\u00109J\u0017\u0010k\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008k\u00109J\u0017\u0010l\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008l\u00109J\u0010\u0010m\u001a\u00020\tH\u0082@\u00a2\u0006\u0004\u0008m\u0010nJ\u000f\u0010o\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008o\u0010iJ\u0017\u0010p\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008p\u00109J\u000f\u0010q\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008q\u0010iJ\u000f\u0010r\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008r\u0010iJ\u0017\u0010s\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008s\u00109J\u0017\u0010v\u001a\u00020\t2\u0006\u0010u\u001a\u00020tH\u0002\u00a2\u0006\u0004\u0008v\u0010wJ\u0017\u0010y\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008y\u0010zJ\u000f\u0010{\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008{\u0010QR\u0018\u0010}\u001a\u00020|8\u0006\u00a2\u0006\r\n\u0004\u0008}\u0010~\u001a\u0005\u0008\u007f\u0010\u0080\u0001R\u001e\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\u001e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0084\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001R#\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0087\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u0088\u0001\u0010\u0089\u0001\u001a\u0006\u0008\u008a\u0001\u0010\u008b\u0001R \u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008c\u0001\u0010\u0083\u0001R%\u0010\u008e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010@0\u008d\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u008e\u0001\u0010\u008f\u0001\u001a\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0001\u0010\u0083\u0001R \u0010(\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008(\u0010\u008f\u0001\u001a\u0005\u0008(\u0010\u0091\u0001R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0001\u0010\u0083\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0083\u0001R!\u0010\u001e\u001a\t\u0012\u0004\u0012\u00020\u00140\u008d\u00018\u0006\u00a2\u0006\u000f\n\u0005\u0008\u001e\u0010\u008f\u0001\u001a\u0006\u0008\u0095\u0001\u0010\u0091\u0001R\u001e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0096\u0001\u0010\u0083\u0001R!\u0010\"\u001a\t\u0012\u0004\u0012\u00020\u00140\u008d\u00018\u0006\u00a2\u0006\u000f\n\u0005\u0008\"\u0010\u008f\u0001\u001a\u0006\u0008\u0097\u0001\u0010\u0091\u0001R\u001e\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0083\u0001R \u0010\u001f\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008\u001f\u0010\u008f\u0001\u001a\u0005\u0008\u001f\u0010\u0091\u0001R\u001e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0099\u0001\u0010\u0083\u0001R \u0010 \u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008 \u0010\u008f\u0001\u001a\u0005\u0008 \u0010\u0091\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u0083\u0001R#\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009b\u0001\u0010\u008f\u0001\u001a\u0006\u0008\u009b\u0001\u0010\u0091\u0001R\u001e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u0083\u0001R \u0010!\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008!\u0010\u008f\u0001\u001a\u0005\u0008!\u0010\u0091\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0001\u0010\u0083\u0001R \u0010#\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008#\u0010\u008f\u0001\u001a\u0005\u0008#\u0010\u0091\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009e\u0001\u0010\u0083\u0001R \u0010$\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008$\u0010\u008f\u0001\u001a\u0005\u0008$\u0010\u0091\u0001R\u001e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u0083\u0001R \u0010%\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008%\u0010\u008f\u0001\u001a\u0005\u0008%\u0010\u0091\u0001R\u001e\u0010\u00a0\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a0\u0001\u0010\u0083\u0001R \u0010&\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008&\u0010\u008f\u0001\u001a\u0005\u0008&\u0010\u0091\u0001R\u001e\u0010\u00a1\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0001\u0010\u0083\u0001R \u0010\'\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008\'\u0010\u008f\u0001\u001a\u0005\u0008\'\u0010\u0091\u0001R\u001e\u0010=\u001a\u000b \u00a2\u0001*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008=\u0010\u00a3\u0001\u00a8\u0006\u00a6\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/SettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "isOnline",
        "Lkotlin/Function0;",
        "",
        "onAudioQualityClicked",
        "onCrossFadeClick",
        "onEqualizerClick",
        "onDownloadedMusicClick",
        "onDownloadLocationClick",
        "onUpdateImagesClick",
        "onCellularDataClick",
        "Lkotlin/Function1;",
        "onRestrictionClicked",
        "Lkotlin/Function3;",
        "",
        "onWebLinkClicked",
        "onExternalLinkClicked",
        "onDiagnosticsPrivacyClick",
        "",
        "onThemeSelectionClicked",
        "onTransferMusicPreferenceClicked",
        "onMotionClick",
        "onLyricsSelectionClick",
        "onPlaybackCacheClicked",
        "crossFadeSummary",
        "isSpatialAudioAvailable",
        "isSpatialAudioEnabled",
        "isSpatialAudioDownloadEnabled",
        "downloadLocationSummary",
        "isListeningHistoryEnabled",
        "isPinsDownloadEnabled",
        "isPinsDownloadRowEnabled",
        "isAddFavoritesToLibraryEnabled",
        "isAddPlaylistSongsToLibraryEnabled",
        "isMediaLibraryReady",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZ)Ljava/util/List;",
        "",
        "LSa/Q;",
        "getThemeOptions",
        "()[LSa/Q;",
        "getLyricsOptions",
        "getDownloadCellularOptions",
        "getDownloadWifiOptions",
        "getPlaybackCacheOptions",
        "signIn",
        "()V",
        "isStarted",
        "notifyLifecycleStarted",
        "(Z)V",
        "confirmSpatialAudioEnabled",
        "dismissSpatialAudioConfirm",
        "Landroid/content/pm/PackageInfo;",
        "packageInfo",
        "getVersionPreference",
        "(Landroid/content/pm/PackageInfo;)Lcom/apple/android/music/settings2/model/b;",
        "LO2/e;",
        "preferences",
        "Lcom/apple/android/music/settings2/model/b$a;",
        "getAppearanceThemePreferencesCategory",
        "(LO2/e;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;",
        "getContentRestrictionsCategory",
        "(Loi/l;)Lcom/apple/android/music/settings2/model/b$a;",
        "getPrivacyCategory",
        "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "getDisplayOptionsCategory",
        "(LO2/e;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "showDebugSettings",
        "getDiagnosticsCategory",
        "(Loi/a;Z)Lcom/apple/android/music/settings2/model/b$a;",
        "getAboutCategory",
        "(Loi/q;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;",
        "getTermsAndConditionsLink",
        "()Ljava/lang/String;",
        "getLibraryCategory",
        "(Loi/a;ZZZ)Lcom/apple/android/music/settings2/model/b$a;",
        "getAudioCategory",
        "(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZ)Lcom/apple/android/music/settings2/model/b$a;",
        "getDownloadsCategory",
        "(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZZZ)Lcom/apple/android/music/settings2/model/b$a;",
        "getDataCategory",
        "onClick",
        "getStreamingCacheCategory",
        "getPlaybackHistoryCategory",
        "(ZZ)Lcom/apple/android/music/settings2/model/b$a;",
        "isEnabled",
        "listeningHistorySummary",
        "(Z)Ljava/lang/String;",
        "getSignedOutAccountPreference",
        "()Lcom/apple/android/music/settings2/model/b$a;",
        "options",
        "LO2/e$a;",
        "preference",
        "defaultValue",
        "getDisplayValueForOptions",
        "([LSa/Q;LO2/e;LO2/e$a;I)Ljava/lang/String;",
        "readListeningHistoryEnabled",
        "()Z",
        "setListeningHistoryEnabled",
        "setAddFavoritesToLibraryEnabled",
        "setAddPlaylistSongsToLibraryEnabled",
        "refreshPinsDownloadRowEnabled",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "readPinsDownloadEnabled",
        "setPinsDownloadEnabled",
        "readSpatialAudioAvailable",
        "readSpatialAudioEnabled",
        "onSpatialAudioToggled",
        "Lcom/apple/android/music/playback/model/DolbyAtmosState;",
        "state",
        "setSpatialAudioState",
        "(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V",
        "storedLocation",
        "downloadLocationDisplayName",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "readCrossFadeSummary",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "isLifecycleStarted",
        "LQj/j0;",
        "LPj/h;",
        "_signInFinished",
        "LPj/h;",
        "LQj/g;",
        "signInFinished",
        "LQj/g;",
        "getSignInFinished",
        "()LQj/g;",
        "_preferencesStateFlow",
        "LQj/x0;",
        "preferencesStateFlow",
        "LQj/x0;",
        "getPreferencesStateFlow",
        "()LQj/x0;",
        "_isMediaLibraryReady",
        "isLoggedIn",
        "_crossFadeSummary",
        "getCrossFadeSummary",
        "_downloadLocationSummary",
        "getDownloadLocationSummary",
        "_isSpatialAudioAvailable",
        "_isSpatialAudioEnabled",
        "_isSpatialAudioConfirmShown",
        "isSpatialAudioConfirmShown",
        "_isSpatialAudioDownloadEnabled",
        "_isListeningHistoryEnabled",
        "_isPinsDownloadEnabled",
        "_isPinsDownloadRowEnabled",
        "_isAddFavoritesToLibraryEnabled",
        "_isAddPlaylistSongsToLibraryEnabled",
        "kotlin.jvm.PlatformType",
        "Landroid/content/pm/PackageInfo;",
        "Companion",
        "j",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/settings2/model/SettingsViewModel$j;

.field private static final TAG:Ljava/lang/String; = "SettingsViewModel"


# instance fields
.field private final _crossFadeSummary:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _downloadLocationSummary:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _isAddFavoritesToLibraryEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isAddPlaylistSongsToLibraryEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isListeningHistoryEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isMediaLibraryReady:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isPinsDownloadEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isPinsDownloadRowEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isSpatialAudioAvailable:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isSpatialAudioConfirmShown:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isSpatialAudioDownloadEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isSpatialAudioEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _preferencesStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final _signInFinished:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final crossFadeSummary:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final downloadLocationSummary:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final isAddFavoritesToLibraryEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isAddPlaylistSongsToLibraryEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isLifecycleStarted:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isListeningHistoryEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isLoggedIn:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isMediaLibraryReady:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isPinsDownloadEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isPinsDownloadRowEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isSpatialAudioAvailable:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isSpatialAudioConfirmShown:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isSpatialAudioDownloadEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isSpatialAudioEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final packageInfo:Landroid/content/pm/PackageInfo;

.field private final preferencesStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final settingsManager:Lja/E0;

.field private final signInFinished:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$j;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/SettingsViewModel$j;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 5

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isLifecycleStarted:LQj/j0;

    .line 24
    .line 25
    const/4 v0, -0x2

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x6

    .line 28
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_signInFinished:LPj/h;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->signInFinished:LQj/g;

    .line 39
    .line 40
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 51
    .line 52
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iput-object v2, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 59
    .line 60
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isMediaLibraryReady:LQj/x0;

    .line 65
    .line 66
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v3}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-interface {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isLoggedIn:LQj/j0;

    .line 87
    .line 88
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readCrossFadeSummary()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_crossFadeSummary:LQj/j0;

    .line 97
    .line 98
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->crossFadeSummary:LQj/x0;

    .line 103
    .line 104
    const-string v3, ""

    .line 105
    .line 106
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_downloadLocationSummary:LQj/j0;

    .line 111
    .line 112
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->downloadLocationSummary:LQj/x0;

    .line 117
    .line 118
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readSpatialAudioAvailable()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioAvailable:LQj/j0;

    .line 131
    .line 132
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioAvailable:LQj/x0;

    .line 137
    .line 138
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readSpatialAudioEnabled()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioEnabled:LQj/j0;

    .line 151
    .line 152
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioEnabled:LQj/x0;

    .line 157
    .line 158
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioConfirmShown:LQj/j0;

    .line 163
    .line 164
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioConfirmShown:LQj/x0;

    .line 169
    .line 170
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioDownloadEnabled:LQj/j0;

    .line 175
    .line 176
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioDownloadEnabled:LQj/x0;

    .line 181
    .line 182
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readListeningHistoryEnabled()Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isListeningHistoryEnabled:LQj/j0;

    .line 195
    .line 196
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isListeningHistoryEnabled:LQj/x0;

    .line 201
    .line 202
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readPinsDownloadEnabled()Z

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadEnabled:LQj/j0;

    .line 215
    .line 216
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isPinsDownloadEnabled:LQj/x0;

    .line 221
    .line 222
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadRowEnabled:LQj/j0;

    .line 227
    .line 228
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isPinsDownloadRowEnabled:LQj/x0;

    .line 233
    .line 234
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddFavoritesToLibraryEnabled:LQj/j0;

    .line 239
    .line 240
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    iput-object v3, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isAddFavoritesToLibraryEnabled:LQj/x0;

    .line 245
    .line 246
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddPlaylistSongsToLibraryEnabled:LQj/j0;

    .line 251
    .line 252
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isAddPlaylistSongsToLibraryEnabled:LQj/x0;

    .line 257
    .line 258
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    new-instance v3, Lcom/apple/android/music/settings2/model/SettingsViewModel$a;

    .line 263
    .line 264
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 265
    .line 266
    .line 267
    const/4 v4, 0x3

    .line 268
    invoke-static {v0, v1, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 269
    .line 270
    .line 271
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    new-instance v3, Lcom/apple/android/music/settings2/model/SettingsViewModel$b;

    .line 276
    .line 277
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$b;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v0, v1, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 281
    .line 282
    .line 283
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    new-instance v3, Lcom/apple/android/music/settings2/model/SettingsViewModel$c;

    .line 288
    .line 289
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$c;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 290
    .line 291
    .line 292
    invoke-static {v0, v1, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 293
    .line 294
    .line 295
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    new-instance v3, Lcom/apple/android/music/settings2/model/SettingsViewModel$d;

    .line 300
    .line 301
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$d;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 302
    .line 303
    .line 304
    invoke-static {v0, v1, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 305
    .line 306
    .line 307
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    if-eqz v0, :cond_1

    .line 312
    .line 313
    move-object v3, v0

    .line 314
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 315
    .line 316
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    if-eqz v3, :cond_0

    .line 321
    .line 322
    invoke-virtual {v2, v1, p1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    goto :goto_0

    .line 326
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    new-instance v2, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;

    .line 331
    .line 332
    invoke-direct {v2, v0, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$e;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 333
    .line 334
    .line 335
    invoke-static {p1, v1, v1, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 336
    .line 337
    .line 338
    :cond_1
    :goto_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$f;

    .line 343
    .line 344
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 345
    .line 346
    .line 347
    invoke-static {p1, v1, v1, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 348
    .line 349
    .line 350
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$g;

    .line 355
    .line 356
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$g;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 357
    .line 358
    .line 359
    invoke-static {p1, v1, v1, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 360
    .line 361
    .line 362
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$h;

    .line 367
    .line 368
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$h;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 369
    .line 370
    .line 371
    invoke-static {p1, v1, v1, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 372
    .line 373
    .line 374
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 375
    .line 376
    .line 377
    move-result-object p1

    .line 378
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$i;

    .line 379
    .line 380
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$i;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 381
    .line 382
    .line 383
    invoke-static {p1, v1, v1, v0, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 384
    .line 385
    .line 386
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 387
    .line 388
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    const/4 v1, 0x0

    .line 405
    invoke-virtual {p1, v0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->packageInfo:Landroid/content/pm/PackageInfo;

    .line 410
    .line 411
    return-void
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAppearanceThemePreferencesCategory$lambda$12()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$downloadLocationDisplayName(Lcom/apple/android/music/settings2/model/SettingsViewModel;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->downloadLocationDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_downloadLocationSummary$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_downloadLocationSummary:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_isAddFavoritesToLibraryEnabled$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddFavoritesToLibraryEnabled:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_isAddPlaylistSongsToLibraryEnabled$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddPlaylistSongsToLibraryEnabled:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_isMediaLibraryReady$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_isSpatialAudioDownloadEnabled$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioDownloadEnabled:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_preferencesStateFlow$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_signInFinished$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_signInFinished:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isLifecycleStarted$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isLifecycleStarted:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isLoggedIn$p(Lcom/apple/android/music/settings2/model/SettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isLoggedIn:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$onSpatialAudioToggled(Lcom/apple/android/music/settings2/model/SettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->onSpatialAudioToggled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$refreshPinsDownloadRowEnabled(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->refreshPinsDownloadRowEnabled(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setAddFavoritesToLibraryEnabled(Lcom/apple/android/music/settings2/model/SettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->setAddFavoritesToLibraryEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setAddPlaylistSongsToLibraryEnabled(Lcom/apple/android/music/settings2/model/SettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->setAddPlaylistSongsToLibraryEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setListeningHistoryEnabled(Lcom/apple/android/music/settings2/model/SettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->setListeningHistoryEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setPinsDownloadEnabled(Lcom/apple/android/music/settings2/model/SettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->setPinsDownloadEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$2()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$9()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDisplayOptionsCategory$lambda$15(Loi/l;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final downloadLocationDisplayName(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const v0, 0x7f03000f

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "getStringArray(...)"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, p1}, Lbi/n;->Y([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const v0, 0x7f03000e

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    if-nez p0, :cond_0

    .line 46
    .line 47
    const-string p0, ""

    .line 48
    .line 49
    :cond_0
    return-object p0
.end method

.method public static synthetic e()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$1()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f(I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$7(I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getLibraryCategory$lambda$23(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getAboutCategory(Loi/q;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/q<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Lcom/apple/android/music/settings2/model/b$a;

    .line 6
    .line 7
    const v3, 0x7f14010c

    .line 8
    .line 9
    .line 10
    const-string v4, "getString(...)"

    .line 11
    .line 12
    invoke-static {v0, v3, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const v5, 0x7f14063b

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v5, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    new-instance v6, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 24
    .line 25
    new-instance v12, LSa/Y;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-direct {v12, v1, v0, v5}, LSa/Y;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    const/16 v13, 0x17e

    .line 36
    .line 37
    invoke-direct/range {v6 .. v13}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 38
    .line 39
    .line 40
    const v5, 0x7f140b1b

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v5, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    new-instance v7, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 48
    .line 49
    new-instance v13, LSa/Z;

    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-direct {v13, v1, v0, v5}, LSa/Z;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v9, 0x0

    .line 57
    const/4 v10, 0x0

    .line 58
    const/16 v14, 0x17e

    .line 59
    .line 60
    invoke-direct/range {v7 .. v14}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 61
    .line 62
    .line 63
    const v5, 0x7f14015f

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v5, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    new-instance v8, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 71
    .line 72
    new-instance v14, LSa/a0;

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-direct {v14, v1, v5, v0}, LSa/a0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 v13, 0x0

    .line 79
    const/4 v10, 0x0

    .line 80
    const/4 v11, 0x0

    .line 81
    const/16 v15, 0x17e

    .line 82
    .line 83
    invoke-direct/range {v8 .. v15}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 84
    .line 85
    .line 86
    const v5, 0x7f14055f

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v5, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    new-instance v9, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 94
    .line 95
    new-instance v15, LSa/b0;

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    invoke-direct {v15, v1, v5, v0}, LSa/b0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    const/4 v14, 0x0

    .line 102
    const/4 v11, 0x0

    .line 103
    const/4 v12, 0x0

    .line 104
    const/16 v16, 0x17e

    .line 105
    .line 106
    invoke-direct/range {v9 .. v16}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 107
    .line 108
    .line 109
    const v1, 0x7f14058f

    .line 110
    .line 111
    .line 112
    invoke-static {v0, v1, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 117
    .line 118
    new-instance v1, LSa/c0;

    .line 119
    .line 120
    const/4 v4, 0x0

    .line 121
    move-object/from16 v5, p2

    .line 122
    .line 123
    invoke-direct {v1, v5, v4, v0}, LSa/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    const/4 v15, 0x0

    .line 127
    const/4 v12, 0x0

    .line 128
    const/4 v13, 0x0

    .line 129
    const/16 v17, 0xfe

    .line 130
    .line 131
    move-object/from16 v16, v1

    .line 132
    .line 133
    invoke-direct/range {v10 .. v17}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 134
    .line 135
    .line 136
    filled-new-array {v6, v7, v8, v9, v10}, [Lcom/apple/android/music/settings2/model/b$b$b;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const/16 v1, 0x3a

    .line 145
    .line 146
    const/4 v4, 0x0

    .line 147
    invoke-direct {v2, v3, v0, v4, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 148
    .line 149
    .line 150
    return-object v2
.end method

.method private static final getAboutCategory$lambda$18(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 3

    .line 1
    const v0, 0x7f14076b

    .line 2
    .line 3
    .line 4
    const-string v1, "getString(...)"

    .line 5
    .line 6
    invoke-static {p1, v0, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v2, 0x7f140823

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v2, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-interface {p0, v0, p1, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method

.method private static final getAboutCategory$lambda$19(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 2

    .line 1
    const v0, 0x7f140b1b

    .line 2
    .line 3
    .line 4
    const-string v1, "getString(...)"

    .line 5
    .line 6
    invoke-static {p1, v0, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getTermsAndConditionsLink()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p0, v0, p1, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method private static final getAboutCategory$lambda$20(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 3

    .line 1
    const v0, 0x7f14015f

    .line 2
    .line 3
    .line 4
    const-string v1, "getString(...)"

    .line 5
    .line 6
    invoke-static {p1, v0, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v2, 0x7f140939

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v2, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-interface {p0, v0, p1, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method

.method private static final getAboutCategory$lambda$21(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 3

    .line 1
    const v0, 0x7f14055f

    .line 2
    .line 3
    .line 4
    const-string v1, "getString(...)"

    .line 5
    .line 6
    invoke-static {p1, v0, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v2, 0x7f140560

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v2, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Lcom/apple/android/music/utils/j0;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {p0, v0, p1, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method

.method private static final getAboutCategory$lambda$22(Loi/l;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f140590

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "getString(...)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method

.method private final getAppearanceThemePreferencesCategory(LO2/e;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/e;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 4
    .line 5
    const p2, 0x7f140942

    .line 6
    .line 7
    .line 8
    const-string v1, "getString(...)"

    .line 9
    .line 10
    invoke-static {p0, p2, v1}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v6, LRb/k;

    .line 15
    .line 16
    const/4 p0, 0x2

    .line 17
    invoke-direct {v6, p0}, LRb/k;-><init>(I)V

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/16 v7, 0x1fe

    .line 25
    .line 26
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const/16 p2, 0x3b

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-direct {p1, v0, p0, v0, p2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 37
    .line 38
    .line 39
    return-object p1
.end method

.method private static final getAppearanceThemePreferencesCategory$lambda$12()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private final getAudioCategory(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZ)Lcom/apple/android/music/settings2/model/b$a;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "ZZ)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    new-instance v7, Lcom/apple/android/music/settings2/model/b$a;

    .line 4
    .line 5
    const v0, 0x7f140947

    .line 6
    .line 7
    .line 8
    const-string v8, "getString(...)"

    .line 9
    .line 10
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v9

    .line 14
    const/4 v10, 0x0

    .line 15
    if-eqz p5, :cond_0

    .line 16
    .line 17
    const v0, 0x7f14095a

    .line 18
    .line 19
    .line 20
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v13

    .line 24
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$k;

    .line 25
    .line 26
    const-string v5, "onSpatialAudioToggled(Z)V"

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v1, 0x1

    .line 30
    const-class v3, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 31
    .line 32
    const-string v4, "onSpatialAudioToggled"

    .line 33
    .line 34
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    new-instance v11, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 38
    .line 39
    const/4 v14, 0x0

    .line 40
    const/4 v15, 0x0

    .line 41
    const/16 v17, 0xc

    .line 42
    .line 43
    move/from16 v12, p6

    .line 44
    .line 45
    move-object/from16 v16, v0

    .line 46
    .line 47
    invoke-direct/range {v11 .. v17}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move-object v11, v10

    .line 52
    :goto_0
    new-instance v12, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 53
    .line 54
    const v0, 0x7f140949

    .line 55
    .line 56
    .line 57
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    const/16 v16, 0x0

    .line 62
    .line 63
    const/16 v17, 0x0

    .line 64
    .line 65
    const/4 v14, 0x0

    .line 66
    const/4 v15, 0x0

    .line 67
    const/16 v19, 0x17e

    .line 68
    .line 69
    move-object/from16 v18, p1

    .line 70
    .line 71
    invoke-direct/range {v12 .. v19}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 72
    .line 73
    .line 74
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 75
    .line 76
    const v0, 0x7f140929

    .line 77
    .line 78
    .line 79
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v14

    .line 83
    const/16 v18, 0x0

    .line 84
    .line 85
    const/16 v16, 0x0

    .line 86
    .line 87
    const/16 v20, 0x17a

    .line 88
    .line 89
    move-object/from16 v19, p2

    .line 90
    .line 91
    move-object/from16 v15, p4

    .line 92
    .line 93
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 94
    .line 95
    .line 96
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 97
    .line 98
    const v0, 0x7f1404ad

    .line 99
    .line 100
    .line 101
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v15

    .line 105
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const v1, 0x7f1404ae

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v16

    .line 120
    const/16 v19, 0x0

    .line 121
    .line 122
    const/16 v17, 0x0

    .line 123
    .line 124
    const/16 v21, 0x17a

    .line 125
    .line 126
    move-object/from16 v20, p3

    .line 127
    .line 128
    invoke-direct/range {v14 .. v21}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 129
    .line 130
    .line 131
    const v0, 0x7f140988

    .line 132
    .line 133
    .line 134
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    const v2, 0x7f140989

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    new-instance v2, LSa/N;

    .line 154
    .line 155
    sget-object v3, Lja/u0;->a:Lja/u0;

    .line 156
    .line 157
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    sget-object v3, Lja/u0;->j:LO2/e$a;

    .line 161
    .line 162
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-direct {v2, v3, v4}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 165
    .line 166
    .line 167
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 168
    .line 169
    const/16 v4, 0x18

    .line 170
    .line 171
    const/4 v5, 0x0

    .line 172
    move-object/from16 p2, v0

    .line 173
    .line 174
    move-object/from16 p3, v1

    .line 175
    .line 176
    move-object/from16 p1, v2

    .line 177
    .line 178
    move-object/from16 p0, v3

    .line 179
    .line 180
    move/from16 p5, v4

    .line 181
    .line 182
    move-object/from16 p4, v5

    .line 183
    .line 184
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 185
    .line 186
    .line 187
    move-object/from16 v0, p0

    .line 188
    .line 189
    const/4 v1, 0x5

    .line 190
    new-array v1, v1, [Lcom/apple/android/music/settings2/model/b$b;

    .line 191
    .line 192
    const/4 v2, 0x0

    .line 193
    aput-object v11, v1, v2

    .line 194
    .line 195
    const/4 v2, 0x1

    .line 196
    aput-object v12, v1, v2

    .line 197
    .line 198
    const/4 v2, 0x2

    .line 199
    aput-object v13, v1, v2

    .line 200
    .line 201
    const/4 v2, 0x3

    .line 202
    aput-object v14, v1, v2

    .line 203
    .line 204
    const/4 v2, 0x4

    .line 205
    aput-object v0, v1, v2

    .line 206
    .line 207
    invoke-static {v1}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    const/16 v1, 0x3a

    .line 212
    .line 213
    invoke-direct {v7, v9, v0, v10, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 214
    .line 215
    .line 216
    return-object v7
.end method

.method private final getContentRestrictionsCategory(Loi/l;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    sget-object v0, Lja/L0;->r:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQj/x0;

    .line 8
    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 20
    .line 21
    const v2, 0x7f140987

    .line 22
    .line 23
    .line 24
    const-string v3, "getString(...)"

    .line 25
    .line 26
    invoke-static {p0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 31
    .line 32
    const v5, 0x7f14094b

    .line 33
    .line 34
    .line 35
    invoke-static {p0, v5, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    const v3, 0x7f14094f

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const v3, 0x7f14094e

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    new-instance v10, LSa/X;

    .line 61
    .line 62
    invoke-direct {v10, p1, v0}, LSa/X;-><init>(Loi/l;Z)V

    .line 63
    .line 64
    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v9, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    const/16 v11, 0x17a

    .line 69
    .line 70
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 71
    .line 72
    .line 73
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const/16 p1, 0x3a

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    invoke-direct {v1, v2, p0, v0, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 81
    .line 82
    .line 83
    return-object v1
.end method

.method private static final getContentRestrictionsCategory$lambda$13(Loi/l;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private final getDataCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    const v1, 0x7f140922

    .line 4
    .line 5
    .line 6
    const-string v2, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v1, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 13
    .line 14
    const v4, 0x7f14091c

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v4, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    const v6, 0x7f14091f

    .line 30
    .line 31
    .line 32
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    const/16 v10, 0x17a

    .line 40
    .line 41
    move-object v9, p1

    .line 42
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 43
    .line 44
    .line 45
    const p1, 0x7f14091d

    .line 46
    .line 47
    .line 48
    invoke-static {p0, p1, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const p1, 0x7f14091e

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    new-instance v5, LSa/N;

    .line 68
    .line 69
    sget-object p0, Lja/u0;->a:Lja/u0;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lja/u0;->o:LO2/e$a;

    .line 75
    .line 76
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-direct {v5, p0, p1}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 79
    .line 80
    .line 81
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 82
    .line 83
    const/16 v9, 0x18

    .line 84
    .line 85
    const/4 v8, 0x0

    .line 86
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 87
    .line 88
    .line 89
    const/4 p0, 0x2

    .line 90
    new-array p0, p0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 91
    .line 92
    const/4 p1, 0x0

    .line 93
    aput-object v3, p0, p1

    .line 94
    .line 95
    const/4 p1, 0x1

    .line 96
    aput-object v4, p0, p1

    .line 97
    .line 98
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    const/16 p1, 0x3a

    .line 103
    .line 104
    const/4 v2, 0x0

    .line 105
    invoke-direct {v0, v1, p0, v2, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 106
    .line 107
    .line 108
    return-object v0
.end method

.method private final getDiagnosticsCategory(Loi/a;Z)Lcom/apple/android/music/settings2/model/b$a;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;Z)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const v2, 0x7f140447

    .line 5
    .line 6
    .line 7
    const-string v3, "getString(...)"

    .line 8
    .line 9
    invoke-static {v0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    new-instance v5, LSa/N;

    .line 14
    .line 15
    sget-object v2, Lja/c;->a:Lja/c;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v2, Lja/c;->J:LO2/e$a;

    .line 21
    .line 22
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-direct {v5, v2, v4}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 25
    .line 26
    .line 27
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 28
    .line 29
    new-instance v8, LBc/a;

    .line 30
    .line 31
    invoke-direct {v8, v1}, LBc/a;-><init>(I)V

    .line 32
    .line 33
    .line 34
    const/16 v9, 0xc

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 38
    .line 39
    .line 40
    const v2, 0x7f140444

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    const/16 v12, 0x17e

    .line 53
    .line 54
    move-object/from16 v11, p1

    .line 55
    .line 56
    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    new-array v2, v2, [Lcom/apple/android/music/settings2/model/b$b;

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    aput-object v4, v2, v6

    .line 64
    .line 65
    aput-object v5, v2, v1

    .line 66
    .line 67
    invoke-static {v2}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz p2, :cond_0

    .line 72
    .line 73
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 74
    .line 75
    const v2, 0x7f140ba9

    .line 76
    .line 77
    .line 78
    invoke-static {v0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v14

    .line 82
    const/16 v17, 0x0

    .line 83
    .line 84
    const/16 v18, 0x0

    .line 85
    .line 86
    const/4 v15, 0x0

    .line 87
    const/16 v16, 0x0

    .line 88
    .line 89
    const/16 v20, 0x17e

    .line 90
    .line 91
    move-object/from16 v19, p1

    .line 92
    .line 93
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :cond_0
    new-instance v2, Lcom/apple/android/music/settings2/model/b$a;

    .line 100
    .line 101
    const v4, 0x7f14044d

    .line 102
    .line 103
    .line 104
    invoke-static {v0, v4, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const/16 v3, 0x3a

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    invoke-direct {v2, v0, v1, v4, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 112
    .line 113
    .line 114
    return-object v2
.end method

.method public static synthetic getDiagnosticsCategory$default(Lcom/apple/android/music/settings2/model/SettingsViewModel;Loi/a;ZILjava/lang/Object;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDiagnosticsCategory(Loi/a;Z)Lcom/apple/android/music/settings2/model/b$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final getDiagnosticsCategory$lambda$17(Z)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCrashlyticsCollectionEnabled(Z)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private final getDisplayOptionsCategory(LO2/e;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/e;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lja/c;->a:Lja/c;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object v2, Lja/c;->v:LO2/e$a;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Ljava/lang/Integer;

    .line 17
    .line 18
    const/4 v4, -0x1

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v3, v4

    .line 27
    :goto_0
    sget-object v5, Lja/i0;->i:LO2/e$a;

    .line 28
    .line 29
    invoke-virtual {v1, v5}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    sget v6, Lja/i0;->j:I

    .line 43
    .line 44
    :goto_1
    sget-object v7, Lcom/apple/android/music/player/O;->PRONUNCIATION:Lcom/apple/android/music/player/O;

    .line 45
    .line 46
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-ne v6, v7, :cond_2

    .line 51
    .line 52
    sget-object v6, Lcom/apple/android/music/player/O;->TRANSLITERATION:Lcom/apple/android/music/player/O;

    .line 53
    .line 54
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getLyricsOptions()[LSa/Q;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    sget v8, Lja/i0;->j:I

    .line 63
    .line 64
    invoke-direct {v0, v7, v1, v5, v8}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDisplayValueForOptions([LSa/Q;LO2/e;LO2/e$a;I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    new-instance v7, Lcom/apple/android/music/settings2/model/b$a;

    .line 69
    .line 70
    const v8, 0x7f140955

    .line 71
    .line 72
    .line 73
    const-string v9, "getString(...)"

    .line 74
    .line 75
    invoke-static {v0, v8, v9}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 80
    .line 81
    const v11, 0x7f1409a0

    .line 82
    .line 83
    .line 84
    invoke-static {v0, v11, v9}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getThemeOptions()[LSa/Q;

    .line 89
    .line 90
    .line 91
    move-result-object v12

    .line 92
    invoke-direct {v0, v12, v1, v2, v4}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDisplayValueForOptions([LSa/Q;LO2/e;LO2/e$a;I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v12

    .line 96
    new-instance v1, LSa/V;

    .line 97
    .line 98
    move-object/from16 v2, p2

    .line 99
    .line 100
    invoke-direct {v1, v2, v3}, LSa/V;-><init>(Loi/l;I)V

    .line 101
    .line 102
    .line 103
    const/4 v14, 0x0

    .line 104
    const/4 v15, 0x0

    .line 105
    const/4 v13, 0x0

    .line 106
    const/16 v17, 0x1fa

    .line 107
    .line 108
    move-object/from16 v16, v1

    .line 109
    .line 110
    invoke-direct/range {v10 .. v17}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 111
    .line 112
    .line 113
    new-instance v11, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 114
    .line 115
    const v1, 0x7f1406fb

    .line 116
    .line 117
    .line 118
    invoke-static {v0, v1, v9}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    const v2, 0x7f1406fc

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    const/16 v16, 0x0

    .line 138
    .line 139
    const/4 v14, 0x0

    .line 140
    const/16 v18, 0x17a

    .line 141
    .line 142
    move-object/from16 v17, p4

    .line 143
    .line 144
    invoke-direct/range {v11 .. v18}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 145
    .line 146
    .line 147
    new-instance v12, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 148
    .line 149
    const v1, 0x7f140651

    .line 150
    .line 151
    .line 152
    invoke-static {v0, v1, v9}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    const v2, 0x7f140979

    .line 165
    .line 166
    .line 167
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v1, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v14

    .line 175
    new-instance v1, LSa/W;

    .line 176
    .line 177
    move-object/from16 v2, p3

    .line 178
    .line 179
    invoke-direct {v1, v2, v6}, LSa/W;-><init>(Loi/l;I)V

    .line 180
    .line 181
    .line 182
    const/16 v17, 0x0

    .line 183
    .line 184
    const/4 v15, 0x0

    .line 185
    const/16 v19, 0x1fa

    .line 186
    .line 187
    move-object/from16 v18, v1

    .line 188
    .line 189
    invoke-direct/range {v12 .. v19}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 190
    .line 191
    .line 192
    const v1, 0x7f14092d

    .line 193
    .line 194
    .line 195
    invoke-static {v0, v1, v9}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v15

    .line 199
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    const v1, 0x7f14092c

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v16

    .line 214
    new-instance v14, LSa/N;

    .line 215
    .line 216
    sget-object v0, Lja/c;->w:LO2/e$a;

    .line 217
    .line 218
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 219
    .line 220
    invoke-direct {v14, v0, v1}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 221
    .line 222
    .line 223
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 224
    .line 225
    const/16 v18, 0x18

    .line 226
    .line 227
    const/16 v17, 0x0

    .line 228
    .line 229
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 230
    .line 231
    .line 232
    const/4 v0, 0x4

    .line 233
    new-array v0, v0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 234
    .line 235
    const/4 v1, 0x0

    .line 236
    aput-object v10, v0, v1

    .line 237
    .line 238
    const/4 v1, 0x1

    .line 239
    aput-object v11, v0, v1

    .line 240
    .line 241
    const/4 v1, 0x2

    .line 242
    aput-object v12, v0, v1

    .line 243
    .line 244
    const/4 v1, 0x3

    .line 245
    aput-object v13, v0, v1

    .line 246
    .line 247
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    const/16 v1, 0x3a

    .line 252
    .line 253
    const/4 v2, 0x0

    .line 254
    invoke-direct {v7, v8, v0, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 255
    .line 256
    .line 257
    return-object v7
.end method

.method private static final getDisplayOptionsCategory$lambda$15(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private static final getDisplayOptionsCategory$lambda$16(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private final getDisplayValueForOptions([LSa/Q;LO2/e;LO2/e$a;I)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LSa/Q;",
            "LO2/e;",
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;I)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2, p3}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move p0, p4

    .line 17
    :goto_0
    array-length p2, p1

    .line 18
    const/4 p3, 0x0

    .line 19
    move v0, p3

    .line 20
    :goto_1
    const/4 v1, 0x0

    .line 21
    if-ge v0, p2, :cond_2

    .line 22
    .line 23
    aget-object v2, p1, v0

    .line 24
    .line 25
    iget-object v3, v2, LSa/Q;->a:Ljava/io/Serializable;

    .line 26
    .line 27
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object v2, v1

    .line 42
    :goto_2
    if-eqz v2, :cond_4

    .line 43
    .line 44
    iget-object p0, v2, LSa/Q;->b:Ljava/lang/String;

    .line 45
    .line 46
    if-nez p0, :cond_3

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_3
    return-object p0

    .line 50
    :cond_4
    :goto_3
    array-length p0, p1

    .line 51
    :goto_4
    if-ge p3, p0, :cond_6

    .line 52
    .line 53
    aget-object p2, p1, p3

    .line 54
    .line 55
    iget-object v0, p2, LSa/Q;->a:Ljava/io/Serializable;

    .line 56
    .line 57
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    move-object v1, p2

    .line 68
    goto :goto_5

    .line 69
    :cond_5
    add-int/lit8 p3, p3, 0x1

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_6
    :goto_5
    if-eqz v1, :cond_7

    .line 73
    .line 74
    iget-object p0, v1, LSa/Q;->b:Ljava/lang/String;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_7
    const-string p0, ""

    .line 78
    .line 79
    return-object p0
.end method

.method private final getDownloadsCategory(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZZZ)Lcom/apple/android/music/settings2/model/b$a;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "ZZZZ)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    new-instance v7, Lcom/apple/android/music/settings2/model/b$a;

    .line 4
    .line 5
    const v0, 0x7f14095b

    .line 6
    .line 7
    .line 8
    const-string v8, "getString(...)"

    .line 9
    .line 10
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v9

    .line 14
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 15
    .line 16
    const v0, 0x7f14048a

    .line 17
    .line 18
    .line 19
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v11

    .line 23
    const/4 v14, 0x0

    .line 24
    const/4 v15, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    const/16 v17, 0x17a

    .line 27
    .line 28
    move-object/from16 v16, p2

    .line 29
    .line 30
    move-object/from16 v12, p4

    .line 31
    .line 32
    invoke-direct/range {v10 .. v17}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 33
    .line 34
    .line 35
    new-instance v11, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 36
    .line 37
    const v0, 0x7f140966

    .line 38
    .line 39
    .line 40
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v12

    .line 44
    const/16 v16, 0x0

    .line 45
    .line 46
    const/4 v13, 0x0

    .line 47
    const/4 v14, 0x0

    .line 48
    const/16 v18, 0x17e

    .line 49
    .line 50
    move-object/from16 v17, p1

    .line 51
    .line 52
    invoke-direct/range {v11 .. v18}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 53
    .line 54
    .line 55
    const/4 v12, 0x0

    .line 56
    if-eqz p5, :cond_0

    .line 57
    .line 58
    const v0, 0x7f140926

    .line 59
    .line 60
    .line 61
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v15

    .line 65
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const v1, 0x7f140925

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v16

    .line 80
    new-instance v17, Lcom/apple/android/music/settings2/model/SettingsViewModel$l;

    .line 81
    .line 82
    sget-object v19, Lja/u0;->a:Lja/u0;

    .line 83
    .line 84
    const-string v22, "setDolbyAtmosDownloadEnabled(Z)V"

    .line 85
    .line 86
    const/16 v23, 0x0

    .line 87
    .line 88
    const/16 v18, 0x1

    .line 89
    .line 90
    const-class v20, Lja/u0;

    .line 91
    .line 92
    const-string v21, "setDolbyAtmosDownloadEnabled"

    .line 93
    .line 94
    invoke-direct/range {v17 .. v23}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 98
    .line 99
    const/16 v19, 0x8

    .line 100
    .line 101
    move-object/from16 v18, v17

    .line 102
    .line 103
    const/16 v17, 0x0

    .line 104
    .line 105
    move/from16 v14, p6

    .line 106
    .line 107
    invoke-direct/range {v13 .. v19}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_0
    move-object v13, v12

    .line 112
    :goto_0
    const v0, 0x7f140927

    .line 113
    .line 114
    .line 115
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v16

    .line 119
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$m;

    .line 120
    .line 121
    const-string v5, "setPinsDownloadEnabled(Z)V"

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v1, 0x1

    .line 125
    const-class v3, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 126
    .line 127
    const-string v4, "setPinsDownloadEnabled"

    .line 128
    .line 129
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 130
    .line 131
    .line 132
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 133
    .line 134
    const/16 v20, 0x4

    .line 135
    .line 136
    const/16 v17, 0x0

    .line 137
    .line 138
    move/from16 v15, p7

    .line 139
    .line 140
    move/from16 v18, p8

    .line 141
    .line 142
    move-object/from16 v19, v0

    .line 143
    .line 144
    invoke-direct/range {v14 .. v20}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 145
    .line 146
    .line 147
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 148
    .line 149
    const v0, 0x7f140936

    .line 150
    .line 151
    .line 152
    invoke-static {v2, v0, v8}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v16

    .line 156
    const/16 v19, 0x0

    .line 157
    .line 158
    const/16 v20, 0x0

    .line 159
    .line 160
    const/16 v18, 0x0

    .line 161
    .line 162
    const/16 v22, 0x17e

    .line 163
    .line 164
    move-object/from16 v21, p3

    .line 165
    .line 166
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 167
    .line 168
    .line 169
    const/4 v0, 0x5

    .line 170
    new-array v0, v0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 171
    .line 172
    const/4 v1, 0x0

    .line 173
    aput-object v10, v0, v1

    .line 174
    .line 175
    const/4 v1, 0x1

    .line 176
    aput-object v11, v0, v1

    .line 177
    .line 178
    const/4 v1, 0x2

    .line 179
    aput-object v13, v0, v1

    .line 180
    .line 181
    const/4 v1, 0x3

    .line 182
    aput-object v14, v0, v1

    .line 183
    .line 184
    const/4 v1, 0x4

    .line 185
    aput-object v15, v0, v1

    .line 186
    .line 187
    invoke-static {v0}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const/16 v1, 0x3a

    .line 192
    .line 193
    invoke-direct {v7, v9, v0, v12, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 194
    .line 195
    .line 196
    return-object v7
.end method

.method private final getLibraryCategory(Loi/a;ZZZ)Lcom/apple/android/music/settings2/model/b$a;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;ZZZ)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    const/4 v7, 0x1

    .line 4
    const/4 v8, 0x2

    .line 5
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v9

    .line 9
    const v0, 0x7f140217

    .line 10
    .line 11
    .line 12
    const-string v10, "getString(...)"

    .line 13
    .line 14
    invoke-static {v2, v0, v10}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v11

    .line 18
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$n;

    .line 19
    .line 20
    const-string v5, "setAddPlaylistSongsToLibraryEnabled(Z)V"

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v1, 0x1

    .line 24
    const-class v3, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 25
    .line 26
    const-string v4, "setAddPlaylistSongsToLibraryEnabled"

    .line 27
    .line 28
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    move-object v6, v0

    .line 32
    move-object v0, v2

    .line 33
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, 0x7f140216

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    new-instance v1, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 49
    .line 50
    move/from16 v2, p3

    .line 51
    .line 52
    move/from16 v5, p4

    .line 53
    .line 54
    move-object v3, v11

    .line 55
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 56
    .line 57
    .line 58
    move-object v11, v1

    .line 59
    const v1, 0x7f14055a

    .line 60
    .line 61
    .line 62
    invoke-static {v0, v1, v10}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v14

    .line 66
    new-instance v17, Lcom/apple/android/music/settings2/model/SettingsViewModel$o;

    .line 67
    .line 68
    const-string v5, "setAddFavoritesToLibraryEnabled(Z)V"

    .line 69
    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v1, 0x1

    .line 72
    const-class v3, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 73
    .line 74
    const-string v4, "setAddFavoritesToLibraryEnabled"

    .line 75
    .line 76
    move-object v2, v0

    .line 77
    move-object/from16 v0, v17

    .line 78
    .line 79
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const v3, 0x7f140215

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v15

    .line 97
    new-instance v12, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 98
    .line 99
    move/from16 v13, p2

    .line 100
    .line 101
    move/from16 v16, p4

    .line 102
    .line 103
    move-object/from16 v17, v0

    .line 104
    .line 105
    invoke-direct/range {v12 .. v17}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 106
    .line 107
    .line 108
    new-array v0, v8, [Lcom/apple/android/music/settings2/model/b$b;

    .line 109
    .line 110
    const/4 v1, 0x0

    .line 111
    aput-object v11, v0, v1

    .line 112
    .line 113
    aput-object v12, v0, v7

    .line 114
    .line 115
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-eqz v9, :cond_0

    .line 120
    .line 121
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->isMliEnabledServerSide()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-ne v1, v7, :cond_0

    .line 126
    .line 127
    sget-object v1, LQb/a;->a:LQb/a;

    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-static {}, LQb/a;->j()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_0

    .line 137
    .line 138
    new-instance v11, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 139
    .line 140
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliEntrySettingsTitle()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v12

    .line 144
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliEntrySettingsSummary()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v13

    .line 148
    iget-object v1, v2, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 149
    .line 150
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 157
    .line 158
    .line 159
    move-result v14

    .line 160
    new-instance v1, LI/Q;

    .line 161
    .line 162
    move-object/from16 v3, p1

    .line 163
    .line 164
    invoke-direct {v1, v3, v8}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 165
    .line 166
    .line 167
    const/4 v15, 0x0

    .line 168
    const/16 v16, 0x0

    .line 169
    .line 170
    const/16 v18, 0x1f2

    .line 171
    .line 172
    move-object/from16 v17, v1

    .line 173
    .line 174
    invoke-direct/range {v11 .. v18}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    :cond_0
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 181
    .line 182
    const v3, 0x7f14092e

    .line 183
    .line 184
    .line 185
    invoke-static {v2, v3, v10}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    const/16 v3, 0x3a

    .line 190
    .line 191
    const/4 v4, 0x0

    .line 192
    invoke-direct {v1, v2, v0, v4, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 193
    .line 194
    .line 195
    return-object v1
.end method

.method private static final getLibraryCategory$lambda$23(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final getPlaybackHistoryCategory(ZZ)Lcom/apple/android/music/settings2/model/b$a;
    .locals 10

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    const v1, 0x7f140935

    .line 4
    .line 5
    .line 6
    const-string v2, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v1, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->listeningHistorySummary(Z)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-instance v3, Lcom/apple/android/music/settings2/model/SettingsViewModel$p;

    .line 17
    .line 18
    const-string v8, "setListeningHistoryEnabled(Z)V"

    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    const-class v6, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 23
    .line 24
    const-string v7, "setListeningHistoryEnabled"

    .line 25
    .line 26
    move-object v5, p0

    .line 27
    invoke-direct/range {v3 .. v9}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    move-object v8, v3

    .line 31
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 32
    .line 33
    move v4, p1

    .line 34
    move v7, p2

    .line 35
    move-object v5, v1

    .line 36
    move-object v6, v2

    .line 37
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const/16 v2, 0x3b

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {v0, v3, v1, v3, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public static synthetic getPreferenceItems$default(Lcom/apple/android/music/settings2/model/SettingsViewModel;ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZILjava/lang/Object;)Ljava/util/List;
    .locals 30

    move-object/from16 v1, p0

    move/from16 v0, p29

    and-int/lit8 v2, v0, 0x1

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    move/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    .line 1
    new-instance v3, LL0/m;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, LL0/m;-><init>(I)V

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    .line 2
    new-instance v4, LSa/k;

    const/4 v5, 0x1

    invoke-direct {v4, v5}, LSa/k;-><init>(I)V

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_3

    .line 3
    new-instance v5, LSa/l;

    const/4 v6, 0x1

    invoke-direct {v5, v6}, LSa/l;-><init>(I)V

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    .line 4
    new-instance v6, LSa/m;

    const/4 v7, 0x1

    invoke-direct {v6, v7}, LSa/m;-><init>(I)V

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    .line 5
    new-instance v7, LSa/n;

    const/4 v8, 0x1

    invoke-direct {v7, v8}, LSa/n;-><init>(I)V

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit16 v8, v0, 0x100

    if-eqz v8, :cond_6

    .line 6
    new-instance v8, LQ7/b;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, LQ7/b;-><init>(I)V

    move-object v10, v8

    goto :goto_6

    :cond_6
    move-object/from16 v10, p9

    :goto_6
    and-int/lit16 v8, v0, 0x1000

    if-eqz v8, :cond_7

    .line 7
    new-instance v8, LSa/T;

    const/4 v9, 0x0

    invoke-direct {v8, v9}, LSa/T;-><init>(I)V

    move-object v14, v8

    goto :goto_7

    :cond_7
    move-object/from16 v14, p13

    :goto_7
    and-int/lit16 v8, v0, 0x2000

    if-eqz v8, :cond_8

    .line 8
    new-instance v8, LSa/U;

    const/4 v9, 0x0

    invoke-direct {v8, v9}, LSa/U;-><init>(I)V

    move-object v15, v8

    goto :goto_8

    :cond_8
    move-object/from16 v15, p14

    :goto_8
    and-int/lit16 v8, v0, 0x4000

    if-eqz v8, :cond_9

    .line 9
    new-instance v8, LQ7/f;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, LQ7/f;-><init>(I)V

    move-object/from16 v16, v8

    goto :goto_9

    :cond_9
    move-object/from16 v16, p15

    :goto_9
    const v8, 0x8000

    and-int/2addr v8, v0

    if-eqz v8, :cond_a

    .line 10
    new-instance v8, LO/d;

    const/4 v9, 0x2

    invoke-direct {v8, v9}, LO/d;-><init>(I)V

    move-object/from16 v17, v8

    goto :goto_a

    :cond_a
    move-object/from16 v17, p16

    :goto_a
    const/high16 v8, 0x10000

    and-int/2addr v8, v0

    if-eqz v8, :cond_b

    .line 11
    new-instance v8, LDc/a;

    const/4 v9, 0x3

    invoke-direct {v8, v9}, LDc/a;-><init>(I)V

    move-object/from16 v18, v8

    goto :goto_b

    :cond_b
    move-object/from16 v18, p17

    :goto_b
    const/high16 v8, 0x20000

    and-int/2addr v8, v0

    if-eqz v8, :cond_c

    .line 12
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_crossFadeSummary:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    move-object/from16 v19, v8

    goto :goto_c

    :cond_c
    move-object/from16 v19, p18

    :goto_c
    const/high16 v8, 0x40000

    and-int/2addr v8, v0

    if-eqz v8, :cond_d

    .line 13
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioAvailable:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v20, v8

    goto :goto_d

    :cond_d
    move/from16 v20, p19

    :goto_d
    const/high16 v8, 0x80000

    and-int/2addr v8, v0

    if-eqz v8, :cond_e

    .line 14
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v21, v8

    goto :goto_e

    :cond_e
    move/from16 v21, p20

    :goto_e
    const/high16 v8, 0x100000

    and-int/2addr v8, v0

    if-eqz v8, :cond_f

    .line 15
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioDownloadEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v22, v8

    goto :goto_f

    :cond_f
    move/from16 v22, p21

    :goto_f
    const/high16 v8, 0x200000

    and-int/2addr v8, v0

    if-eqz v8, :cond_10

    .line 16
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_downloadLocationSummary:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    move-object/from16 v23, v8

    goto :goto_10

    :cond_10
    move-object/from16 v23, p22

    :goto_10
    const/high16 v8, 0x400000

    and-int/2addr v8, v0

    if-eqz v8, :cond_11

    .line 17
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isListeningHistoryEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v24, v8

    goto :goto_11

    :cond_11
    move/from16 v24, p23

    :goto_11
    const/high16 v8, 0x800000

    and-int/2addr v8, v0

    if-eqz v8, :cond_12

    .line 18
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v25, v8

    goto :goto_12

    :cond_12
    move/from16 v25, p24

    :goto_12
    const/high16 v8, 0x1000000

    and-int/2addr v8, v0

    if-eqz v8, :cond_13

    .line 19
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadRowEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v26, v8

    goto :goto_13

    :cond_13
    move/from16 v26, p25

    :goto_13
    const/high16 v8, 0x2000000

    and-int/2addr v8, v0

    if-eqz v8, :cond_14

    .line 20
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddFavoritesToLibraryEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v27, v8

    goto :goto_14

    :cond_14
    move/from16 v27, p26

    :goto_14
    const/high16 v8, 0x4000000

    and-int/2addr v8, v0

    if-eqz v8, :cond_15

    .line 21
    iget-object v8, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddPlaylistSongsToLibraryEnabled:LQj/j0;

    invoke-interface {v8}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    move/from16 v28, v8

    goto :goto_15

    :cond_15
    move/from16 v28, p27

    :goto_15
    const/high16 v8, 0x8000000

    and-int/2addr v0, v8

    if-eqz v0, :cond_16

    .line 22
    iget-object v0, v1, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move/from16 v29, v0

    :goto_16
    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    goto :goto_17

    :cond_16
    move/from16 v29, p28

    goto :goto_16

    .line 23
    :goto_17
    invoke-virtual/range {v1 .. v29}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems(ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZ)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private static final getPreferenceItems$lambda$1()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$10(I)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$11(I)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$2()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$3()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$4()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$5()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$6(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$7(I)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$8()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$9()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private final getPrivacyCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    const v1, 0x7f14097c

    .line 4
    .line 5
    .line 6
    const-string v2, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v1, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v3, 0x7f14097d

    .line 13
    .line 14
    .line 15
    invoke-static {p0, v3, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    new-instance v5, LSa/N;

    .line 20
    .line 21
    sget-object v3, Lja/c;->a:Lja/c;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    sget-object v3, Lja/c;->g:LO2/e$a;

    .line 27
    .line 28
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-direct {v5, v3, v4}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 31
    .line 32
    .line 33
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v8, 0x0

    .line 37
    const/16 v9, 0x1c

    .line 38
    .line 39
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 40
    .line 41
    .line 42
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 43
    .line 44
    const v3, 0x7f14093a

    .line 45
    .line 46
    .line 47
    invoke-static {p0, v3, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    const/4 v9, 0x0

    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    const/16 v12, 0x1fe

    .line 55
    .line 56
    move-object v11, p1

    .line 57
    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x2

    .line 61
    new-array p0, p0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    aput-object v4, p0, p1

    .line 65
    .line 66
    const/4 p1, 0x1

    .line 67
    aput-object v5, p0, p1

    .line 68
    .line 69
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const/16 p1, 0x3a

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    invoke-direct {v0, v1, p0, v2, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method private final getSignedOutAccountPreference()Lcom/apple/android/music/settings2/model/b$a;
    .locals 11

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    const v1, 0x7f140a15

    .line 4
    .line 5
    .line 6
    const-string v2, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v1, v2}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 13
    .line 14
    new-instance v9, LN5/B;

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    invoke-direct {v9, p0, v1}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/16 v10, 0x17e

    .line 25
    .line 26
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 27
    .line 28
    .line 29
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const/16 v1, 0x3b

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-direct {v0, v2, p0, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 37
    .line 38
    .line 39
    return-object v0
.end method

.method private static final getSignedOutAccountPreference$lambda$27(Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/settings2/model/SettingsViewModel$q;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$q;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, LI/g1;

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    invoke-direct {v0, v1}, LI/g1;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method

.method private static final getSignedOutAccountPreference$lambda$27$lambda$26(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    instance-of p0, p0, Ljava/util/concurrent/CancellationException;

    .line 2
    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 4
    .line 5
    return-object p0
.end method

.method private final getStreamingCacheCategory(LO2/e;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/e;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    const/16 v0, 0xc8

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lja/u0;->a:Lja/u0;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, Lja/u0;->p:LO2/e$a;

    .line 9
    .line 10
    invoke-virtual {p1, v1}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    :catch_0
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPlaybackCacheOptions()[LSa/Q;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    array-length v1, p1

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    const/4 v3, 0x0

    .line 29
    if-ge v2, v1, :cond_2

    .line 30
    .line 31
    aget-object v4, p1, v2

    .line 32
    .line 33
    iget-object v5, v4, LSa/Q;->a:Ljava/io/Serializable;

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    move-object v4, v3

    .line 50
    :goto_1
    if-eqz v4, :cond_3

    .line 51
    .line 52
    iget-object p1, v4, LSa/Q;->b:Ljava/lang/String;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    move-object p1, v3

    .line 56
    :goto_2
    if-nez p1, :cond_4

    .line 57
    .line 58
    const-string p1, ""

    .line 59
    .line 60
    :cond_4
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 61
    .line 62
    const v2, 0x7f14028d

    .line 63
    .line 64
    .line 65
    const-string v4, "getString(...)"

    .line 66
    .line 67
    invoke-static {p0, v2, v4}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    const v2, 0x7f14028c

    .line 80
    .line 81
    .line 82
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, v2, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 91
    .line 92
    new-instance v11, LSa/S;

    .line 93
    .line 94
    invoke-direct {v11, p2, v0}, LSa/S;-><init>(Loi/l;I)V

    .line 95
    .line 96
    .line 97
    const/4 v9, 0x0

    .line 98
    const/4 v10, 0x0

    .line 99
    const/4 v8, 0x0

    .line 100
    const/16 v12, 0x17a

    .line 101
    .line 102
    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 103
    .line 104
    .line 105
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const/16 p1, 0x3b

    .line 110
    .line 111
    invoke-direct {v1, v3, p0, v3, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 112
    .line 113
    .line 114
    return-object v1
.end method

.method private static final getStreamingCacheCategory$lambda$25(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private final getTermsAndConditionsLink()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "tcs_applemusic_"

    .line 18
    .line 19
    const-string v3, "_"

    .line 20
    .line 21
    const-string v4, ".html"

    .line 22
    .line 23
    invoke-static {v2, v0, v3, v1, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v2, v1, v4}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 40
    .line 41
    new-instance v3, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v5, "file:///android_asset/tcs_applemusic_"

    .line 44
    .line 45
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    :try_start_0
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const-string v3, ""

    .line 71
    .line 72
    invoke-virtual {p0, v3}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-nez p0, :cond_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-static {p0, v0}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    const-string v4, "file:///android_asset/"

    .line 84
    .line 85
    if-eqz v3, :cond_1

    .line 86
    .line 87
    :try_start_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {p0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :cond_1
    invoke-static {p0, v1}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_2

    .line 105
    .line 106
    new-instance p0, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {p0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 118
    return-object p0

    .line 119
    :catch_0
    :cond_2
    :goto_0
    return-object v2
.end method

.method private final getVersionPreference(Landroid/content/pm/PackageInfo;)Lcom/apple/android/music/settings2/model/b;
    .locals 8

    .line 1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 19
    .line 20
    invoke-static {v2}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v1, v3}, Ljava/text/NumberFormat;->setGroupingUsed(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/text/NumberFormat;->setGroupingUsed(Z)V

    .line 29
    .line 30
    .line 31
    int-to-long v3, v0

    .line 32
    invoke-virtual {v1, v3, v4}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v2, v3, v4}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lcom/apple/android/music/settings2/model/b$b$j;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v5, p1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 53
    .line 54
    .line 55
    move-result-wide v6

    .line 56
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    filled-new-array {v5, p1}, [Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const v5, 0x7f140941

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, v5, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v4, "getString(...)"

    .line 72
    .line 73
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const v5, 0x7f1401db

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v5, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p0, v1, v2}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    const/16 v0, 0x8

    .line 113
    .line 114
    invoke-direct {v3, p1, p0, v0}, Lcom/apple/android/music/settings2/model/b$b$j;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    return-object v3
.end method

.method public static synthetic h(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAboutCategory$lambda$20(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$6(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$3()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic k(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getStreamingCacheCategory$lambda$25(Loi/l;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->signIn$lambda$28(Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final listeningHistorySummary(Z)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lja/a1;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const p1, 0x7f140934

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const p1, 0x7f140933

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-eqz v0, :cond_2

    .line 20
    .line 21
    const p1, 0x7f140932

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    const p1, 0x7f140931

    .line 26
    .line 27
    .line 28
    :goto_0
    const-string v0, "getString(...)"

    .line 29
    .line 30
    invoke-static {p0, p1, v0}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static synthetic m()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$8()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic n(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDiagnosticsCategory$lambda$17(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Loi/l;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getContentRestrictionsCategory$lambda$13(Loi/l;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final onSpatialAudioToggled(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioConfirmShown:LQj/j0;

    .line 4
    .line 5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    sget-object p1, Lcom/apple/android/music/playback/model/DolbyAtmosState;->OFF:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->setSpatialAudioState(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic p(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAboutCategory$lambda$19(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Loi/l;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAboutCategory$lambda$22(Loi/l;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic r(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getSignedOutAccountPreference$lambda$27$lambda$26(Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final readCrossFadeSummary()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getInstance(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeState()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    const-string v2, "getString(...)"

    .line 27
    .line 28
    if-eq v1, v0, :cond_0

    .line 29
    .line 30
    const v0, 0x7f140951

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    const v0, 0x7f140954

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeDuration()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const v2, 0x7f120027

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v2, v0, v1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-object p0
.end method

.method private final readListeningHistoryEnabled()Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isPrivateListeningEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    xor-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    return p0
.end method

.method private final readPinsDownloadEnabled()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x0

    .line 14
    iget-object p0, p0, LL6/a;->a:Landroid/content/SharedPreferences;

    .line 15
    .line 16
    const-string v1, "pins_download"

    .line 17
    .line 18
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method private final readSpatialAudioAvailable()Z
    .locals 1

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isEnhancedAudioEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isEnhancedAudioEnabled()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    :goto_0
    const/4 p0, 0x0

    .line 26
    invoke-static {p0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->isDolbyAtmosAvailable(Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    return v0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method private final readSpatialAudioEnabled()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private final refreshPinsDownloadRowEnabled(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->a:LQj/j0;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadRowEnabled:LQj/j0;

    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 56
    .line 57
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ljava/lang/Boolean;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_5

    .line 68
    .line 69
    sget-object p0, Lja/Y;->a:Lja/Y;

    .line 70
    .line 71
    iput-object p1, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->a:LQj/j0;

    .line 72
    .line 73
    iput v3, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel$s;->d:I

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 83
    .line 84
    sget-object v4, Lja/Y;->h:LO2/e$a;

    .line 85
    .line 86
    invoke-virtual {p0, v4, v2, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-ne p0, v1, :cond_3

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_3
    move-object v5, p1

    .line 94
    move-object p1, p0

    .line 95
    move-object p0, v5

    .line 96
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    move-object p1, p0

    .line 106
    :cond_5
    const/4 v3, 0x0

    .line 107
    move-object p0, p1

    .line 108
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method

.method public static synthetic s(I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$11(I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final setAddFavoritesToLibraryEnabled(Z)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->AddToFavoritesBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->AddToFavoritesBehaviorAddToFavoritesPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 14
    .line 15
    :goto_0
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 16
    .line 17
    const-string v2, "behavior"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    sget-object v4, Lja/Y;->D:LO2/e$a;

    .line 40
    .line 41
    invoke-virtual {v2, v4, v3}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddFavoritesToLibraryEnabled:LQj/j0;

    .line 45
    .line 46
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {v2, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance p1, Lcom/apple/android/music/settings2/model/SettingsViewModel$t;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-direct {p1, v0, v1, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$t;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/medialibrary/library/MediaLibrary$a;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x3

    .line 64
    invoke-static {p0, v2, v2, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private final setAddPlaylistSongsToLibraryEnabled(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 14
    .line 15
    :goto_0
    invoke-static {v1}, Lja/Y;->q(Lcom/apple/android/medialibrary/library/MediaLibrary$b;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isAddPlaylistSongsToLibraryEnabled:LQj/j0;

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {v2, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance p1, Lcom/apple/android/music/settings2/model/SettingsViewModel$u;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-direct {p1, v0, v1, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$u;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/medialibrary/library/MediaLibrary$b;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x3

    .line 38
    invoke-static {p0, v2, v2, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final setListeningHistoryEnabled(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    xor-int/lit8 v2, p1, 0x1

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setPrivateListeningEnabled(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isListeningHistoryEnabled:LQj/j0;

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v1, v2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance v1, Lcom/apple/android/music/settings2/model/SettingsViewModel$v;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, v0, p1, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$v;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x3

    .line 37
    invoke-static {p0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private final setPinsDownloadEnabled(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, LL6/a;->c(Z)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadEnabled:LQj/j0;

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private final setSpatialAudioState(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setDolbyAtmosState(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioEnabled:LQj/j0;

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private static final signIn$lambda$28(Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    instance-of p0, p0, Ljava/util/concurrent/CancellationException;

    .line 2
    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 4
    .line 5
    return-object p0
.end method

.method public static synthetic t(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDisplayOptionsCategory$lambda$16(Loi/l;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getSignedOutAccountPreference$lambda$27(Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v(I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$10(I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAboutCategory$lambda$21(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic x()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$5()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic y(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAboutCategory$lambda$18(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic z()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems$lambda$4()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public final confirmSpatialAudioEnabled()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioConfirmShown:LQj/j0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 9
    .line 10
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->setSpatialAudioState(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final dismissSpatialAudioConfirm()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioConfirmShown:LQj/j0;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getCrossFadeSummary()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->crossFadeSummary:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDownloadCellularOptions()[LSa/Q;
    .locals 6

    .line 1
    new-instance v0, LSa/Q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const v2, 0x7f14095e

    .line 9
    .line 10
    .line 11
    const-string v3, "getString(...)"

    .line 12
    .line 13
    invoke-static {p0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const v5, 0x7f14095f

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-direct {v0, v1, v2, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, LSa/Q;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const v4, 0x7f14095c

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v4, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const v4, 0x7f14095d

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-direct {v1, v2, v3, p0}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    filled-new-array {v0, v1}, [LSa/Q;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

.method public final getDownloadLocationSummary()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->downloadLocationSummary:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDownloadWifiOptions()[LSa/Q;
    .locals 6

    .line 1
    new-instance v0, LSa/Q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const v2, 0x7f14095e

    .line 9
    .line 10
    .line 11
    const-string v3, "getString(...)"

    .line 12
    .line 13
    invoke-static {p0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const v5, 0x7f14095f

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-direct {v0, v1, v2, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, LSa/Q;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const v4, 0x7f14095c

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v4, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const v4, 0x7f14095d

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-direct {v1, v2, v3, p0}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    filled-new-array {v0, v1}, [LSa/Q;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

.method public final getLyricsOptions()[LSa/Q;
    .locals 6

    .line 1
    new-instance v0, LSa/Q;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f140973

    .line 14
    .line 15
    .line 16
    const-string v3, "getString(...)"

    .line 17
    .line 18
    invoke-static {p0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-direct {v0, v1, v2, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, LSa/Q;

    .line 27
    .line 28
    sget-object v2, Lcom/apple/android/music/player/O;->TRANSLITERATION:Lcom/apple/android/music/player/O;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v5, 0x7f140974

    .line 39
    .line 40
    .line 41
    invoke-static {p0, v5, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v1, v2, p0, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    filled-new-array {v0, v1}, [LSa/Q;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public final getPlaybackCacheOptions()[LSa/Q;
    .locals 8

    .line 1
    new-instance v0, LSa/Q;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const-string v1, "0 MB"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, p0, v1, v2}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, LSa/Q;

    .line 15
    .line 16
    const/16 p0, 0xc8

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v3, "200 MB"

    .line 23
    .line 24
    invoke-direct {v1, p0, v3, v2}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object p0, v2

    .line 28
    new-instance v2, LSa/Q;

    .line 29
    .line 30
    const/16 v3, 0x1f4

    .line 31
    .line 32
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string v4, "500 MB"

    .line 37
    .line 38
    invoke-direct {v2, v3, v4, p0}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v3, LSa/Q;

    .line 42
    .line 43
    const/16 v4, 0x3e8

    .line 44
    .line 45
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const-string v5, "1 GB"

    .line 50
    .line 51
    invoke-direct {v3, v4, v5, p0}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v4, LSa/Q;

    .line 55
    .line 56
    const/16 v5, 0x7d0

    .line 57
    .line 58
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    const-string v6, "2 GB"

    .line 63
    .line 64
    invoke-direct {v4, v5, v6, p0}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v5, LSa/Q;

    .line 68
    .line 69
    const/16 v6, 0x1388

    .line 70
    .line 71
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    const-string v7, "5 GB"

    .line 76
    .line 77
    invoke-direct {v5, v6, v7, p0}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    filled-new-array/range {v0 .. v5}, [LSa/Q;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0
.end method

.method public final getPreferenceItems(ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZ)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "ZZZ",
            "Ljava/lang/String;",
            "ZZZZZZ)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v1, p14

    move-object/from16 v15, p15

    move-object/from16 v7, p16

    move-object/from16 v8, p17

    move/from16 v2, p28

    const-string v3, "onAudioQualityClicked"

    move-object/from16 v4, p2

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onCrossFadeClick"

    move-object/from16 v5, p3

    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onEqualizerClick"

    move-object/from16 v6, p4

    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onDownloadedMusicClick"

    move-object/from16 v4, p5

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onDownloadLocationClick"

    move-object/from16 v4, p6

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onUpdateImagesClick"

    move-object/from16 v4, p7

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onCellularDataClick"

    invoke-static {v9, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onRestrictionClicked"

    invoke-static {v10, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onWebLinkClicked"

    invoke-static {v11, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onExternalLinkClicked"

    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onDiagnosticsPrivacyClick"

    invoke-static {v13, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onThemeSelectionClicked"

    invoke-static {v14, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onTransferMusicPreferenceClicked"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onMotionClick"

    invoke-static {v15, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onLyricsSelectionClick"

    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onPlaybackCacheClicked"

    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "crossFadeSummary"

    move-object/from16 v4, p18

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "downloadLocationSummary"

    move-object/from16 v7, p22

    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 2
    iget-object v4, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_preferencesStateFlow:LQj/j0;

    invoke-interface {v4}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LO2/e;

    if-nez v4, :cond_0

    sget-object v0, Lbi/x;->a:Lbi/x;

    return-object v0

    .line 3
    :cond_0
    invoke-static {}, LA/b;->g()Z

    move-result v16

    if-eqz v16, :cond_2

    move/from16 v5, p27

    move-object/from16 v16, v4

    move/from16 v4, p26

    .line 4
    invoke-direct {v0, v1, v4, v5, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getLibraryCategory(Loi/a;ZZZ)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 5
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p2

    move-object/from16 v4, p18

    move/from16 v5, p19

    move v11, v2

    move-object v12, v3

    move-object v3, v6

    move-object/from16 v13, v16

    move-object/from16 v2, p3

    move/from16 v6, p20

    .line 6
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAudioCategory(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZ)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 7
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    move-object/from16 v3, p7

    move/from16 v6, p21

    move-object v4, v7

    move-object v14, v8

    move/from16 v7, p24

    move/from16 v8, p25

    .line 8
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDownloadsCategory(Loi/a;Loi/a;Loi/a;Ljava/lang/String;ZZZZ)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 9
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    invoke-direct {v0, v9}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDataCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    invoke-direct {v0, v13, v14}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getStreamingCacheCategory(LO2/e;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v1, p23

    .line 12
    invoke-direct {v0, v1, v11}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPlaybackHistoryCategory(ZZ)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 13
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    invoke-direct {v0, v10}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getContentRestrictionsCategory(Loi/l;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    move-object/from16 v14, p13

    move-object/from16 v7, p16

    goto :goto_1

    :cond_2
    move-object v12, v3

    move-object v13, v4

    if-eqz p1, :cond_1

    .line 15
    invoke-direct {v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getSignedOutAccountPreference()Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 16
    :goto_1
    invoke-direct {v0, v13, v14, v7, v15}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDisplayOptionsCategory(LO2/e;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object/from16 v13, p12

    .line 17
    invoke-static {v0, v13, v3, v1, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDiagnosticsCategory$default(Lcom/apple/android/music/settings2/model/SettingsViewModel;Loi/a;ZILjava/lang/Object;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p1, :cond_3

    move-object/from16 v11, p10

    move-object/from16 v1, p11

    .line 18
    invoke-direct {v0, v11, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getAboutCategory(Loi/q;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_3
    iget-object v1, v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->packageInfo:Landroid/content/pm/PackageInfo;

    const-string v2, "packageInfo"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getVersionPreference(Landroid/content/pm/PackageInfo;)Lcom/apple/android/music/settings2/model/b;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v12
.end method

.method public final getPreferencesStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSignInFinished()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->signInFinished:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getThemeOptions()[LSa/Q;
    .locals 7

    .line 1
    new-instance v0, LSa/Q;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const v2, 0x7f140946

    .line 9
    .line 10
    .line 11
    const-string v3, "getString(...)"

    .line 12
    .line 13
    invoke-static {p0, v2, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-direct {v0, v1, v2, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, LSa/Q;

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const v5, 0x7f140943

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v5, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-direct {v1, v2, v5, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v2, LSa/Q;

    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    const v6, 0x7f140945

    .line 46
    .line 47
    .line 48
    invoke-static {p0, v6, v3}, LJ3/t;->d(Lcom/apple/android/music/settings2/model/SettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-direct {v2, v5, p0, v4}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    filled-new-array {v0, v1, v2}, [LSa/Q;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method public final isAddFavoritesToLibraryEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isAddFavoritesToLibraryEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isAddPlaylistSongsToLibraryEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isAddPlaylistSongsToLibraryEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isListeningHistoryEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isListeningHistoryEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isMediaLibraryReady()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isMediaLibraryReady:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPinsDownloadEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isPinsDownloadEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPinsDownloadRowEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isPinsDownloadRowEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isSpatialAudioAvailable()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioAvailable:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isSpatialAudioConfirmShown()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioConfirmShown:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isSpatialAudioDownloadEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioDownloadEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isSpatialAudioEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final notifyLifecycleStarted(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isLifecycleStarted:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_4

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_crossFadeSummary:LQj/j0;

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readCrossFadeSummary()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioAvailable:LQj/j0;

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readSpatialAudioAvailable()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isSpatialAudioEnabled:LQj/j0;

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readSpatialAudioEnabled()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isListeningHistoryEnabled:LQj/j0;

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readListeningHistoryEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadEnabled:LQj/j0;

    .line 61
    .line 62
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->readPinsDownloadEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 74
    .line 75
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    const/4 v0, 0x0

    .line 86
    const/4 v1, 0x1

    .line 87
    if-nez p1, :cond_1

    .line 88
    .line 89
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 90
    .line 91
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    if-eqz v2, :cond_0

    .line 96
    .line 97
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-ne v2, v1, :cond_0

    .line 104
    .line 105
    move v2, v1

    .line 106
    goto :goto_0

    .line 107
    :cond_0
    move v2, v0

    .line 108
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-interface {p1, v2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isPinsDownloadRowEnabled:LQj/j0;

    .line 116
    .line 117
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Ljava/lang/Boolean;

    .line 122
    .line 123
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-nez p1, :cond_2

    .line 128
    .line 129
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    new-instance v2, Lcom/apple/android/music/settings2/model/SettingsViewModel$r;

    .line 134
    .line 135
    const/4 v3, 0x0

    .line 136
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings2/model/SettingsViewModel$r;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 137
    .line 138
    .line 139
    const/4 v4, 0x3

    .line 140
    invoke-static {p1, v3, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 141
    .line 142
    .line 143
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 144
    .line 145
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-nez p1, :cond_4

    .line 156
    .line 157
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;->_isMediaLibraryReady:LQj/j0;

    .line 158
    .line 159
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    if-eqz p1, :cond_3

    .line 164
    .line 165
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-ne p1, v1, :cond_3

    .line 172
    .line 173
    move v0, v1

    .line 174
    :cond_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_4
    return-void
.end method

.method public final signIn()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/settings2/model/SettingsViewModel$w;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel$w;-><init>(Lcom/apple/android/music/settings2/model/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, LCk/J;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, v1}, LCk/J;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 23
    .line 24
    .line 25
    return-void
.end method
