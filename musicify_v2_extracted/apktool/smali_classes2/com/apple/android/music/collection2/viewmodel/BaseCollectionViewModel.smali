.class public abstract Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/viewmodel/g;
.implements LF7/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$f;,
        Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">",
        "Lcom/apple/android/music/common/BaseViewModel;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;",
        "LF7/q;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00dc\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\"\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0010#\n\u0002\u0008\"\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010$\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\'\u0018\u0000 \u0083\u0003*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0084\u0003\u0085\u0003B3\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0004\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#\u00a2\u0006\u0004\u0008%\u0010&J\r\u0010(\u001a\u00020\'\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008*\u0010\"J\r\u0010+\u001a\u00020\u0013\u00a2\u0006\u0004\u0008+\u0010\"J\u0015\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u001e\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u00101\u001a\u00020\u001e2\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J#\u00106\u001a\u00020\u00132\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001e\u0018\u000103\u00a2\u0006\u0004\u00086\u00107J\u0015\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u001e\u00a2\u0006\u0004\u00089\u0010.J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008>\u0010=J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010;\u001a\u00020?H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008B\u0010\"J\u000f\u0010C\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008C\u0010\"J\u0012\u0010E\u001a\u0004\u0018\u00010DH\u0096@\u00a2\u0006\u0004\u0008E\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0014\u00a2\u0006\u0004\u0008H\u0010IJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010J\u001a\u00028\u0000H\u0014\u00a2\u0006\u0004\u0008K\u0010LJ\u0017\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000MH$\u00a2\u0006\u0004\u0008N\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00028\u0000H$\u00a2\u0006\u0004\u0008R\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010P\u001a\u00028\u0000H$\u00a2\u0006\u0004\u0008U\u0010VJ\'\u0010Y\u001a\u00020\u00192\u0006\u0010P\u001a\u00028\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010WH$\u00a2\u0006\u0004\u0008Y\u0010ZJ\u001d\u0010]\u001a\u0008\u0012\u0004\u0012\u00020\\0[2\u0006\u0010P\u001a\u00028\u0000H$\u00a2\u0006\u0004\u0008]\u0010^J%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0008\u0010P\u001a\u0004\u0018\u00010\u0001H$\u00a2\u0006\u0004\u0008\u001a\u0010_J\u0017\u0010`\u001a\u00020\u001e2\u0006\u0010P\u001a\u00028\u0000H$\u00a2\u0006\u0004\u0008`\u0010aJ\u000f\u0010b\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\u0008b\u0010\u0017J\r\u0010c\u001a\u00020\u0013\u00a2\u0006\u0004\u0008c\u0010\"J\u0019\u0010f\u001a\u00020\u00132\u0008\u0010e\u001a\u0004\u0018\u00010dH\u0016\u00a2\u0006\u0004\u0008f\u0010gJ\r\u0010h\u001a\u00020\u0013\u00a2\u0006\u0004\u0008h\u0010\"J\r\u0010i\u001a\u00020\u0013\u00a2\u0006\u0004\u0008i\u0010\"J\u000f\u0010j\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008j\u0010\"J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008!\u0010.J\u000f\u0010l\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008l\u0010\"J\'\u0010p\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u00192\u0006\u0010o\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008p\u0010qJ\u001f\u0010r\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008r\u0010sJ\u000f\u0010t\u001a\u00020\u0013H\u0014\u00a2\u0006\u0004\u0008t\u0010\"J\u000f\u0010v\u001a\u00020uH\u0016\u00a2\u0006\u0004\u0008v\u0010wJ\u0019\u0010y\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008y\u0010zJ\u001b\u0010|\u001a\u0004\u0018\u00010\u00012\u0008\u0010{\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0004\u0008|\u0010}J\"\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010~2\u0008\u0010{\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0005\u0008\u007f\u0010\u0080\u0001J\u001c\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u0082\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\u0006\u0008\u0083\u0001\u0010\u0084\u0001J&\u0010\u0086\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00010[2\u000e\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010[\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u008a\u0001\u001a\u00030\u0089\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001H\u0016\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u001eH\u0004\u00a2\u0006\u0005\u0008\u008c\u0001\u0010 J#\u0010\u008d\u0001\u001a\u00020\u00132\u0008\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010n\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u008d\u0001\u0010sJ#\u0010\u008e\u0001\u001a\u00020\u00132\u0008\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u008e\u0001\u0010sJ#\u0010\u008f\u0001\u001a\u00020\u00132\u0008\u0010m\u001a\u0004\u0018\u00010\u00012\u0006\u0010x\u001a\u00020\u0019H\u0016\u00a2\u0006\u0005\u0008\u008f\u0001\u0010sJ\u001c\u0010\u0091\u0001\u001a\u00020\u001e2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0001H\u0016\u00a2\u0006\u0005\u0008\u0091\u0001\u0010aJ\u0013\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001H\u0016\u00a2\u0006\u0005\u0008\u0092\u0001\u0010\u0017J\u001b\u0010\u0093\u0001\u001a\u00020\u00132\u0008\u0010m\u001a\u0004\u0018\u00010\u0001H\u0016\u00a2\u0006\u0005\u0008\u0093\u0001\u0010LJ\u001c\u0010\u0096\u0001\u001a\u00020\u00132\u0008\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016\u00a2\u0006\u0006\u0008\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0013H\u0016\u00a2\u0006\u0005\u0008\u0098\u0001\u0010\"J\u0015\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016\u00a2\u0006\u0006\u0008\u009a\u0001\u0010\u009b\u0001J\u0014\u0010\u009c\u0001\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0006\u0008\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0005\u0008\u009f\u0001\u0010&J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\u0008\u0010\u00a1\u0001\u001a\u00030\u00a0\u0001H\u0016\u00a2\u0006\u0006\u0008\u009f\u0001\u0010\u00a2\u0001J\u001c\u0010\u00a5\u0001\u001a\u00020\u00132\u0008\u0010\u00a4\u0001\u001a\u00030\u00a3\u0001H\u0016\u00a2\u0006\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001J\u0011\u0010\u00a7\u0001\u001a\u00020\u0013H\u0016\u00a2\u0006\u0005\u0008\u00a7\u0001\u0010\"J\u001a\u0010\u00a9\u0001\u001a\u00020\u00132\u0007\u0010\u00a8\u0001\u001a\u00020\u001eH\u0016\u00a2\u0006\u0005\u0008\u00a9\u0001\u0010.J\u001b\u0010\u00ab\u0001\u001a\u00020\u00192\u0007\u0010\u00aa\u0001\u001a\u00020\u0001H\u0016\u00a2\u0006\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001J\u001a\u0010\u00ad\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010[H\u0016\u00a2\u0006\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001J\u0011\u0010\u00af\u0001\u001a\u00020\u001eH\u0016\u00a2\u0006\u0005\u0008\u00af\u0001\u0010 J\u0011\u0010\u00b0\u0001\u001a\u00020\u0013H\u0016\u00a2\u0006\u0005\u0008\u00b0\u0001\u0010\"J\u000f\u0010\u00b1\u0001\u001a\u00020\u0013\u00a2\u0006\u0005\u0008\u00b1\u0001\u0010\"J\u0011\u0010\u00b2\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b2\u0001\u0010\"J\u0011\u0010\u00b3\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b3\u0001\u0010\"J\u0011\u0010\u00b4\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b4\u0001\u0010\"J\u0011\u0010\u00b5\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b5\u0001\u0010\"J\u0011\u0010\u00b6\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b6\u0001\u0010\"J\u0011\u0010\u00b7\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b7\u0001\u0010\"J6\u0010\u00bc\u0001\u001a\u00030\u00bb\u00012\u0006\u0010P\u001a\u00020\u00012\u0007\u0010\u00b8\u0001\u001a\u00020\u001e2\u0007\u0010\u00b9\u0001\u001a\u00020\u001e2\u0007\u0010\u00ba\u0001\u001a\u00020\u001eH\u0002\u00a2\u0006\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001J2\u0010\u00c1\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010~2\r\u0010\u00be\u0001\u001a\u0008\u0012\u0004\u0012\u00020\\0[2\u0008\u0010\u00c0\u0001\u001a\u00030\u00bf\u0001H\u0002\u00a2\u0006\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001J\u001c\u0010\u00c3\u0001\u001a\u00020\u001e2\u0008\u0010\u00c0\u0001\u001a\u00030\u00bf\u0001H\u0002\u00a2\u0006\u0006\u0008\u00c3\u0001\u0010\u00c4\u0001J\u001d\u0010\u00c7\u0001\u001a\u00030\u0089\u00012\u0008\u0010\u00c6\u0001\u001a\u00030\u00c5\u0001H\u0002\u00a2\u0006\u0006\u0008\u00c7\u0001\u0010\u00c8\u0001R)\u0010{\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0005\u0008{\u0010\u00c9\u0001\u001a\u0006\u0008\u00ca\u0001\u0010\u00cb\u0001\"\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001R,\u0010\u00ce\u0001\u001a\u0005\u0018\u00010\u00a0\u00018\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ce\u0001\u0010\u00cf\u0001\u001a\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001\"\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001R+\u0010\u00d4\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d4\u0001\u0010\u00c9\u0001\u001a\u0006\u0008\u00d5\u0001\u0010\u00cb\u0001\"\u0006\u0008\u00d6\u0001\u0010\u00cd\u0001R+\u0010\u00d7\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d7\u0001\u0010\u00c9\u0001\u001a\u0006\u0008\u00d8\u0001\u0010\u00cb\u0001\"\u0006\u0008\u00d9\u0001\u0010\u00cd\u0001R&\u0010\u001c\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0005\u0008\u001c\u0010\u00da\u0001\u001a\u0005\u0008\u00db\u0001\u0010\u001d\"\u0006\u0008\u00dc\u0001\u0010\u00dd\u0001R\'\u0010\u00de\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00de\u0001\u0010\u00df\u0001\u001a\u0005\u0008\u00e0\u0001\u0010 \"\u0005\u0008\u00e1\u0001\u0010.R#\u0010\u00e3\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u00e2\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00e3\u0001\u0010\u00e4\u0001\u001a\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001R\'\u0010\u00e7\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00e7\u0001\u0010\u00df\u0001\u001a\u0005\u0008\u00e7\u0001\u0010 \"\u0005\u0008\u00e8\u0001\u0010.R+\u0010\u00e9\u0001\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00e9\u0001\u0010\u00c9\u0001\u001a\u0006\u0008\u00ea\u0001\u0010\u00cb\u0001\"\u0006\u0008\u00eb\u0001\u0010\u00cd\u0001R\'\u0010\u00ec\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00ec\u0001\u0010\u00df\u0001\u001a\u0005\u0008\u00ec\u0001\u0010 \"\u0005\u0008\u00ed\u0001\u0010.R\'\u0010\u00ee\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00ee\u0001\u0010\u00df\u0001\u001a\u0005\u0008\u00ef\u0001\u0010 \"\u0005\u0008\u00f0\u0001\u0010.R*\u0010\u00f1\u0001\u001a\u0004\u0018\u00010\'8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f1\u0001\u0010\u00f2\u0001\u001a\u0005\u0008\u00f3\u0001\u0010)\"\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001R(\u0010\u00f6\u0001\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f6\u0001\u0010\u00da\u0001\u001a\u0005\u0008\u00f7\u0001\u0010\u001d\"\u0006\u0008\u00f8\u0001\u0010\u00dd\u0001R\'\u0010\u00f9\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00f9\u0001\u0010\u00df\u0001\u001a\u0005\u0008\u00f9\u0001\u0010 \"\u0005\u0008\u00fa\u0001\u0010.R\'\u0010\u00fb\u0001\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00fb\u0001\u0010\u00df\u0001\u001a\u0005\u0008\u00fb\u0001\u0010 \"\u0005\u0008\u00fc\u0001\u0010.R4\u0010\u00fe\u0001\u001a\u0004\u0018\u00018\u00002\t\u0010\u00fd\u0001\u001a\u0004\u0018\u00018\u00008\u0016@VX\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00fe\u0001\u0010\u00ff\u0001\u001a\u0005\u0008\u0080\u0002\u0010\u0017\"\u0005\u0008\u0081\u0002\u0010LR+\u0010\u0082\u0002\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0082\u0002\u0010\u00c9\u0001\u001a\u0006\u0008\u0083\u0002\u0010\u00cb\u0001\"\u0006\u0008\u0084\u0002\u0010\u00cd\u0001R&\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u0085\u00028\u0004X\u0084\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0086\u0002\u0010\u0087\u0002\u001a\u0006\u0008\u0088\u0002\u0010\u0089\u0002R\u001e\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0002\u0010\u008c\u0002R#\u0010\u008e\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u008e\u0002\u0010\u008f\u0002\u001a\u0006\u0008\u008e\u0002\u0010\u0090\u0002R \u0010\u0092\u0002\u001a\u00030\u0091\u00028\u0004X\u0084\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0092\u0002\u0010\u0093\u0002\u001a\u0006\u0008\u0094\u0002\u0010\u0095\u0002R\u0018\u0010\u0097\u0002\u001a\u00030\u0096\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0097\u0002\u0010\u0098\u0002R\u0018\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0002\u0010\u009b\u0002R\u0018\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0002\u0010\u009e\u0002R\u001d\u0010\u00a0\u0002\u001a\u00030\u009f\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a0\u0002\u0010\u00a1\u0002\u001a\u0006\u0008\u00a2\u0002\u0010\u00a3\u0002R\u0018\u0010\u00a5\u0002\u001a\u00030\u00a4\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a5\u0002\u0010\u00a6\u0002R\u001d\u0010\u00a8\u0002\u001a\u00030\u00a7\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a8\u0002\u0010\u00a9\u0002\u001a\u0006\u0008\u00aa\u0002\u0010\u00ab\u0002R$\u0010\u00ad\u0002\u001a\n\u0012\u0005\u0012\u00030\u00a3\u00010\u00ac\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00ad\u0002\u0010\u00ae\u0002\u001a\u0006\u0008\u00af\u0002\u0010\u00b0\u0002R\u001e\u0010\u00b1\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u00ac\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b1\u0002\u0010\u00ae\u0002R\u001f\u0010\u00b3\u0002\u001a\n\u0012\u0005\u0012\u00030\u00b2\u00020\u00ac\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b3\u0002\u0010\u00ae\u0002R$\u0010\u00b4\u0002\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020#0~0\u00ac\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0002\u0010\u00ae\u0002R+\u0010\u009c\u0001\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0018\n\u0006\u0008\u009c\u0001\u0010\u00b5\u0002\u001a\u0006\u0008\u00b6\u0002\u0010\u009d\u0001\"\u0006\u0008\u00b7\u0002\u0010\u00b8\u0002R \u0010\u00b9\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008a\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b9\u0002\u0010\u008c\u0002R%\u0010\u00ba\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010#0\u008d\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00ba\u0002\u0010\u008f\u0002\u001a\u0006\u0008\u00bb\u0002\u0010\u0090\u0002R*\u0010\u00c0\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00bc\u00020\u008d\u00028FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00bd\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00bf\u0002\u0010\u0090\u0002R$\u0010\u00c2\u0002\u001a\n\u0012\u0005\u0012\u00030\u00c1\u00020\u008d\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00c2\u0002\u0010\u008f\u0002\u001a\u0006\u0008\u00c3\u0002\u0010\u0090\u0002R\u001e\u0010\u00b9\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b9\u0001\u0010\u008f\u0002R\u0017\u00108\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u00088\u0010\u00df\u0001R\'\u0010\u00c7\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008a\u00028BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00c4\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00c5\u0002\u0010\u00c6\u0002R%\u0010,\u001a\t\u0012\u0004\u0012\u00020\u001e0\u008d\u00028FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u00c8\u0002\u0010\u00be\u0002\u001a\u0005\u0008,\u0010\u0090\u0002R)\u0010\u00c9\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00c9\u0002\u0010\u00ff\u0001\u001a\u0005\u0008\u00ca\u0002\u0010\u0017\"\u0005\u0008\u00cb\u0002\u0010LR?\u0010\u00cd\u0002\u001a\u0018\u0012\u0004\u0012\u00020#\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00190\u00e2\u0001\u0018\u00010\u00cc\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00cd\u0002\u0010\u00ce\u0002\u001a\u0006\u0008\u00cf\u0002\u0010\u00d0\u0002\"\u0006\u0008\u00d1\u0002\u0010\u00d2\u0002R9\u0010\u00d5\u0002\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020#0~0\u00180M8FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u00d3\u0002\u0010\u00be\u0002\u001a\u0005\u0008\u00d4\u0002\u0010OR)\u0010\u00d8\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008a\u00028BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00d6\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00d7\u0002\u0010\u00c6\u0002R)\u0010\u00db\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010T0\u008d\u00028FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00d9\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00da\u0002\u0010\u0090\u0002R(\u0010\u00de\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008a\u00028BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00dc\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00dd\u0002\u0010\u00c6\u0002R(\u0010\u00e0\u0002\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u008d\u00028FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00df\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u008a\u0001\u0010\u0090\u0002R-\u0010\u00e3\u0002\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\\0[0\u008d\u00028BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00e1\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00e2\u0002\u0010\u0090\u0002R/\u0010\u00ea\u0002\u001a\u0011\u0012\u000c\u0012\n\u0012\u0005\u0012\u00030\u00e6\u00020\u00e5\u00020\u00e4\u00028FX\u0086\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00e7\u0002\u0010\u00be\u0002\u001a\u0006\u0008\u00e8\u0002\u0010\u00e9\u0002R\u001c\u0010\u00ec\u0002\u001a\u0005\u0018\u00010\u00eb\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ec\u0002\u0010\u00ed\u0002R\u001c\u0010\u00ee\u0002\u001a\u0005\u0018\u00010\u00eb\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ee\u0002\u0010\u00ed\u0002R\u0018\u0010\u00f0\u0002\u001a\u00030\u00ef\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00f0\u0002\u0010\u00f1\u0002R\u001a\u0010\u00f4\u0002\u001a\u0005\u0018\u00010\u00bb\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00f2\u0002\u0010\u00f3\u0002R)\u0010\u00f7\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0005\u0012\u00030\u00f5\u00020\u00cc\u00020\u008d\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f6\u0002\u0010\u0090\u0002R\u001c\u0010\u00fa\u0002\u001a\n\u0012\u0005\u0012\u00030\u00f8\u00020\u008d\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f9\u0002\u0010\u0090\u0002R\u0018\u0010\u00fc\u0002\u001a\u00030\u00bb\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00fb\u0002\u0010\u00f3\u0002R\u001f\u0010\u00fe\u0002\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020#0~0M8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00fd\u0002\u0010OR \u0010\u0082\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0\u00ff\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0080\u0003\u0010\u0081\u0003\u00a8\u0006\u0086\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "T",
        "Lcom/apple/android/music/common/BaseViewModel;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;",
        "LF7/q;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "pageRenderEvent",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "response",
        "",
        "recordPageResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "currentContainer",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lkotlin/Pair;",
        "",
        "getLibraryItemCounts",
        "()Lkotlin/Pair;",
        "launchMode",
        "()I",
        "",
        "hasNetworkConnection",
        "()Z",
        "reloadData",
        "()V",
        "",
        "trackId",
        "isTrackBlockedOffline",
        "(Ljava/lang/String;)Z",
        "LF9/a;",
        "buildPlayFilter",
        "()LF9/a;",
        "playInAddMusicMode",
        "clearUpsellBanner",
        "isAddMusicMode",
        "setAddMusicMode",
        "(Z)V",
        "LD7/d;",
        "action",
        "dispatchContainer",
        "(LD7/d;)Z",
        "LDh/b;",
        "Lt8/c;",
        "registerCallback",
        "reRegisterDownloadListener",
        "(LDh/b;)V",
        "isTablet",
        "onTabletChanged",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;",
        "e",
        "onContainerRemovedFromLibrary",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V",
        "onTracksRemovedFromLibrary",
        "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;",
        "onTracksOfflineRemoved",
        "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V",
        "onContainerOfflineRemoved",
        "onContainerDownloadsSettled",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "fetchLibraryAttributesFromSource",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "buildResyncQueryCmd",
        "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "fresh",
        "reconcileFromResync",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Landroidx/lifecycle/H;",
        "loadDataFromRepo",
        "()Landroidx/lifecycle/H;",
        "entity",
        "LB7/d;",
        "transformToHeaderMetadata",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;",
        "LA7/a;",
        "transformToFooter",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;",
        "",
        "entityTracks",
        "getTrackCount",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "",
        "LD7/h;",
        "transformToTrackList",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;",
        "hasPlayableTracks",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "peekAutoPlay",
        "consumeAutoPlay",
        "Landroid/os/Bundle;",
        "arguments",
        "withArguments",
        "(Landroid/os/Bundle;)V",
        "startLibraryStateMachine",
        "onNetworkConnectionChanged",
        "refreshData",
        "forceCatalogQuery",
        "refreshState",
        "item",
        "uiIndex",
        "isPlaylistItemRemovedFromLibrary",
        "removeItemFromEntities",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V",
        "addItemToEntities",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "onPageDataSourceInitiated",
        "Ls7/a;",
        "getAppBarLayoutStyle",
        "()Ls7/a;",
        "pos",
        "getItemAtPos",
        "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "id",
        "getItemById",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "getItemIndexesById",
        "(Ljava/lang/String;)Ljava/util/Set;",
        "LD7/s;",
        "rowId",
        "trackPositionOf",
        "(LD7/s;)Ljava/lang/Integer;",
        "rowIds",
        "tracksOfGroup",
        "(Ljava/util/List;)Ljava/util/List;",
        "collection",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "getActionButtonState",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "hasValidData",
        "updateItemInViewModelWhenRemovedFromLibrary",
        "updateItemWithDownloadStateInViewModel",
        "updateItemAtPosition",
        "newItem",
        "updateItemInViewModel",
        "getPreviewPlaybackItem",
        "updatePreviewPlaybackItem",
        "",
        "progress",
        "updatePreviewPlayProgress",
        "(F)V",
        "updateCollectionPageExtraSection",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "getSuggestedSongsImpressionData",
        "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "metricsPageRenderEvent",
        "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "collectionId",
        "isCurrentCollection",
        "",
        "collectionPid",
        "(J)Z",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
        "error",
        "postError",
        "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V",
        "invalidateOptionsMenu",
        "offlineBannerVisible",
        "setOfflineBannerVisible",
        "mediaEntity",
        "getSearchItemPos",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "getSearchResultItems",
        "()Ljava/util/List;",
        "isUserCreatedPlaylist",
        "reloadFromCloudServiceEvent",
        "onUpsellBannerClick",
        "publishContainerState",
        "publishHeader",
        "refreshHeaderAndArtwork",
        "resolveLibraryArtworkIfNeeded",
        "publishFooter",
        "publishActionButton",
        "isUberHeader",
        "motionEnabled",
        "isConnected",
        "Lm7/f;",
        "computeColorScheme",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZZ)Lm7/f;",
        "rows",
        "Lcom/apple/android/music/player/a;",
        "playbackState",
        "findMatchingRowIds",
        "(Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;",
        "isPlayingFromThisCollection",
        "(Lcom/apple/android/music/player/a;)Z",
        "LB7/h;",
        "state",
        "actionButtonFor",
        "(LB7/h;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "setId",
        "(Ljava/lang/String;)V",
        "persistentId",
        "Ljava/lang/Long;",
        "getPersistentId",
        "()Ljava/lang/Long;",
        "setPersistentId",
        "(Ljava/lang/Long;)V",
        "cloudId",
        "getCloudId",
        "setCloudId",
        "url",
        "getUrl",
        "setUrl",
        "I",
        "getLaunchMode",
        "setLaunchMode",
        "(I)V",
        "forceCacheReload",
        "Z",
        "getForceCacheReload",
        "setForceCacheReload",
        "",
        "selectedItemIds",
        "Ljava/util/Set;",
        "getSelectedItemIds",
        "()Ljava/util/Set;",
        "isShowOfflineContentOnly",
        "setShowOfflineContentOnly",
        "highlightedTrackId",
        "getHighlightedTrackId",
        "setHighlightedTrackId",
        "isPlayableOnLoad",
        "setPlayableOnLoad",
        "shouldSyncPlaylistToCloud",
        "getShouldSyncPlaylistToCloud",
        "setShouldSyncPlaylistToCloud",
        "filterByEntity",
        "LF9/a;",
        "getFilterByEntity",
        "setFilterByEntity",
        "(LF9/a;)V",
        "filteredOutItemCount",
        "getFilteredOutItemCount",
        "setFilteredOutItemCount",
        "isContainerSelected",
        "setContainerSelected",
        "isAutomaticPlay",
        "setAutomaticPlay",
        "container",
        "data",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getData",
        "setData",
        "recommendationId",
        "getRecommendationId",
        "setRecommendationId",
        "LF7/J;",
        "autoPlay",
        "LF7/J;",
        "getAutoPlay",
        "()LF7/J;",
        "LQj/j0;",
        "_isPageSettled",
        "LQj/j0;",
        "LQj/x0;",
        "isPageSettled",
        "LQj/x0;",
        "()LQj/x0;",
        "LE7/i;",
        "playbackHelper",
        "LE7/i;",
        "getPlaybackHelper",
        "()LE7/i;",
        "LE7/g;",
        "libraryHelper",
        "LE7/g;",
        "LE7/c;",
        "artworkResolver",
        "LE7/c;",
        "LE7/f;",
        "colorSchemeHelper",
        "LE7/f;",
        "Lk7/d;",
        "classicalHelper",
        "Lk7/d;",
        "getClassicalHelper",
        "()Lk7/d;",
        "LF7/x;",
        "libraryStateMachine",
        "LF7/x;",
        "LB7/e;",
        "headerState",
        "LB7/e;",
        "getHeaderState",
        "()LB7/e;",
        "Landroidx/lifecycle/MutableLiveData;",
        "errorLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getErrorLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "offlineBannerVisibleLiveData",
        "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;",
        "loadTrigger",
        "selectedItemStateLiveData",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "getMetricsPageRenderEvent",
        "setMetricsPageRenderEvent",
        "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V",
        "_upsellBannerTitle",
        "upsellBannerTitle",
        "getUpsellBannerTitle",
        "LD7/e;",
        "nowPlaying$delegate",
        "Lai/k;",
        "getNowPlaying",
        "nowPlaying",
        "LD7/f;",
        "queueCapabilityState",
        "getQueueCapabilityState",
        "_isAddMusicMode$delegate",
        "get_isAddMusicMode",
        "()LQj/j0;",
        "_isAddMusicMode",
        "isAddMusicMode$delegate",
        "itemPreviewed",
        "getItemPreviewed",
        "setItemPreviewed",
        "",
        "idsToIndex",
        "Ljava/util/Map;",
        "getIdsToIndex",
        "()Ljava/util/Map;",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
        "result$delegate",
        "getResult",
        "result",
        "_footerData$delegate",
        "get_footerData",
        "_footerData",
        "footerData$delegate",
        "getFooterData",
        "footerData",
        "_actionButtonState$delegate",
        "get_actionButtonState",
        "_actionButtonState",
        "actionButtonState$delegate",
        "actionButtonState",
        "trackDisplayItems$delegate",
        "getTrackDisplayItems",
        "trackDisplayItems",
        "LQj/g;",
        "Landroidx/paging/W;",
        "LD7/p;",
        "trackListFlow$delegate",
        "getTrackListFlow",
        "()LQj/g;",
        "trackListFlow",
        "LNj/r0;",
        "cloudResyncJob",
        "LNj/r0;",
        "libraryArtworkJob",
        "LNj/D;",
        "coroutineExceptionHandler",
        "LNj/D;",
        "getArtworkColorScheme",
        "()Lm7/f;",
        "artworkColorScheme",
        "LD7/u;",
        "getTrackStates",
        "trackStates",
        "LB7/i;",
        "getContainerState",
        "containerState",
        "getColorScheme",
        "colorScheme",
        "getSelectedTrackIds",
        "selectedTrackIds",
        "LQj/n0;",
        "getContainerLibraryAttributes",
        "()LQj/n0;",
        "containerLibraryAttributes",
        "Companion",
        "g",
        "f",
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

.field public static final Companion:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$f;

.field private static final TAG:Ljava/lang/String; = "BaseCollectionViewModel"


# instance fields
.field private final _actionButtonState$delegate:Lai/k;

.field private final _footerData$delegate:Lai/k;

.field private final _isAddMusicMode$delegate:Lai/k;

.field private final _isPageSettled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _upsellBannerTitle:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final actionButtonState$delegate:Lai/k;

.field private final artworkResolver:LE7/c;

.field private final autoPlay:LF7/J;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF7/J<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final classicalHelper:Lk7/d;

.field private cloudId:Ljava/lang/String;

.field private cloudResyncJob:LNj/r0;

.field private final colorSchemeHelper:LE7/f;

.field private final coroutineExceptionHandler:LNj/D;

.field private data:Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private final errorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
            ">;"
        }
    .end annotation
.end field

.field private filterByEntity:LF9/a;

.field private filteredOutItemCount:I

.field private final footerData$delegate:Lai/k;

.field private forceCacheReload:Z

.field private final headerState:LB7/e;

.field private highlightedTrackId:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private final isAddMusicMode$delegate:Lai/k;

.field private isAutomaticPlay:Z

.field private isContainerSelected:Z

.field private final isPageSettled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isPlayableOnLoad:Z

.field private isShowOfflineContentOnly:Z

.field private isTablet:Z

.field private itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private launchMode:I

.field private libraryArtworkJob:LNj/r0;

.field private final libraryHelper:LE7/g;

.field private final libraryStateMachine:LF7/x;

.field private final loadTrigger:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;",
            ">;"
        }
    .end annotation
.end field

.field private metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

.field private final motionEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final nowPlaying$delegate:Lai/k;

.field private final offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private persistentId:Ljava/lang/Long;

.field private final playbackHelper:LE7/i;

.field private final queueCapabilityState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LD7/f;",
            ">;"
        }
    .end annotation
.end field

.field private recommendationId:Ljava/lang/String;

.field private final result$delegate:Lai/k;

.field private final selectedItemIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedItemStateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private shouldSyncPlaylistToCloud:Z

.field private final trackDisplayItems$delegate:Lai/k;

.field private final trackListFlow$delegate:Lai/k;

.field private final upsellBannerTitle:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->Companion:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$f;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "activityLevelAttributesReaderInterface"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v1, "playerLevelAttributesReaderInterface"

    .line 8
    .line 9
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "notifyActivityOfChanges"

    .line 13
    .line 14
    invoke-static {p4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 p1, 0x0

    .line 21
    .line 22
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->persistentId:Ljava/lang/Long;

    .line 27
    .line 28
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemIds:Ljava/util/Set;

    .line 34
    .line 35
    new-instance p2, LF7/J;

    .line 36
    .line 37
    invoke-direct {p2}, LF7/J;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->autoPlay:LF7/J;

    .line 41
    .line 42
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-static {p2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_isPageSettled:LQj/j0;

    .line 49
    .line 50
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPageSettled:LQj/x0;

    .line 55
    .line 56
    new-instance p2, LE7/i;

    .line 57
    .line 58
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->playbackHelper:LE7/i;

    .line 62
    .line 63
    sget-object p2, LE7/g;->a:LE7/g;

    .line 64
    .line 65
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryHelper:LE7/g;

    .line 66
    .line 67
    new-instance p2, LE7/c;

    .line 68
    .line 69
    const/4 p3, 0x0

    .line 70
    invoke-direct {p2, p3}, LE7/c;-><init>(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->artworkResolver:LE7/c;

    .line 74
    .line 75
    new-instance p4, LE7/f;

    .line 76
    .line 77
    invoke-direct {p4, p2}, LE7/f;-><init>(LE7/c;)V

    .line 78
    .line 79
    .line 80
    iput-object p4, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->colorSchemeHelper:LE7/f;

    .line 81
    .line 82
    new-instance p2, Lk7/e;

    .line 83
    .line 84
    invoke-direct {p2}, Lk7/e;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->classicalHelper:Lk7/d;

    .line 88
    .line 89
    new-instance p2, LF7/x;

    .line 90
    .line 91
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    invoke-direct {p2, p4, p0}, LF7/x;-><init>(Lu3/a;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V

    .line 96
    .line 97
    .line 98
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 99
    .line 100
    new-instance p2, LB7/e;

    .line 101
    .line 102
    sget p4, Lm7/f;->k:I

    .line 103
    .line 104
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 105
    .line 106
    .line 107
    move-result-object p4

    .line 108
    invoke-direct {p2, p4}, LB7/e;-><init>(Lm7/f;)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->headerState:LB7/e;

    .line 112
    .line 113
    new-instance p2, Landroidx/lifecycle/MutableLiveData;

    .line 114
    .line 115
    invoke-direct {p2}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 119
    .line 120
    new-instance p2, Landroidx/lifecycle/MutableLiveData;

    .line 121
    .line 122
    invoke-direct {p2}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 126
    .line 127
    new-instance p2, Landroidx/lifecycle/MutableLiveData;

    .line 128
    .line 129
    sget-object p4, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$b;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$b;

    .line 130
    .line 131
    invoke-direct {p2, p4}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->loadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 135
    .line 136
    new-instance p2, Landroidx/lifecycle/MutableLiveData;

    .line 137
    .line 138
    invoke-static {p1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-direct {p2, p1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 146
    .line 147
    iput-object p5, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 148
    .line 149
    invoke-static {p3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_upsellBannerTitle:LQj/j0;

    .line 154
    .line 155
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->upsellBannerTitle:LQj/x0;

    .line 160
    .line 161
    new-instance p1, LF7/f;

    .line 162
    .line 163
    invoke-direct {p1, p0, v0}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 164
    .line 165
    .line 166
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->nowPlaying$delegate:Lai/k;

    .line 171
    .line 172
    sget-object p1, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    sget-object p1, Lcom/apple/android/music/player/e;->k:LQj/l0;

    .line 178
    .line 179
    sget-object p2, Lcom/apple/android/music/player/e;->i:LQj/l0;

    .line 180
    .line 181
    new-instance p4, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$i;

    .line 182
    .line 183
    const/4 p5, 0x3

    .line 184
    invoke-direct {p4, p5, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 185
    .line 186
    .line 187
    new-instance p5, LQj/f0;

    .line 188
    .line 189
    invoke-direct {p5, p1, p2, p4}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 190
    .line 191
    .line 192
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 193
    .line 194
    invoke-static {p5, p1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    const/4 p4, 0x2

    .line 207
    invoke-static {p4}, LQj/u0$a;->a(I)LQj/w0;

    .line 208
    .line 209
    .line 210
    move-result-object p5

    .line 211
    sget-object v1, LD7/f;->c:LD7/f;

    .line 212
    .line 213
    invoke-static {p1, p2, p5, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->queueCapabilityState:LQj/x0;

    .line 218
    .line 219
    sget-object p1, Lja/u0;->a:Lja/u0;

    .line 220
    .line 221
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    invoke-static {}, Lja/u0;->l()LQj/b0;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-static {p4}, LQj/u0$a;->a(I)LQj/w0;

    .line 233
    .line 234
    .line 235
    move-result-object p5

    .line 236
    invoke-static {}, Lja/u0;->c()Z

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-static {p1, p2, p5, v1}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->motionEnabled:LQj/x0;

    .line 249
    .line 250
    new-instance p1, LF7/i;

    .line 251
    .line 252
    invoke-direct {p1, v0}, LF7/i;-><init>(I)V

    .line 253
    .line 254
    .line 255
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_isAddMusicMode$delegate:Lai/k;

    .line 260
    .line 261
    new-instance p1, LF7/j;

    .line 262
    .line 263
    invoke-direct {p1, p0, v0}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 264
    .line 265
    .line 266
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode$delegate:Lai/k;

    .line 271
    .line 272
    new-instance p1, LBa/i;

    .line 273
    .line 274
    const/4 p2, 0x1

    .line 275
    invoke-direct {p1, p0, p2}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 276
    .line 277
    .line 278
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->result$delegate:Lai/k;

    .line 283
    .line 284
    new-instance p1, LF7/k;

    .line 285
    .line 286
    invoke-direct {p1, v0}, LF7/k;-><init>(I)V

    .line 287
    .line 288
    .line 289
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_footerData$delegate:Lai/k;

    .line 294
    .line 295
    new-instance p1, LF7/l;

    .line 296
    .line 297
    invoke-direct {p1, p0, v0}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 298
    .line 299
    .line 300
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->footerData$delegate:Lai/k;

    .line 305
    .line 306
    new-instance p1, LF7/m;

    .line 307
    .line 308
    invoke-direct {p1, p0, v0}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 309
    .line 310
    .line 311
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_actionButtonState$delegate:Lai/k;

    .line 316
    .line 317
    new-instance p1, LF7/n;

    .line 318
    .line 319
    invoke-direct {p1, p0, v0}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 320
    .line 321
    .line 322
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->actionButtonState$delegate:Lai/k;

    .line 327
    .line 328
    new-instance p1, LF7/o;

    .line 329
    .line 330
    invoke-direct {p1, p0, v0}, LF7/o;-><init>(Ljava/lang/Object;I)V

    .line 331
    .line 332
    .line 333
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackDisplayItems$delegate:Lai/k;

    .line 338
    .line 339
    new-instance p1, LF7/p;

    .line 340
    .line 341
    invoke-direct {p1, p0, v0}, LF7/p;-><init>(Ljava/lang/Object;I)V

    .line 342
    .line 343
    .line 344
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackListFlow$delegate:Lai/k;

    .line 349
    .line 350
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 351
    .line 352
    new-instance p2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$l;

    .line 353
    .line 354
    invoke-direct {p2, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 355
    .line 356
    .line 357
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->coroutineExceptionHandler:LNj/D;

    .line 358
    .line 359
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    new-instance p5, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;

    .line 364
    .line 365
    invoke-direct {p5, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 366
    .line 367
    .line 368
    invoke-static {p1, p2, p3, p5, p4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 369
    .line 370
    .line 371
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    new-instance p5, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$b;

    .line 376
    .line 377
    invoke-direct {p5, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$b;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 378
    .line 379
    .line 380
    invoke-static {p1, p2, p3, p5, p4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 381
    .line 382
    .line 383
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    new-instance p5, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$c;

    .line 388
    .line 389
    invoke-direct {p5, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$c;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 390
    .line 391
    .line 392
    invoke-static {p1, p2, p3, p5, p4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 393
    .line 394
    .line 395
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    new-instance p5, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$d;

    .line 400
    .line 401
    invoke-direct {p5, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$d;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 402
    .line 403
    .line 404
    invoke-static {p1, p2, p3, p5, p4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 405
    .line 406
    .line 407
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    sget-object p5, LXj/b;->b:LXj/b;

    .line 412
    .line 413
    invoke-virtual {p5, p2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 414
    .line 415
    .line 416
    move-result-object p2

    .line 417
    new-instance p5, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$e;

    .line 418
    .line 419
    invoke-direct {p5, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$e;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 420
    .line 421
    .line 422
    invoke-static {p1, p2, p3, p5, p4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 423
    .line 424
    .line 425
    return-void
.end method

.method private static final _actionButtonState_delegate$lambda$8(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/j0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-static {p0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final _footerData_delegate$lambda$6()LQj/j0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method private static final _isAddMusicMode_delegate$lambda$1()LQj/j0;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static final synthetic access$findMatchingRowIds(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->findMatchingRowIds(Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getArtworkResolver$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LE7/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->artworkResolver:LE7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getContainerLibraryAttributes(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/n0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getContainerLibraryAttributes()LQj/n0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getLibraryStateMachine$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LF7/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadTrigger$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->loadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_upsellBannerTitle$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_upsellBannerTitle:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isPlayingFromThisCollection(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/player/a;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPlayingFromThisCollection(Lcom/apple/android/music/player/a;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$publishActionButton(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishActionButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$publishContainerState(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishContainerState()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$publishFooter(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishFooter()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$publishHeader(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishHeader()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$refreshHeaderAndArtwork(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshHeaderAndArtwork()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final actionButtonFor(LB7/h;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryHelper:LE7/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const-string v0, "displayState"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const v2, 0x7f140227

    .line 21
    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 26
    .line 27
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 28
    .line 29
    invoke-direct {p0, p1, v2, v0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const/4 v3, 0x1

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-ne p0, v3, :cond_1

    .line 47
    .line 48
    move p0, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move p0, v0

    .line 51
    :goto_0
    if-nez p0, :cond_2

    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 54
    .line 55
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 56
    .line 57
    invoke-direct {p0, p1, v2, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    if-nez v1, :cond_3

    .line 62
    .line 63
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 64
    .line 65
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 66
    .line 67
    invoke-direct {p0, p1, v2, v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_3
    sget-object p0, LB7/h$e;->a:LB7/h$e;

    .line 72
    .line 73
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_4

    .line 78
    .line 79
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 80
    .line 81
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 82
    .line 83
    invoke-direct {p0, p1, v2, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    sget-object p0, LB7/h$c;->a:LB7/h$c;

    .line 88
    .line 89
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    const v4, 0x7f140229

    .line 94
    .line 95
    .line 96
    if-eqz p0, :cond_5

    .line 97
    .line 98
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 99
    .line 100
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOAD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 101
    .line 102
    invoke-direct {p0, p1, v4, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    sget-object p0, LB7/h$b;->a:LB7/h$b;

    .line 107
    .line 108
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_6

    .line 113
    .line 114
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 115
    .line 116
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 117
    .line 118
    invoke-direct {p0, p1, v4, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    sget-object p0, LB7/h$a;->a:LB7/h$a;

    .line 123
    .line 124
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    if-eqz p0, :cond_7

    .line 129
    .line 130
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 131
    .line 132
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 133
    .line 134
    const v0, 0x7f14022a

    .line 135
    .line 136
    .line 137
    invoke-direct {p0, p1, v0, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_7
    sget-object p0, LB7/h$d;->a:LB7/h$d;

    .line 142
    .line 143
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    if-eqz p0, :cond_8

    .line 148
    .line 149
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 150
    .line 151
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->LOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 152
    .line 153
    invoke-direct {p0, p1, v2, v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 154
    .line 155
    .line 156
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    return-object p0

    .line 163
    :cond_8
    new-instance p0, Lai/n;

    .line 164
    .line 165
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 166
    .line 167
    .line 168
    throw p0
.end method

.method private static final actionButtonState_delegate$lambda$9(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->get_actionButtonState()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->result_delegate$lambda$5$lambda$4(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackDisplayItems_delegate$lambda$14(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final computeColorScheme(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZZ)Lm7/f;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_d

    .line 17
    .line 18
    sget-object v1, Lm7/c;->g:Lm7/c$a;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget-object v1, Lja/c;->X:Lai/t;

    .line 24
    .line 25
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, LQj/x0;

    .line 30
    .line 31
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    goto/16 :goto_7

    .line 44
    .line 45
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->colorSchemeHelper:LE7/f;

    .line 46
    .line 47
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    const-string v2, "entity"

    .line 57
    .line 58
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-eqz p2, :cond_1

    .line 62
    .line 63
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 67
    .line 68
    :goto_0
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iget-object p0, p0, LE7/f;->a:LE7/c;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 78
    .line 79
    invoke-virtual {p1, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {p0, p1, v0, v5, p4}, LE7/c;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)LE7/c$c;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    iget-object v6, v6, LE7/c$c;->a:Ljava/lang/String;

    .line 88
    .line 89
    if-eqz v6, :cond_2

    .line 90
    .line 91
    if-eqz p3, :cond_2

    .line 92
    .line 93
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-lez v7, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    move-object v6, v3

    .line 101
    :goto_1
    if-eqz v6, :cond_4

    .line 102
    .line 103
    if-eqz v5, :cond_3

    .line 104
    .line 105
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    if-nez v5, :cond_5

    .line 110
    .line 111
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {p1, v4, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    goto :goto_2

    .line 120
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {p1, v4, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    :cond_5
    :goto_2
    if-eqz v5, :cond_6

    .line 129
    .line 130
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->getColor()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    goto :goto_3

    .line 135
    :cond_6
    move-object v4, v3

    .line 136
    :goto_3
    xor-int/2addr v0, p2

    .line 137
    if-eqz v4, :cond_7

    .line 138
    .line 139
    goto :goto_6

    .line 140
    :cond_7
    if-nez p2, :cond_8

    .line 141
    .line 142
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_8
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 146
    .line 147
    :goto_4
    invoke-virtual {p1, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-static {p1, v0, v4}, LE7/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)LE7/c$a;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p0, p1, p2, v4, p4}, LE7/c;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)LE7/c$c;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    iget-object p0, p0, LE7/c$c;->a:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz p0, :cond_9

    .line 162
    .line 163
    if-eqz p3, :cond_9

    .line 164
    .line 165
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-lez p1, :cond_9

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_9
    move-object p0, v3

    .line 173
    :goto_5
    if-eqz p0, :cond_a

    .line 174
    .line 175
    iget-object v4, v0, LE7/c$a;->a:Ljava/lang/String;

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_a
    iget-object v4, v0, LE7/c$a;->b:Ljava/lang/String;

    .line 179
    .line 180
    :goto_6
    if-nez v4, :cond_b

    .line 181
    .line 182
    sget p0, Lm7/f;->k:I

    .line 183
    .line 184
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    return-object p0

    .line 189
    :cond_b
    sget p0, Lm7/f;->k:I

    .line 190
    .line 191
    if-eqz v2, :cond_c

    .line 192
    .line 193
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    :cond_c
    invoke-static {v1, v4, v3}, Lm7/f$a;->c(Landroid/content/Context;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Lm7/f;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    return-object p0

    .line 202
    :cond_d
    :goto_7
    sget p0, Lm7/f;->k:I

    .line 203
    .line 204
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->footerData_delegate$lambda$7(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->actionButtonState_delegate$lambda$9(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()LQj/j0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_footerData_delegate$lambda$6()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic fetchLibraryAttributesFromSource$suspendImpl(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">(",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method private final findMatchingRowIds(Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LD7/h;",
            ">;",
            "Lcom/apple/android/music/player/a;",
            ")",
            "Ljava/util/Set<",
            "LD7/s;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p2, Lcom/apple/android/music/player/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Iterable;

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_5

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, LD7/h;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    iget-object v4, v1, LD7/h;->a:LD7/s;

    .line 31
    .line 32
    iget-object v4, v4, LD7/s;->a:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    move v4, v3

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v4, v2

    .line 43
    :goto_1
    iget-object v5, p2, Lcom/apple/android/music/player/a;->e:Ljava/lang/Long;

    .line 44
    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    iget-object v6, v1, LD7/h;->c:LD7/n;

    .line 48
    .line 49
    iget-object v6, v6, LD7/n;->b:Ljava/lang/Long;

    .line 50
    .line 51
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    move v2, v3

    .line 58
    :cond_2
    iget-object v1, v1, LD7/h;->a:LD7/s;

    .line 59
    .line 60
    if-nez v4, :cond_4

    .line 61
    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    const/4 v1, 0x0

    .line 66
    :cond_4
    :goto_2
    if-eqz v1, :cond_0

    .line 67
    .line 68
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_5
    return-object v0
.end method

.method private static final footerData_delegate$lambda$7(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->get_footerData()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode_delegate$lambda$2(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getContainerLibraryAttributes()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 2
    .line 3
    iget-object p0, p0, LF7/x;->j:LQj/k0;

    .line 4
    .line 5
    return-object p0
.end method

.method private final getTrackDisplayItems()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/List<",
            "LD7/h;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackDisplayItems$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/x0;

    .line 8
    .line 9
    return-object p0
.end method

.method private final get_actionButtonState()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_actionButtonState$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/j0;

    .line 8
    .line 9
    return-object p0
.end method

.method private final get_footerData()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "LA7/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_footerData$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/j0;

    .line 8
    .line 9
    return-object p0
.end method

.method private final get_isAddMusicMode()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_isAddMusicMode$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/j0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackListFlow_delegate$lambda$15(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lkotlin/Pair;Lkotlin/Pair;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackDisplayItems_delegate$lambda$14$lambda$11(Lkotlin/Pair;Lkotlin/Pair;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final isAddMusicMode_delegate$lambda$2(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->get_isAddMusicMode()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final isPlayingFromThisCollection(Lcom/apple/android/music/player/a;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v1, p1, Lcom/apple/android/music/player/a;->c:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    :cond_1
    move v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move v1, v0

    .line 37
    :goto_0
    iget-object p1, p1, Lcom/apple/android/music/player/a;->d:Ljava/lang/Long;

    .line 38
    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    move p0, v2

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move p0, v0

    .line 54
    :goto_1
    if-nez v1, :cond_5

    .line 55
    .line 56
    if-eqz p0, :cond_4

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    return v0

    .line 60
    :cond_5
    :goto_2
    return v2
.end method

.method public static synthetic j(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->result_delegate$lambda$5(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->startLibraryStateMachine$lambda$19(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l()LQj/j0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_isAddMusicMode_delegate$lambda$1()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic m(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/j0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_actionButtonState_delegate$lambda$8(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->nowPlaying_delegate$lambda$0(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final nowPlaying_delegate$lambda$0(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getTrackDisplayItems()LQj/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    new-instance v4, LQj/f0;

    .line 14
    .line 15
    invoke-direct {v4, v0, v1, v2}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    invoke-static {v4, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/4 v1, 0x2

    .line 33
    invoke-static {v1}, LQj/u0$a;->a(I)LQj/w0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, p0, v1, v3}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method private final publishActionButton()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->get_actionButtonState()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {v0, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final publishContainerState()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishHeader()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishFooter()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishActionButton()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final publishFooter()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->get_footerData()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->transformToFooter(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    invoke-interface {v0, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private final publishHeader()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v3, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->artworkResolver:LE7/c;

    .line 12
    .line 13
    iget-boolean v4, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isTablet:Z

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    if-eqz v4, :cond_2

    .line 19
    .line 20
    :cond_1
    const/4 v4, 0x0

    .line 21
    goto :goto_2

    .line 22
    :cond_2
    instance-of v4, v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 23
    .line 24
    if-eqz v4, :cond_4

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_4

    .line 31
    .line 32
    invoke-static {v2}, LE7/c;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_3

    .line 37
    .line 38
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 39
    .line 40
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-nez v5, :cond_3

    .line 53
    .line 54
    if-eqz v4, :cond_1

    .line 55
    .line 56
    :cond_3
    :goto_0
    move v4, v1

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    instance-of v4, v2, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 59
    .line 60
    if-nez v4, :cond_6

    .line 61
    .line 62
    instance-of v4, v2, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 63
    .line 64
    if-eqz v4, :cond_5

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_5
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 68
    .line 69
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v5, :cond_3

    .line 82
    .line 83
    if-eqz v4, :cond_1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_6
    :goto_1
    invoke-static {v2}, LE7/c;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    :goto_2
    iget-object v5, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->motionEnabled:LQj/x0;

    .line 91
    .line 92
    invoke-interface {v5}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    invoke-direct {v0, v2, v4, v5, v6}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->computeColorScheme(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZZ)Lm7/f;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    iget-object v8, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->headerState:LB7/e;

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->transformToHeaderMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    iget-object v0, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->artworkResolver:LE7/c;

    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    const-string v10, "colorScheme"

    .line 122
    .line 123
    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    xor-int/lit8 v10, v4, 0x1

    .line 127
    .line 128
    if-nez v4, :cond_7

    .line 129
    .line 130
    sget-object v11, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_7
    sget-object v11, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 134
    .line 135
    :goto_3
    invoke-virtual {v2, v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    if-eqz v4, :cond_8

    .line 140
    .line 141
    sget-object v12, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_8
    sget-object v12, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 145
    .line 146
    :goto_4
    invoke-static {v2}, LE7/c;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    const/4 v14, 0x0

    .line 151
    if-eqz v13, :cond_13

    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    move/from16 v16, v4

    .line 158
    .line 159
    if-eqz v13, :cond_12

    .line 160
    .line 161
    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    .line 162
    .line 163
    .line 164
    move-result-wide v3

    .line 165
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 166
    .line 167
    .line 168
    move-result-object v13

    .line 169
    if-eqz v13, :cond_9

    .line 170
    .line 171
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 172
    .line 173
    .line 174
    move-result-object v13

    .line 175
    goto :goto_5

    .line 176
    :cond_9
    move-object v13, v14

    .line 177
    :goto_5
    if-eqz v13, :cond_a

    .line 178
    .line 179
    invoke-interface {v13, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v17

    .line 183
    check-cast v17, Ljava/lang/String;

    .line 184
    .line 185
    move-object/from16 v15, v17

    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_a
    move-object v15, v14

    .line 189
    :goto_6
    if-eqz v13, :cond_b

    .line 190
    .line 191
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 192
    .line 193
    invoke-interface {v13, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    check-cast v1, Ljava/lang/String;

    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_b
    move-object v1, v14

    .line 201
    :goto_7
    if-eqz v15, :cond_c

    .line 202
    .line 203
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 204
    .line 205
    .line 206
    move-result v13

    .line 207
    if-nez v13, :cond_d

    .line 208
    .line 209
    :cond_c
    if-eqz v1, :cond_14

    .line 210
    .line 211
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 212
    .line 213
    .line 214
    move-result v13

    .line 215
    if-nez v13, :cond_d

    .line 216
    .line 217
    goto :goto_c

    .line 218
    :cond_d
    iget-object v13, v0, LE7/c;->a:Loi/l;

    .line 219
    .line 220
    if-eqz v15, :cond_f

    .line 221
    .line 222
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 223
    .line 224
    .line 225
    move-result v18

    .line 226
    if-nez v18, :cond_e

    .line 227
    .line 228
    goto :goto_9

    .line 229
    :cond_e
    invoke-static {v3, v4, v15, v12}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    invoke-interface {v13, v15}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v15

    .line 237
    check-cast v15, Ljava/lang/String;

    .line 238
    .line 239
    if-eqz v15, :cond_f

    .line 240
    .line 241
    new-instance v1, LE7/c$c;

    .line 242
    .line 243
    sget-object v3, LE7/c$b;->LIBRARY:LE7/c$b;

    .line 244
    .line 245
    invoke-direct {v1, v15, v3}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 246
    .line 247
    .line 248
    :goto_8
    move/from16 v3, v16

    .line 249
    .line 250
    goto :goto_e

    .line 251
    :cond_f
    :goto_9
    sget-object v15, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 252
    .line 253
    if-eq v12, v15, :cond_11

    .line 254
    .line 255
    if-eqz v1, :cond_11

    .line 256
    .line 257
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 258
    .line 259
    .line 260
    move-result v18

    .line 261
    if-nez v18, :cond_10

    .line 262
    .line 263
    goto :goto_b

    .line 264
    :cond_10
    invoke-static {v3, v4, v1, v15}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v13, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    check-cast v1, Ljava/lang/String;

    .line 273
    .line 274
    if-eqz v1, :cond_11

    .line 275
    .line 276
    new-instance v3, LE7/c$c;

    .line 277
    .line 278
    sget-object v4, LE7/c$b;->LIBRARY:LE7/c$b;

    .line 279
    .line 280
    invoke-direct {v3, v1, v4}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 281
    .line 282
    .line 283
    :goto_a
    move-object v1, v3

    .line 284
    goto :goto_8

    .line 285
    :cond_11
    :goto_b
    new-instance v1, LE7/c$c;

    .line 286
    .line 287
    sget-object v3, LE7/c$b;->LIBRARY:LE7/c$b;

    .line 288
    .line 289
    invoke-direct {v1, v14, v3}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 290
    .line 291
    .line 292
    goto :goto_8

    .line 293
    :cond_12
    new-instance v1, LE7/c$c;

    .line 294
    .line 295
    sget-object v3, LE7/c$b;->LIBRARY:LE7/c$b;

    .line 296
    .line 297
    invoke-direct {v1, v14, v3}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 298
    .line 299
    .line 300
    goto :goto_8

    .line 301
    :cond_13
    move/from16 v16, v4

    .line 302
    .line 303
    :cond_14
    :goto_c
    if-nez v16, :cond_15

    .line 304
    .line 305
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 306
    .line 307
    goto :goto_d

    .line 308
    :cond_15
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 309
    .line 310
    :goto_d
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    const/4 v3, 0x1

    .line 315
    invoke-virtual {v2, v1, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    new-instance v3, LE7/c$c;

    .line 320
    .line 321
    sget-object v4, LE7/c$b;->CATALOG:LE7/c$b;

    .line 322
    .line 323
    invoke-direct {v3, v1, v4}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 324
    .line 325
    .line 326
    goto :goto_a

    .line 327
    :goto_e
    invoke-virtual {v0, v2, v3, v11, v6}, LE7/c;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)LE7/c$c;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    iget-object v6, v4, LE7/c$c;->a:Ljava/lang/String;

    .line 332
    .line 333
    if-eqz v6, :cond_16

    .line 334
    .line 335
    if-eqz v5, :cond_16

    .line 336
    .line 337
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-lez v5, :cond_16

    .line 342
    .line 343
    goto :goto_f

    .line 344
    :cond_16
    move-object v6, v14

    .line 345
    :goto_f
    invoke-static {v2, v10, v11}, LE7/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)LE7/c$a;

    .line 346
    .line 347
    .line 348
    move-result-object v5

    .line 349
    iget-object v10, v5, LE7/c$a;->b:Ljava/lang/String;

    .line 350
    .line 351
    if-eqz v10, :cond_17

    .line 352
    .line 353
    invoke-static {v10}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 354
    .line 355
    .line 356
    move-result v10

    .line 357
    invoke-static {v10}, LF3/m;->c(I)J

    .line 358
    .line 359
    .line 360
    move-result-wide v14

    .line 361
    new-instance v10, LV0/y;

    .line 362
    .line 363
    invoke-direct {v10, v14, v15}, LV0/y;-><init>(J)V

    .line 364
    .line 365
    .line 366
    goto :goto_10

    .line 367
    :cond_17
    const/4 v10, 0x0

    .line 368
    :goto_10
    if-eqz v6, :cond_18

    .line 369
    .line 370
    iget-object v4, v4, LE7/c$c;->b:LE7/c$b;

    .line 371
    .line 372
    goto :goto_11

    .line 373
    :cond_18
    iget-object v4, v1, LE7/c$c;->b:LE7/c$b;

    .line 374
    .line 375
    :goto_11
    if-eqz v3, :cond_1b

    .line 376
    .line 377
    if-eqz v6, :cond_1a

    .line 378
    .line 379
    if-eqz v11, :cond_19

    .line 380
    .line 381
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 382
    .line 383
    .line 384
    move-result-object v14

    .line 385
    if-nez v14, :cond_1c

    .line 386
    .line 387
    :cond_19
    sget-object v14, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 388
    .line 389
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 390
    .line 391
    .line 392
    move-result-object v14

    .line 393
    const/4 v15, 0x1

    .line 394
    invoke-virtual {v2, v14, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 395
    .line 396
    .line 397
    move-result-object v14

    .line 398
    goto :goto_12

    .line 399
    :cond_1a
    const/4 v15, 0x1

    .line 400
    sget-object v14, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 401
    .line 402
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 403
    .line 404
    .line 405
    move-result-object v14

    .line 406
    invoke-virtual {v2, v14, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 407
    .line 408
    .line 409
    move-result-object v14

    .line 410
    goto :goto_12

    .line 411
    :cond_1b
    const/4 v14, 0x0

    .line 412
    :cond_1c
    :goto_12
    iget-boolean v15, v7, Lm7/c;->c:Z

    .line 413
    .line 414
    iget-object v1, v1, LE7/c$c;->a:Ljava/lang/String;

    .line 415
    .line 416
    if-eqz v6, :cond_20

    .line 417
    .line 418
    if-eqz v11, :cond_1e

    .line 419
    .line 420
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    if-nez v0, :cond_1d

    .line 425
    .line 426
    goto :goto_13

    .line 427
    :cond_1d
    move-object v1, v0

    .line 428
    :cond_1e
    :goto_13
    iget-object v0, v5, LE7/c$a;->a:Ljava/lang/String;

    .line 429
    .line 430
    if-eqz v0, :cond_1f

    .line 431
    .line 432
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 433
    .line 434
    .line 435
    move-result v0

    .line 436
    invoke-static {v0}, LF3/m;->c(I)J

    .line 437
    .line 438
    .line 439
    move-result-wide v10

    .line 440
    new-instance v0, LV0/y;

    .line 441
    .line 442
    invoke-direct {v0, v10, v11}, LV0/y;-><init>(J)V

    .line 443
    .line 444
    .line 445
    move-object v10, v0

    .line 446
    :cond_1f
    new-instance v0, LB7/a$a;

    .line 447
    .line 448
    invoke-direct {v0, v6, v1, v10}, LB7/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;LV0/y;)V

    .line 449
    .line 450
    .line 451
    goto :goto_18

    .line 452
    :cond_20
    iget-object v0, v0, LE7/c;->b:Lq8/W2;

    .line 453
    .line 454
    if-eqz v3, :cond_26

    .line 455
    .line 456
    invoke-static {v2}, LE7/c;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 457
    .line 458
    .line 459
    move-result v5

    .line 460
    if-nez v5, :cond_23

    .line 461
    .line 462
    if-nez v11, :cond_23

    .line 463
    .line 464
    if-eqz v14, :cond_22

    .line 465
    .line 466
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 467
    .line 468
    .line 469
    move-result-object v5

    .line 470
    if-eqz v5, :cond_21

    .line 471
    .line 472
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 473
    .line 474
    .line 475
    move-result-object v5

    .line 476
    goto :goto_14

    .line 477
    :cond_21
    const/4 v5, 0x0

    .line 478
    :goto_14
    invoke-virtual {v14, v5}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v5

    .line 482
    if-nez v5, :cond_22

    .line 483
    .line 484
    goto :goto_15

    .line 485
    :cond_22
    invoke-virtual {v0, v2}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    goto :goto_17

    .line 490
    :cond_23
    :goto_15
    if-eqz v1, :cond_25

    .line 491
    .line 492
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 493
    .line 494
    .line 495
    move-result v5

    .line 496
    if-nez v5, :cond_24

    .line 497
    .line 498
    goto :goto_16

    .line 499
    :cond_24
    const/4 v0, 0x0

    .line 500
    goto :goto_17

    .line 501
    :cond_25
    :goto_16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 502
    .line 503
    .line 504
    invoke-static {v2, v15}, Lq8/W2;->O(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)I

    .line 505
    .line 506
    .line 507
    move-result v0

    .line 508
    goto :goto_17

    .line 509
    :cond_26
    invoke-virtual {v0, v2}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 510
    .line 511
    .line 512
    move-result v0

    .line 513
    :goto_17
    new-instance v2, LB7/a$b;

    .line 514
    .line 515
    invoke-direct {v2, v1, v0, v10}, LB7/a$b;-><init>(Ljava/lang/String;ILV0/y;)V

    .line 516
    .line 517
    .line 518
    move-object v0, v2

    .line 519
    :goto_18
    sget-object v1, LE7/c$b;->CATALOG:LE7/c$b;

    .line 520
    .line 521
    if-ne v4, v1, :cond_27

    .line 522
    .line 523
    if-eqz v14, :cond_27

    .line 524
    .line 525
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getImageTraits()[Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    if-eqz v1, :cond_27

    .line 530
    .line 531
    const-string v2, "hasTitle"

    .line 532
    .line 533
    invoke-static {v1, v2}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v1

    .line 537
    const/4 v2, 0x1

    .line 538
    if-ne v1, v2, :cond_27

    .line 539
    .line 540
    move v1, v2

    .line 541
    goto :goto_19

    .line 542
    :cond_27
    const/4 v1, 0x0

    .line 543
    :goto_19
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    new-instance v2, LB7/b;

    .line 553
    .line 554
    invoke-direct {v2, v0, v1}, LB7/b;-><init>(LB7/a;Z)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 558
    .line 559
    .line 560
    iget-object v0, v8, LB7/e;->d:Lz0/C0;

    .line 561
    .line 562
    iget-object v1, v8, LB7/e;->c:Lz0/C0;

    .line 563
    .line 564
    iget-object v4, v8, LB7/e;->b:Lz0/C0;

    .line 565
    .line 566
    iget-object v5, v8, LB7/e;->a:Lz0/C0;

    .line 567
    .line 568
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 569
    .line 570
    .line 571
    move-result-object v6

    .line 572
    instance-of v8, v6, LM0/b;

    .line 573
    .line 574
    if-eqz v8, :cond_28

    .line 575
    .line 576
    check-cast v6, LM0/b;

    .line 577
    .line 578
    goto :goto_1a

    .line 579
    :cond_28
    const/4 v6, 0x0

    .line 580
    :goto_1a
    if-eqz v6, :cond_2d

    .line 581
    .line 582
    const/4 v13, 0x0

    .line 583
    invoke-virtual {v6, v13, v13}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 584
    .line 585
    .line 586
    move-result-object v6

    .line 587
    if-eqz v6, :cond_2d

    .line 588
    .line 589
    :try_start_0
    invoke-virtual {v6}, LM0/g;->j()LM0/g;

    .line 590
    .line 591
    .line 592
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 593
    :try_start_1
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v10

    .line 597
    check-cast v10, LB7/d;

    .line 598
    .line 599
    invoke-static {v10, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    move-result v10

    .line 603
    if-nez v10, :cond_29

    .line 604
    .line 605
    invoke-virtual {v5, v9}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 606
    .line 607
    .line 608
    :cond_29
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v5

    .line 612
    check-cast v5, Ljava/lang/Boolean;

    .line 613
    .line 614
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 615
    .line 616
    .line 617
    move-result v5

    .line 618
    if-eq v5, v3, :cond_2a

    .line 619
    .line 620
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 621
    .line 622
    .line 623
    move-result-object v3

    .line 624
    invoke-virtual {v4, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 625
    .line 626
    .line 627
    :cond_2a
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v3

    .line 631
    check-cast v3, LB7/b;

    .line 632
    .line 633
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 634
    .line 635
    .line 636
    move-result v3

    .line 637
    if-nez v3, :cond_2b

    .line 638
    .line 639
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 640
    .line 641
    .line 642
    :cond_2b
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v1

    .line 646
    check-cast v1, Lm7/f;

    .line 647
    .line 648
    const-string v2, "other"

    .line 649
    .line 650
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    iget-boolean v2, v1, Lm7/c;->c:Z

    .line 654
    .line 655
    if-ne v15, v2, :cond_2c

    .line 656
    .line 657
    iget v2, v7, Lm7/c;->a:I

    .line 658
    .line 659
    iget v3, v1, Lm7/c;->a:I

    .line 660
    .line 661
    if-ne v2, v3, :cond_2c

    .line 662
    .line 663
    iget v2, v7, Lm7/c;->b:I

    .line 664
    .line 665
    iget v3, v1, Lm7/c;->b:I

    .line 666
    .line 667
    if-ne v2, v3, :cond_2c

    .line 668
    .line 669
    iget v2, v7, Lm7/f;->i:I

    .line 670
    .line 671
    iget v3, v1, Lm7/f;->i:I

    .line 672
    .line 673
    if-ne v2, v3, :cond_2c

    .line 674
    .line 675
    iget v2, v7, Lm7/f;->j:I

    .line 676
    .line 677
    iget v1, v1, Lm7/f;->j:I

    .line 678
    .line 679
    if-ne v2, v1, :cond_2c

    .line 680
    .line 681
    goto :goto_1b

    .line 682
    :cond_2c
    invoke-virtual {v0, v7}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 683
    .line 684
    .line 685
    :goto_1b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 686
    .line 687
    :try_start_2
    invoke-static {v8}, LM0/g;->q(LM0/g;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 688
    .line 689
    .line 690
    invoke-virtual {v6}, LM0/b;->w()LM0/i;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    invoke-virtual {v0}, LM0/i;->a()V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v6}, LM0/b;->c()V

    .line 698
    .line 699
    .line 700
    return-void

    .line 701
    :catchall_0
    move-exception v0

    .line 702
    :try_start_3
    invoke-static {v8}, LM0/g;->q(LM0/g;)V

    .line 703
    .line 704
    .line 705
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 706
    :catchall_1
    move-exception v0

    .line 707
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 708
    :catchall_2
    move-exception v0

    .line 709
    invoke-virtual {v6}, LM0/b;->c()V

    .line 710
    .line 711
    .line 712
    throw v0

    .line 713
    :cond_2d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 714
    .line 715
    const-string v1, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 716
    .line 717
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    throw v0
.end method

.method private final refreshHeaderAndArtwork()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishHeader()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->resolveLibraryArtworkIfNeeded()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final resolveLibraryArtworkIfNeeded()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_6

    .line 8
    .line 9
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->artworkResolver:LE7/c;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->headerState:LB7/e;

    .line 12
    .line 13
    iget-object v2, v2, LB7/e;->b:Lz0/C0;

    .line 14
    .line 15
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iget-object v3, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->motionEnabled:LQj/x0;

    .line 26
    .line 27
    invoke-interface {v3}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, LE7/c;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    sget-object v6, Lbi/z;->a:Lbi/z;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    if-nez v5, :cond_1

    .line 52
    .line 53
    goto/16 :goto_5

    .line 54
    .line 55
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    if-eqz v5, :cond_e

    .line 60
    .line 61
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-nez v5, :cond_2

    .line 66
    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_2
    if-eqz v2, :cond_3

    .line 70
    .line 71
    sget-object v6, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    sget-object v6, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 75
    .line 76
    :goto_0
    if-eqz v2, :cond_4

    .line 77
    .line 78
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 82
    .line 83
    :goto_1
    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    check-cast v8, Ljava/lang/CharSequence;

    .line 88
    .line 89
    if-eqz v8, :cond_5

    .line 90
    .line 91
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-nez v8, :cond_7

    .line 96
    .line 97
    :cond_5
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 98
    .line 99
    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    check-cast v8, Ljava/lang/CharSequence;

    .line 104
    .line 105
    if-eqz v8, :cond_6

    .line 106
    .line 107
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-nez v8, :cond_7

    .line 112
    .line 113
    :cond_6
    move-object v2, v7

    .line 114
    :cond_7
    if-eqz v3, :cond_9

    .line 115
    .line 116
    if-eqz v4, :cond_9

    .line 117
    .line 118
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Ljava/lang/CharSequence;

    .line 123
    .line 124
    if-eqz v3, :cond_9

    .line 125
    .line 126
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-nez v3, :cond_8

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_8
    filled-new-array {v6, v2}, [Lcom/apple/android/music/model/ArtworkVariantType;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v2}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    goto :goto_3

    .line 142
    :cond_9
    :goto_2
    if-nez v2, :cond_a

    .line 143
    .line 144
    sget-object v2, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 145
    .line 146
    :cond_a
    invoke-static {v2}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    :goto_3
    check-cast v2, Ljava/lang/Iterable;

    .line 151
    .line 152
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 153
    .line 154
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    :cond_b
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-eqz v3, :cond_e

    .line 166
    .line 167
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    move-object v4, v3

    .line 172
    check-cast v4, Lcom/apple/android/music/model/ArtworkVariantType;

    .line 173
    .line 174
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    check-cast v8, Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    if-eqz v9, :cond_b

    .line 185
    .line 186
    if-eqz v8, :cond_b

    .line 187
    .line 188
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    .line 191
    move-result v10

    .line 192
    if-nez v10, :cond_c

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_c
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 196
    .line 197
    .line 198
    move-result-wide v9

    .line 199
    invoke-static {v9, v10, v8, v4}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    iget-object v8, v1, LE7/c;->a:Loi/l;

    .line 204
    .line 205
    invoke-interface {v8, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    check-cast v4, Ljava/lang/CharSequence;

    .line 210
    .line 211
    if-eqz v4, :cond_d

    .line 212
    .line 213
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-nez v4, :cond_b

    .line 218
    .line 219
    :cond_d
    invoke-interface {v6, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_e
    :goto_5
    invoke-interface {v6}, Ljava/util/Set;->isEmpty()Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-eqz v1, :cond_f

    .line 228
    .line 229
    :goto_6
    return-void

    .line 230
    :cond_f
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    if-eqz v1, :cond_10

    .line 238
    .line 239
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    :cond_10
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryArtworkJob:LNj/r0;

    .line 246
    .line 247
    if-eqz v1, :cond_11

    .line 248
    .line 249
    invoke-interface {v1, v7}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 250
    .line 251
    .line 252
    :cond_11
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iget-object v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->coroutineExceptionHandler:LNj/D;

    .line 257
    .line 258
    new-instance v3, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k;

    .line 259
    .line 260
    invoke-direct {v3, v6, p0, v0, v7}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k;-><init>(Ljava/util/Set;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    const/4 v0, 0x2

    .line 264
    invoke-static {v1, v2, v7, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    iput-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryArtworkJob:LNj/r0;

    .line 269
    .line 270
    return-void
.end method

.method private static final result_delegate$lambda$5(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)Landroidx/lifecycle/H;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->loadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    new-instance v1, LC9/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final result_delegate$lambda$5$lambda$4(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g;)Landroidx/lifecycle/H;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$b;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$b;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->loadDataFromRepo()Landroidx/lifecycle/H;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    invoke-static {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->e(Landroidx/lifecycle/H;Landroidx/lifecycle/H;)Landroidx/lifecycle/MediatorLiveData;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$a;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    invoke-static {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->e(Landroidx/lifecycle/H;Landroidx/lifecycle/H;)Landroidx/lifecycle/MediatorLiveData;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    new-instance p0, Lai/n;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method private static final startLibraryStateMachine$lambda$19(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getTrackDisplayItems()LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final trackDisplayItems_delegate$lambda$14(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getResult()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m;-><init>(LQj/g;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LF7/h;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v0, v2}, LF7/h;-><init>(I)V

    .line 18
    .line 19
    .line 20
    sget-object v2, LQj/t;->a:LK/o;

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-static {v3, v0}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v1, v2, v0}, LQj/t;->a(LQj/g;Loi/l;Loi/p;)LQj/e;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;

    .line 31
    .line 32
    invoke-direct {v1, v0, p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;-><init>(LQj/e;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 36
    .line 37
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {v3}, LQj/u0$a;->a(I)LQj/w0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 50
    .line 51
    invoke-static {v0, p0, v1, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method private static final trackDisplayItems_delegate$lambda$14$lambda$11(Lkotlin/Pair;Lkotlin/Pair;)Z
    .locals 2

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-virtual {p0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    if-ne v0, v1, :cond_0

    .line 34
    .line 35
    if-ne p0, p1, :cond_0

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method private static final trackListFlow_delegate$lambda$15(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/g;
    .locals 11

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getTrackDisplayItems()LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "tracksFlow"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, LE7/j;

    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LE7/l;

    .line 22
    .line 23
    invoke-direct {v1, v0}, LE7/l;-><init>(LRj/k;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance v0, LT4/h;

    .line 31
    .line 32
    invoke-direct {v0, v3, p0}, LT4/h;-><init>(Lkotlin/coroutines/Continuation;Lu3/a;)V

    .line 33
    .line 34
    .line 35
    new-instance v4, LT4/w;

    .line 36
    .line 37
    invoke-direct {v4, v1, v0, v3}, LT4/w;-><init>(LQj/g;Loi/q;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v4}, LT4/o0;->a(Loi/p;)LQj/g;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, LT4/i;

    .line 45
    .line 46
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    const-string v4, "<this>"

    .line 50
    .line 51
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v4, LT4/u;

    .line 55
    .line 56
    invoke-direct {v4, v0, v1, v3}, LT4/u;-><init>(LQj/g;Loi/q;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, LQj/m0;

    .line 60
    .line 61
    invoke-direct {v0, v4}, LQj/m0;-><init>(Loi/p;)V

    .line 62
    .line 63
    .line 64
    new-instance v1, LT4/g;

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-direct {v1, v0, v4}, LT4/g;-><init>(LQj/g;I)V

    .line 68
    .line 69
    .line 70
    new-instance v0, LT4/j;

    .line 71
    .line 72
    const/4 v4, 0x2

    .line 73
    invoke-direct {v0, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    new-instance v4, LQj/y;

    .line 77
    .line 78
    invoke-direct {v4, v1, v0}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, LT4/k;

    .line 82
    .line 83
    invoke-direct {v0, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 84
    .line 85
    .line 86
    new-instance v1, LQj/v;

    .line 87
    .line 88
    invoke-direct {v1, v4, v0}, LQj/v;-><init>(LQj/g;Loi/q;)V

    .line 89
    .line 90
    .line 91
    sget-object v6, LQj/u0$a;->b:LQj/v0;

    .line 92
    .line 93
    const/4 v0, 0x1

    .line 94
    invoke-static {v1, v0}, LQj/Z;->a(LQj/g;I)LQj/t0;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget v2, v1, LQj/t0;->b:I

    .line 99
    .line 100
    iget-object v3, v1, LQj/t0;->c:LPj/a;

    .line 101
    .line 102
    invoke-static {v0, v2, v3}, LQj/q0;->a(IILPj/a;)LQj/o0;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    sget-object v9, LQj/q0;->a:LUj/y;

    .line 107
    .line 108
    sget-object v0, LQj/u0$a;->a:LE5/c;

    .line 109
    .line 110
    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_0

    .line 115
    .line 116
    sget-object v0, LNj/I;->DEFAULT:LNj/I;

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 120
    .line 121
    :goto_0
    new-instance v5, LQj/Y;

    .line 122
    .line 123
    const/4 v10, 0x0

    .line 124
    iget-object v7, v1, LQj/t0;->a:LQj/g;

    .line 125
    .line 126
    invoke-direct/range {v5 .. v10}, LQj/Y;-><init>(LQj/u0;LQj/g;LQj/i0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, v1, LQj/t0;->d:Lei/e;

    .line 130
    .line 131
    invoke-static {p0, v1, v0, v5}, LNj/g;->b(LNj/G;Lei/e;LNj/I;Loi/p;)LNj/J0;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    new-instance v0, LQj/k0;

    .line 136
    .line 137
    invoke-direct {v0, v8, p0}, LQj/k0;-><init>(LQj/i0;LNj/J0;)V

    .line 138
    .line 139
    .line 140
    return-object v0
.end method


# virtual methods
.method public addItemToEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    const-string p0, "item"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final buildPlayFilter()LF9/a;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->filterByEntity:LF9/a;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iget v3, p0, LF9/a;->b:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v3, v2

    .line 18
    :goto_0
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-wide v6, p0, LF9/a;->d:J

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-wide v6, v4

    .line 26
    :goto_1
    new-instance p0, LF9/a$b;

    .line 27
    .line 28
    invoke-direct {p0}, LF9/a$b;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-boolean v1, p0, LF9/a$b;->a:Z

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    move v2, v1

    .line 37
    :cond_2
    iput-boolean v2, p0, LF9/a$b;->e:Z

    .line 38
    .line 39
    if-lez v3, :cond_3

    .line 40
    .line 41
    cmp-long v0, v6, v4

    .line 42
    .line 43
    if-lez v0, :cond_3

    .line 44
    .line 45
    iput v3, p0, LF9/a$b;->b:I

    .line 46
    .line 47
    iput-wide v6, p0, LF9/a$b;->d:J

    .line 48
    .line 49
    :cond_3
    new-instance v0, LF9/a;

    .line 50
    .line 51
    invoke-direct {v0, p0}, LF9/a;-><init>(LF9/a$b;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public buildResyncQueryCmd()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final clearUpsellBanner()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_upsellBannerTitle:LQj/j0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final consumeAutoPlay()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->autoPlay:LF7/J;

    .line 2
    .line 3
    iget-object v0, p0, LF7/J;->a:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, LF7/J;->a:Lz0/C0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, LF7/J;->b:Z

    .line 20
    .line 21
    return-void
.end method

.method public currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final dispatchContainer(LD7/d;)Z
    .locals 1

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LF7/x;->a(LD7/d;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public fetchLibraryAttributesFromSource(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->fetchLibraryAttributesFromSource$suspendImpl(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getActionButtonState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->actionButtonState$delegate:Lai/k;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LQj/x0;

    return-object p0
.end method

.method public getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getContainerState()LQj/x0;

    move-result-object p1

    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LB7/i;

    .line 3
    iget-object v0, p1, LB7/i;->c:LB7/h;

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p1, LB7/i;->b:LB7/h;

    .line 5
    :cond_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->actionButtonFor(LB7/h;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    move-result-object p0

    return-object p0
.end method

.method public getAppBarLayoutStyle()Ls7/a;
    .locals 0

    .line 1
    sget-object p0, Ls7/a;->Stacked:Ls7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtworkColorScheme()Lm7/f;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getAutoPlay()LF7/J;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LF7/J<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->autoPlay:LF7/J;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getClassicalHelper()Lk7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->classicalHelper:Lk7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getColorScheme()Lm7/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->headerState:LB7/e;

    .line 2
    .line 3
    iget-object p0, p0, LB7/e;->d:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lm7/f;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getContainerState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LB7/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 2
    .line 3
    iget-object p0, p0, LF7/x;->i:LQj/l0;

    .line 4
    .line 5
    return-object p0
.end method

.method public getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->data:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFilterByEntity()LF9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFilteredOutItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->filteredOutItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getFooterData()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LA7/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->footerData$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/x0;

    .line 8
    .line 9
    return-object p0
.end method

.method public getForceCacheReload()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->forceCacheReload:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHeaderState()LB7/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->headerState:LB7/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHighlightedTrackId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->highlightedTrackId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdsToIndex()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const-string v0, "tracks"

    .line 14
    .line 15
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-static {p1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->idsToIndex:Ljava/util/Map;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/util/Set;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    const-string v1, "tracks"

    .line 44
    .line 45
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 50
    .line 51
    if-eqz p0, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_0

    .line 58
    .line 59
    check-cast p1, Ljava/lang/Iterable;

    .line 60
    .line 61
    invoke-static {p1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/lang/Number;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-static {p1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_0
    return-object v0
.end method

.method public getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->idsToIndex:Ljava/util/Map;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/util/Set;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object v0
.end method

.method public final getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLaunchMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->launchMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getLibraryItemCounts()Lkotlin/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLibraryItemCounts(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;

    move-result-object p0

    return-object p0
.end method

.method public abstract getLibraryItemCounts(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public final getMetricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNowPlaying()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LD7/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->nowPlaying$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/x0;

    .line 8
    .line 9
    return-object p0
.end method

.method public getPersistentId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->persistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaybackHelper()LE7/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->playbackHelper:LE7/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getQueueCapabilityState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LD7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->queueCapabilityState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "TT;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->result$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 0

    .line 1
    const-string p0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, -0x1

    .line 7
    return p0
.end method

.method public getSearchResultItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getSelectedItemIds()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedTrackIds()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShouldSyncPlaylistToCloud()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->shouldSyncPlaylistToCloud:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract getTrackCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")I"
        }
    .end annotation
.end method

.method public final getTrackListFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Landroidx/paging/W<",
            "LD7/p;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackListFlow$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/g;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getTrackStates()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LD7/u;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 2
    .line 3
    iget-object p0, p0, LF7/x;->f:LQj/l0;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getUpsellBannerTitle()LQj/x0;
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
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->upsellBannerTitle:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasNetworkConnection()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public abstract hasPlayableTracks(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation
.end method

.method public final hasValidData()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    :goto_1
    move p0, v0

    .line 26
    :goto_2
    xor-int/2addr p0, v0

    .line 27
    return p0
.end method

.method public invalidateOptionsMenu()V
    .locals 0

    .line 1
    return-void
.end method

.method public final isAddMusicMode()LQj/x0;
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
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/x0;

    .line 8
    .line 9
    return-object p0
.end method

.method public isAutomaticPlay()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAutomaticPlay:Z

    .line 2
    .line 3
    return p0
.end method

.method public isContainerSelected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isContainerSelected:Z

    .line 2
    .line 3
    return p0
.end method

.method public isCurrentCollection(J)Z
    .locals 4

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_2

    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long p1, v0, p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p0

    if-eqz p0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public isCurrentCollection(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v2

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v1

    :goto_1
    if-eqz p1, :cond_3

    .line 2
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    move v3, v2

    goto :goto_3

    :cond_3
    :goto_2
    move v3, v1

    :goto_3
    if-nez v0, :cond_4

    if-nez v3, :cond_4

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p0

    if-eqz p0, :cond_4

    return v1

    :cond_4
    return v2
.end method

.method public abstract synthetic isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;
.end method

.method public final isPageSettled()LQj/x0;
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
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPageSettled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public isPlayableOnLoad()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPlayableOnLoad:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isTrackBlockedOffline(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "trackId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getTrackStates()LQj/x0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, LD7/u;

    .line 21
    .line 22
    instance-of p1, p0, LD7/u$a;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    check-cast p0, LD7/u$a;

    .line 27
    .line 28
    iget-boolean p0, p0, LD7/u$a;->f:Z

    .line 29
    .line 30
    return p0

    .line 31
    :cond_0
    sget-object p1, LD7/u$b;->a:LD7/u$b;

    .line 32
    .line 33
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p0, Lai/n;

    .line 43
    .line 44
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 49
    return p0
.end method

.method public isUserCreatedPlaylist()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public launchMode()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public abstract loadDataFromRepo()Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "TT;>;"
        }
    .end annotation
.end method

.method public metricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract synthetic onCollectionAddedToMediaLibrary()V
.end method

.method public onContainerDownloadsSettled()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onContainerFavoriteUpdated(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onContainerOfflineRemoved()V
    .locals 0

    .line 1
    return-void
.end method

.method public onContainerRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onNetworkConnectionChanged()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->updateNetworkConnectionStatus()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ne v1, v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshHeaderAndArtwork()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    new-instance v0, LF7/s;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {v0, p0, v1}, LF7/s;-><init>(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    iget-object p0, p0, LF7/x;->e:LF7/K;

    .line 31
    .line 32
    invoke-virtual {p0, v1, v0}, LF7/K;->a(Ljava/util/Collection;Loi/p;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onPageDataSourceInitiated()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setPersistentId(Ljava/lang/Long;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getPersistentId()Ljava/lang/Long;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getPersistentId()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    iget-object v5, v0, LF7/x;->c:LE7/g;

    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    if-ne v3, v5, :cond_2

    .line 53
    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    if-eqz v6, :cond_2

    .line 61
    .line 62
    invoke-virtual {v6, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 63
    .line 64
    .line 65
    :cond_2
    iget-object v6, v0, LF7/x;->c:LE7/g;

    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    const/4 v6, 0x0

    .line 71
    if-eqz v2, :cond_7

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    if-eqz v7, :cond_7

    .line 78
    .line 79
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-ne v7, v5, :cond_7

    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    if-eqz v7, :cond_7

    .line 90
    .line 91
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-nez v7, :cond_7

    .line 96
    .line 97
    if-eqz v4, :cond_7

    .line 98
    .line 99
    const-wide/16 v7, 0x0

    .line 100
    .line 101
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v9

    .line 105
    cmp-long v4, v9, v7

    .line 106
    .line 107
    if-eqz v4, :cond_7

    .line 108
    .line 109
    invoke-virtual {v2, v1, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    instance-of v7, v4, Lcom/apple/android/music/model/BaseContentItem;

    .line 114
    .line 115
    if-eqz v7, :cond_3

    .line 116
    .line 117
    check-cast v4, Lcom/apple/android/music/model/BaseContentItem;

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_3
    move-object v4, v1

    .line 121
    :goto_1
    invoke-static {v4}, Lcom/apple/android/music/download/controller/a;->n(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_7

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    if-eqz v4, :cond_4

    .line 132
    .line 133
    const/4 v7, 0x2

    .line 134
    invoke-virtual {v4, v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 135
    .line 136
    .line 137
    :cond_4
    iput-boolean v5, v0, LF7/x;->l:Z

    .line 138
    .line 139
    sget-object v4, LE7/s;->a:LE7/s;

    .line 140
    .line 141
    sget-object v5, Lt8/d;->START:Lt8/d;

    .line 142
    .line 143
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    invoke-static {v2, v5}, LE7/s;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0}, LF7/x;->k()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-eqz v4, :cond_5

    .line 157
    .line 158
    const-string v5, "tracks"

    .line 159
    .line 160
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 165
    .line 166
    if-eqz v4, :cond_5

    .line 167
    .line 168
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    goto :goto_2

    .line 173
    :cond_5
    move-object v4, v1

    .line 174
    :goto_2
    if-nez v4, :cond_6

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_6
    array-length v5, v4

    .line 178
    move v7, v6

    .line 179
    :goto_3
    if-ge v7, v5, :cond_7

    .line 180
    .line 181
    aget-object v8, v4, v7

    .line 182
    .line 183
    invoke-virtual {v0, v8}, LF7/x;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 184
    .line 185
    .line 186
    add-int/lit8 v7, v7, 0x1

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_7
    :goto_4
    iget-object v4, v0, LF7/x;->d:LE7/r;

    .line 190
    .line 191
    if-eqz v2, :cond_8

    .line 192
    .line 193
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    goto :goto_5

    .line 198
    :cond_8
    move-object v5, v1

    .line 199
    :goto_5
    iget-object v7, v4, LE7/r;->f:LNj/J0;

    .line 200
    .line 201
    if-eqz v7, :cond_9

    .line 202
    .line 203
    invoke-virtual {v7, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 204
    .line 205
    .line 206
    :cond_9
    new-instance v7, LE7/q;

    .line 207
    .line 208
    invoke-direct {v7, v4, v5, v1}, LE7/q;-><init>(LE7/r;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Lkotlin/coroutines/Continuation;)V

    .line 209
    .line 210
    .line 211
    iget-object v5, v4, LE7/r;->a:Lu3/a;

    .line 212
    .line 213
    const/4 v8, 0x3

    .line 214
    invoke-static {v5, v1, v1, v7, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    iput-object v1, v4, LE7/r;->f:LNj/J0;

    .line 219
    .line 220
    iget-object v1, v0, LF7/x;->c:LE7/g;

    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    invoke-static {v2, v3}, LE7/g;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)LB7/g;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v0, v1}, LF7/x;->h(LB7/g;)V

    .line 230
    .line 231
    .line 232
    if-eqz v2, :cond_a

    .line 233
    .line 234
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    :cond_a
    invoke-virtual {v0, v6}, LF7/x;->i(Z)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, LF7/x;->e()V

    .line 242
    .line 243
    .line 244
    if-eqz v2, :cond_b

    .line 245
    .line 246
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    :cond_b
    if-eqz v2, :cond_c

    .line 250
    .line 251
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    if-eqz v0, :cond_c

    .line 256
    .line 257
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 258
    .line 259
    .line 260
    :cond_c
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishContainerState()V

    .line 261
    .line 262
    .line 263
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->resolveLibraryArtworkIfNeeded()V

    .line 264
    .line 265
    .line 266
    return-void
.end method

.method public final onTabletChanged(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isTablet:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isTablet:Z

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishHeader()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract synthetic onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end method

.method public onTracksOfflineRemoved(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onTracksRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onUpsellBannerClick()V
    .locals 4

    .line 1
    invoke-static {}, Lja/c;->e()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {}, Lja/a1;->b()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-nez p0, :cond_2

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 24
    .line 25
    const-string v1, "subscribe"

    .line 26
    .line 27
    const-string v2, ""

    .line 28
    .line 29
    const-string v3, "banner"

    .line 30
    .line 31
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    :goto_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    new-instance v0, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;

    .line 43
    .line 44
    invoke-direct {v0}, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final peekAutoPlay()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPageSettled:LQj/x0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->autoPlay:LF7/J;

    .line 16
    .line 17
    iget-object v0, v0, LF7/J;->a:Lz0/C0;

    .line 18
    .line 19
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->hasPlayableTracks(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method

.method public playInAddMusicMode()V
    .locals 0

    .line 1
    return-void
.end method

.method public postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final reRegisterDownloadListener(LDh/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/b<",
            "Lt8/c;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p0, p0, LF7/x;->k:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->size()I

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lt8/c;

    .line 29
    .line 30
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-interface {p1, v1, v0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method public reconcileFromResync(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "fresh"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const-string v0, "tracks"

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->idsToIndex:Ljava/util/Map;

    .line 32
    .line 33
    return-void
.end method

.method public final recordPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 1

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->_isPageSettled:LQj/j0;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public refreshData()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->loadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishFooter()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->publishActionButton()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public refreshState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->selectedItemIds:Ljava/util/Set;

    .line 4
    .line 5
    check-cast p0, Ljava/lang/Iterable;

    .line 6
    .line 7
    invoke-static {p0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public reloadData()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData(Z)V

    return-void
.end method

.method public reloadData(Z)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->loadTrigger:Landroidx/lifecycle/MutableLiveData;

    sget-object p1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$b;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$b;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->buildResyncQueryCmd()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->cloudResyncJob:LNj/r0;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {v1, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v3, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->coroutineExceptionHandler:LNj/D;

    .line 24
    .line 25
    new-instance v4, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;

    .line 26
    .line 27
    invoke-direct {v4, v0, p0, v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;-><init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    invoke-static {v1, v3, v2, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->cloudResyncJob:LNj/r0;

    .line 36
    .line 37
    return-void
.end method

.method public removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V
    .locals 0

    .line 1
    const-string p2, "item"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setAddMusicMode(Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->get_isAddMusicMode()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-void
.end method

.method public setAutomaticPlay(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAutomaticPlay:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setContainerSelected(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isContainerSelected:Z

    .line 2
    .line 3
    return-void
.end method

.method public setData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    const-string v1, "tracks"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 16
    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    array-length v3, v1

    .line 32
    const/4 v4, 0x0

    .line 33
    move v5, v4

    .line 34
    :goto_0
    const/4 v6, 0x0

    .line 35
    if-ge v5, v3, :cond_3

    .line 36
    .line 37
    aget-object v7, v1, v5

    .line 38
    .line 39
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    if-eqz v8, :cond_2

    .line 44
    .line 45
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    if-eqz v8, :cond_1

    .line 50
    .line 51
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    :cond_1
    if-eqz v6, :cond_2

    .line 56
    .line 57
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const/16 v8, 0x23

    .line 62
    .line 63
    if-eq v6, v8, :cond_2

    .line 64
    .line 65
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    new-array v1, v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v1, v6}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setIdsToIndex(Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->data:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 90
    .line 91
    return-void
.end method

.method public final setFilterByEntity(LF9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-void
.end method

.method public setFilteredOutItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->filteredOutItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setForceCacheReload(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->forceCacheReload:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHighlightedTrackId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->highlightedTrackId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setIdsToIndex(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public setLaunchMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->launchMode:I

    .line 2
    .line 3
    return-void
.end method

.method public final setMetricsPageRenderEvent(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    return-void
.end method

.method public setOfflineBannerVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setPersistentId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->persistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayableOnLoad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPlayableOnLoad:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRecommendationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShouldSyncPlaylistToCloud(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->shouldSyncPlaylistToCloud:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOfflineContentOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final startLibraryStateMachine()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->libraryStateMachine:LF7/x;

    .line 2
    .line 3
    new-instance v1, LF7/g;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-boolean p0, v0, LF7/x;->o:Z

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    iput-boolean p0, v0, LF7/x;->o:Z

    .line 19
    .line 20
    new-instance p0, LF7/D;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {p0, v1, v0, v2}, LF7/D;-><init>(LF7/g;LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, v0, LF7/x;->a:Lu3/a;

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    invoke-static {v1, v2, v2, p0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    new-instance p0, LF7/E;

    .line 33
    .line 34
    invoke-direct {p0, v0, v2}, LF7/E;-><init>(LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, LQj/b0;

    .line 38
    .line 39
    iget-object v4, v0, LF7/x;->m:LQj/b;

    .line 40
    .line 41
    invoke-direct {v3, v4, p0}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v3, v1}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 45
    .line 46
    .line 47
    iget-object p0, v0, LF7/x;->d:LE7/r;

    .line 48
    .line 49
    iget-object p0, p0, LE7/r;->e:LQj/k0;

    .line 50
    .line 51
    new-instance v3, LF7/F;

    .line 52
    .line 53
    invoke-direct {v3, v0, v2}, LF7/F;-><init>(LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, LQj/b0;

    .line 57
    .line 58
    invoke-direct {v0, p0, v3}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v0, v1}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final trackPositionOf(LD7/s;)Ljava/lang/Integer;
    .locals 1

    .line 1
    const-string v0, "rowId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LD7/s;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    check-cast p0, Ljava/lang/Iterable;

    .line 15
    .line 16
    iget p1, p1, LD7/s;->b:I

    .line 17
    .line 18
    invoke-static {p0, p1}, Lbi/v;->Y(Ljava/lang/Iterable;I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/Integer;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final tracksOfGroup(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LD7/s;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "rowIds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LD7/s;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackPositionOf(LD7/s;)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 v1, 0x0

    .line 45
    :goto_1
    if-eqz v1, :cond_0

    .line 46
    .line 47
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    return-object v0
.end method

.method public abstract transformToFooter(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "LA7/a;"
        }
    .end annotation
.end method

.method public abstract transformToHeaderMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "LB7/d;"
        }
    .end annotation
.end method

.method public abstract transformToTrackList(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/util/List<",
            "LD7/h;",
            ">;"
        }
    .end annotation
.end method

.method public updateCollectionPageExtraSection()V
    .locals 0

    .line 1
    return-void
.end method

.method public updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public updateItemInViewModelWhenRemovedFromLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updatePreviewPlayProgress(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float v2, p1, v1

    .line 8
    .line 9
    if-gez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, p1

    .line 13
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/16 v2, 0x64

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    div-float/2addr v1, v2

    .line 23
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    const/high16 v0, 0x42c80000    # 100.0f

    .line 31
    .line 32
    cmpl-float p1, p1, v0

    .line 33
    .line 34
    if-ltz p1, :cond_3

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_4

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 86
    .line 87
    .line 88
    :cond_4
    return-void
.end method

.method public updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public withArguments(Landroid/os/Bundle;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v3, "adamId"

    .line 8
    .line 9
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    const-wide/16 v4, 0x0

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    const-string v6, "medialibrary_pid"

    .line 20
    .line 21
    invoke-virtual {v1, v6, v4, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-wide v6, v4

    .line 27
    :goto_1
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const-string v8, "url"

    .line 30
    .line 31
    invoke-virtual {v1, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/4 v8, 0x0

    .line 37
    :goto_2
    if-eqz v1, :cond_3

    .line 38
    .line 39
    const-string v9, "cloudUId"

    .line 40
    .line 41
    invoke-virtual {v1, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    const/4 v9, 0x0

    .line 47
    :goto_3
    const/4 v10, 0x0

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    const-string v11, "launchMode"

    .line 51
    .line 52
    invoke-virtual {v1, v11, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    move v11, v10

    .line 58
    :goto_4
    if-eqz v1, :cond_5

    .line 59
    .line 60
    const-string v12, "repo_cache_reload"

    .line 61
    .line 62
    invoke-virtual {v1, v12}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v12

    .line 66
    goto :goto_5

    .line 67
    :cond_5
    move v12, v10

    .line 68
    :goto_5
    if-eqz v1, :cond_6

    .line 69
    .line 70
    const-string v13, "intent_key_library_downloaded_music"

    .line 71
    .line 72
    invoke-virtual {v1, v13}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v13

    .line 76
    goto :goto_6

    .line 77
    :cond_6
    move v13, v10

    .line 78
    :goto_6
    if-eqz v1, :cond_7

    .line 79
    .line 80
    const-string v14, "playableOnLoad"

    .line 81
    .line 82
    invoke-virtual {v1, v14}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v14

    .line 86
    goto :goto_7

    .line 87
    :cond_7
    move v14, v10

    .line 88
    :goto_7
    if-eqz v1, :cond_8

    .line 89
    .line 90
    const-string v15, "highlightItemId"

    .line 91
    .line 92
    invoke-virtual {v1, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v15

    .line 96
    goto :goto_8

    .line 97
    :cond_8
    const/4 v15, 0x0

    .line 98
    :goto_8
    if-eqz v1, :cond_9

    .line 99
    .line 100
    const-string v2, "intent_key_automatic_play"

    .line 101
    .line 102
    invoke-virtual {v1, v2, v10}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    :cond_9
    if-eqz v1, :cond_a

    .line 107
    .line 108
    const-string v2, "KEY_RECOMMENDATION_ID"

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    goto :goto_9

    .line 115
    :cond_a
    const/4 v2, 0x0

    .line 116
    :goto_9
    move-wide/from16 v16, v4

    .line 117
    .line 118
    if-eqz v1, :cond_b

    .line 119
    .line 120
    const-string v4, "intent_key_filter_by_entity"

    .line 121
    .line 122
    const-class v5, LF9/a;

    .line 123
    .line 124
    invoke-static {v1, v4, v5}, Lr2/b;->a(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, LF9/a;

    .line 129
    .line 130
    goto :goto_a

    .line 131
    :cond_b
    const/4 v1, 0x0

    .line 132
    :goto_a
    cmp-long v4, v6, v16

    .line 133
    .line 134
    if-nez v4, :cond_c

    .line 135
    .line 136
    invoke-static {v8, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    :cond_c
    invoke-virtual {v0, v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setId(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v0, v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setPersistentId(Ljava/lang/Long;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v9}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setCloudId(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v8}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setUrl(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v11}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setLaunchMode(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v12}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setForceCacheReload(Z)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v13}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setShowOfflineContentOnly(Z)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v14}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setPlayableOnLoad(Z)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v15}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setHighlightedTrackId(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iput-object v1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->filterByEntity:LF9/a;

    .line 172
    .line 173
    iget-object v1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->autoPlay:LF7/J;

    .line 174
    .line 175
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    if-eqz v10, :cond_d

    .line 178
    .line 179
    goto :goto_b

    .line 180
    :cond_d
    const/4 v3, 0x0

    .line 181
    :goto_b
    iget-boolean v4, v1, LF7/J;->b:Z

    .line 182
    .line 183
    if-nez v4, :cond_e

    .line 184
    .line 185
    iget-object v1, v1, LF7/J;->a:Lz0/C0;

    .line 186
    .line 187
    invoke-virtual {v1, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_e
    iput-object v2, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->recommendationId:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_f

    .line 197
    .line 198
    iget-object v1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 199
    .line 200
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto :goto_c

    .line 206
    :cond_f
    iget-object v1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 207
    .line 208
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 209
    .line 210
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :goto_c
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getHighlightedTrackId()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    return-void
.end method
