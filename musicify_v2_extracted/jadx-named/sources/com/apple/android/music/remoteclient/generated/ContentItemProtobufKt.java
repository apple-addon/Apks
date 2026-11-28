package com.apple.android.music.remoteclient.generated;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.InterfaceC18020w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ContentItemProtobufKt {
    public static final ContentItemProtobufKt INSTANCE = new ContentItemProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b2\b\u0007\u0018\u0000 »\u00012\u00020\u0001:\u0010»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u0016H\u0087\n¢\u0006\u0004\b\u001c\u0010\u001aJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eH\u0007¢\u0006\u0004\b \u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eH\u0087\n¢\u0006\u0004\b#\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0016H\u0087\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0007¢\u0006\u0004\b)\u0010*J'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00152\u0006\u0010\u0018\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00152\u0006\u0010\u0018\u001a\u00020,H\u0087\n¢\u0006\u0004\b0\u0010/J-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020,0\u001eH\u0007¢\u0006\u0004\b1\u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020,0\u001eH\u0087\n¢\u0006\u0004\b2\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020,H\u0087\u0002¢\u0006\u0004\b3\u00104J\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u0015H\u0007¢\u0006\u0004\b5\u0010*J\r\u00106\u001a\u00020\t¢\u0006\u0004\b6\u0010\u000bJ\r\u00107\u001a\u00020\f¢\u0006\u0004\b7\u0010\u000eJ'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u00152\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b9\u0010:J(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u00152\u0006\u0010\u0018\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b;\u0010:J-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eH\u0007¢\u0006\u0004\b<\u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eH\u0087\n¢\u0006\u0004\b=\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u0015H\u0007¢\u0006\u0004\b@\u0010*J\r\u0010A\u001a\u00020\t¢\u0006\u0004\bA\u0010\u000bJ\r\u0010B\u001a\u00020\f¢\u0006\u0004\bB\u0010\u000eJ\r\u0010C\u001a\u00020\t¢\u0006\u0004\bC\u0010\u000bJ\r\u0010D\u001a\u00020\f¢\u0006\u0004\bD\u0010\u000eJ\r\u0010E\u001a\u00020\t¢\u0006\u0004\bE\u0010\u000bJ\r\u0010F\u001a\u00020\f¢\u0006\u0004\bF\u0010\u000eJ\r\u0010G\u001a\u00020\t¢\u0006\u0004\bG\u0010\u000bJ\r\u0010H\u001a\u00020\f¢\u0006\u0004\bH\u0010\u000eJ\r\u0010I\u001a\u00020\t¢\u0006\u0004\bI\u0010\u000bJ\r\u0010J\u001a\u00020\f¢\u0006\u0004\bJ\u0010\u000eJ\r\u0010K\u001a\u00020\t¢\u0006\u0004\bK\u0010\u000bJ\r\u0010L\u001a\u00020\f¢\u0006\u0004\bL\u0010\u000eJ\r\u0010M\u001a\u00020\t¢\u0006\u0004\bM\u0010\u000bJ\r\u0010N\u001a\u00020\f¢\u0006\u0004\bN\u0010\u000eJ'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u00152\u0006\u0010\u0018\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u00152\u0006\u0010\u0018\u001a\u00020OH\u0087\n¢\u0006\u0004\bS\u0010RJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020O0\u001eH\u0007¢\u0006\u0004\bT\u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020O0\u001eH\u0087\n¢\u0006\u0004\bU\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020OH\u0087\u0002¢\u0006\u0004\bV\u0010WJ\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u0015H\u0007¢\u0006\u0004\bX\u0010*J'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u00152\u0006\u0010\u0018\u001a\u00020OH\u0007¢\u0006\u0004\bZ\u0010RJ(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u00152\u0006\u0010\u0018\u001a\u00020OH\u0087\n¢\u0006\u0004\b[\u0010RJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020O0\u001eH\u0007¢\u0006\u0004\b\\\u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020O0\u001eH\u0087\n¢\u0006\u0004\b]\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020OH\u0087\u0002¢\u0006\u0004\b^\u0010WJ\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u0015H\u0007¢\u0006\u0004\b_\u0010*J'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u00152\u0006\u0010\u0018\u001a\u00020`H\u0007¢\u0006\u0004\bb\u0010cJ(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u00152\u0006\u0010\u0018\u001a\u00020`H\u0087\n¢\u0006\u0004\bd\u0010cJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020`0\u001eH\u0007¢\u0006\u0004\be\u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020`0\u001eH\u0087\n¢\u0006\u0004\bf\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020`H\u0087\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u0015H\u0007¢\u0006\u0004\bi\u0010*J'\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u00152\u0006\u0010\u0018\u001a\u00020jH\u0007¢\u0006\u0004\bl\u0010mJ(\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u00152\u0006\u0010\u0018\u001a\u00020jH\u0087\n¢\u0006\u0004\bn\u0010mJ-\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020j0\u001eH\u0007¢\u0006\u0004\bo\u0010!J.\u0010\u001d\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020j0\u001eH\u0087\n¢\u0006\u0004\bp\u0010!J0\u0010(\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020jH\u0087\u0002¢\u0006\u0004\bq\u0010rJ\u001f\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u0015H\u0007¢\u0006\u0004\bs\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010tR$\u0010y\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u007f\u001a\u00020z2\u0006\u0010\u0018\u001a\u00020z8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010z*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R+\u0010\u0088\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0018\u001a\u00030\u0083\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R'\u0010\u008b\u0001\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u0010v\"\u0005\b\u008a\u0001\u0010xR \u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00158F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00158F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001R+\u0010\u0096\u0001\u001a\u00030\u0091\u00012\u0007\u0010\u0018\u001a\u00030\u0091\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0091\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u009b\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002080\u00158F¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u008d\u0001R'\u0010\u009e\u0001\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010v\"\u0005\b\u009d\u0001\u0010xR'\u0010¡\u0001\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009f\u0001\u0010v\"\u0005\b \u0001\u0010xR'\u0010¤\u0001\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¢\u0001\u0010v\"\u0005\b£\u0001\u0010xR'\u0010§\u0001\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¥\u0001\u0010v\"\u0005\b¦\u0001\u0010xR)\u0010¬\u0001\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020$8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R)\u0010¯\u0001\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020$8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u00ad\u0001\u0010©\u0001\"\u0006\b®\u0001\u0010«\u0001R'\u0010²\u0001\u001a\u00020O2\u0006\u0010\u0018\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b°\u0001\u0010v\"\u0005\b±\u0001\u0010xR \u0010´\u0001\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020P0\u00158F¢\u0006\b\u001a\u0006\b³\u0001\u0010\u008d\u0001R \u0010¶\u0001\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020Y0\u00158F¢\u0006\b\u001a\u0006\bµ\u0001\u0010\u008d\u0001R \u0010¸\u0001\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0\u00158F¢\u0006\b\u001a\u0006\b·\u0001\u0010\u008d\u0001R \u0010º\u0001\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020k0\u00158F¢\u0006\b\u001a\u0006\b¹\u0001\u0010\u008d\u0001¨\u0006Ã\u0001"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;", "", "clearIdentifier", "()V", "", "hasIdentifier", "()Z", "clearMetadata", "hasMetadata", "clearArtworkData", "hasArtworkData", "clearInfo", "hasInfo", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$AvailableLanguageOptionsProxy;", "value", "addAvailableLanguageOptions", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;)V", "add", "plusAssignAvailableLanguageOptions", "plusAssign", "", "values", "addAllAvailableLanguageOptions", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllAvailableLanguageOptions", "", "index", "setAvailableLanguageOptions", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;)V", "set", "clearAvailableLanguageOptions", "(Ldh/a;)V", "clear", "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$CurrentLanguageOptionsProxy;", "addCurrentLanguageOptions", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V", "plusAssignCurrentLanguageOptions", "addAllCurrentLanguageOptions", "plusAssignAllCurrentLanguageOptions", "setCurrentLanguageOptions", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V", "clearCurrentLanguageOptions", "clearLyrics", "hasLyrics", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$SectionsProxy;", "addSections", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V", "plusAssignSections", "addAllSections", "plusAssignAllSections", "setSections", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V", "clearSections", "clearParentIdentifier", "hasParentIdentifier", "clearAncestorIdentifier", "hasAncestorIdentifier", "clearQueueIdentifier", "hasQueueIdentifier", "clearRequestIdentifier", "hasRequestIdentifier", "clearArtworkDataWidth", "hasArtworkDataWidth", "clearArtworkDataHeight", "hasArtworkDataHeight", "clearAssociatedParticipantIdentifier", "hasAssociatedParticipantIdentifier", "", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$AvailableArtworkFormatsProxy;", "addAvailableArtworkFormats", "(Ldh/a;Ljava/lang/String;)V", "plusAssignAvailableArtworkFormats", "addAllAvailableArtworkFormats", "plusAssignAllAvailableArtworkFormats", "setAvailableArtworkFormats", "(Ldh/a;ILjava/lang/String;)V", "clearAvailableArtworkFormats", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$AvailableRemoteArtworkFormatsProxy;", "addAvailableRemoteArtworkFormats", "plusAssignAvailableRemoteArtworkFormats", "addAllAvailableRemoteArtworkFormats", "plusAssignAllAvailableRemoteArtworkFormats", "setAvailableRemoteArtworkFormats", "clearAvailableRemoteArtworkFormats", "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$DataArtworksProxy;", "addDataArtworks", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;)V", "plusAssignDataArtworks", "addAllDataArtworks", "plusAssignAllDataArtworks", "setDataArtworks", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;)V", "clearDataArtworks", "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$RemoteArtworksProxy;", "addRemoteArtworks", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;)V", "plusAssignRemoteArtworks", "addAllRemoteArtworks", "plusAssignAllRemoteArtworks", "setRemoteArtworks", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;)V", "clearRemoteArtworks", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "getMetadata", "()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "setMetadata", "(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V", TtmlNode.TAG_METADATA, "getMetadataOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "metadataOrNull", "Lcom/google/protobuf/h;", "getArtworkData", "()Lcom/google/protobuf/h;", "setArtworkData", "(Lcom/google/protobuf/h;)V", "artworkData", "getInfo", "setInfo", "info", "getAvailableLanguageOptions", "()Ldh/a;", "availableLanguageOptions", "getCurrentLanguageOptions", "currentLanguageOptions", "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;", "getLyrics", "()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;", "setLyrics", "(Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;)V", "lyrics", "getLyricsOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;", "lyricsOrNull", "getSections", "sections", "getParentIdentifier", "setParentIdentifier", "parentIdentifier", "getAncestorIdentifier", "setAncestorIdentifier", "ancestorIdentifier", "getQueueIdentifier", "setQueueIdentifier", "queueIdentifier", "getRequestIdentifier", "setRequestIdentifier", "requestIdentifier", "getArtworkDataWidth", "()I", "setArtworkDataWidth", "(I)V", "artworkDataWidth", "getArtworkDataHeight", "setArtworkDataHeight", "artworkDataHeight", "getAssociatedParticipantIdentifier", "setAssociatedParticipantIdentifier", "associatedParticipantIdentifier", "getAvailableArtworkFormats", "availableArtworkFormats", "getAvailableRemoteArtworkFormats", "availableRemoteArtworkFormats", "getDataArtworks", "dataArtworks", "getRemoteArtworks", "remoteArtworks", "Companion", "AvailableLanguageOptionsProxy", "CurrentLanguageOptionsProxy", "SectionsProxy", "AvailableArtworkFormatsProxy", "AvailableRemoteArtworkFormatsProxy", "DataArtworksProxy", "RemoteArtworksProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ContentItemProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$AvailableArtworkFormatsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AvailableArtworkFormatsProxy extends AbstractC18156b {
            private AvailableArtworkFormatsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$AvailableLanguageOptionsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AvailableLanguageOptionsProxy extends AbstractC18156b {
            private AvailableLanguageOptionsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$AvailableRemoteArtworkFormatsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AvailableRemoteArtworkFormatsProxy extends AbstractC18156b {
            private AvailableRemoteArtworkFormatsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(ContentItemProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$CurrentLanguageOptionsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class CurrentLanguageOptionsProxy extends AbstractC18156b {
            private CurrentLanguageOptionsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$DataArtworksProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class DataArtworksProxy extends AbstractC18156b {
            private DataArtworksProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$RemoteArtworksProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class RemoteArtworksProxy extends AbstractC18156b {
            private RemoteArtworksProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl$SectionsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SectionsProxy extends AbstractC18156b {
            private SectionsProxy() {
            }
        }

        public /* synthetic */ Dsl(ContentItemProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ ContentItemProtobuf _build() {
            ContentItemProtobuf contentItemProtobufBuild = this._builder.build();
            C19981l.m26524f(contentItemProtobufBuild, "build(...)");
            return contentItemProtobufBuild;
        }

        public final /* synthetic */ void addAllAvailableArtworkFormats(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllAvailableArtworkFormats(values);
        }

        public final /* synthetic */ void addAllAvailableLanguageOptions(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllAvailableLanguageOptions(values);
        }

        public final /* synthetic */ void addAllAvailableRemoteArtworkFormats(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllAvailableRemoteArtworkFormats(values);
        }

        public final /* synthetic */ void addAllCurrentLanguageOptions(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllCurrentLanguageOptions(values);
        }

        public final /* synthetic */ void addAllDataArtworks(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllDataArtworks(values);
        }

        public final /* synthetic */ void addAllRemoteArtworks(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllRemoteArtworks(values);
        }

        public final /* synthetic */ void addAllSections(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSections(values);
        }

        public final /* synthetic */ void addAvailableArtworkFormats(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addAvailableArtworkFormats(value);
        }

        public final /* synthetic */ void addAvailableLanguageOptions(C18155a c18155a, LanguageOptionGroupProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addAvailableLanguageOptions(value);
        }

        public final /* synthetic */ void addAvailableRemoteArtworkFormats(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addAvailableRemoteArtworkFormats(value);
        }

        public final /* synthetic */ void addCurrentLanguageOptions(C18155a c18155a, LanguageOptionProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addCurrentLanguageOptions(value);
        }

        public final /* synthetic */ void addDataArtworks(C18155a c18155a, DataArtworkProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addDataArtworks(value);
        }

        public final /* synthetic */ void addRemoteArtworks(C18155a c18155a, RemoteArtworkProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addRemoteArtworks(value);
        }

        public final /* synthetic */ void addSections(C18155a c18155a, ContentItemProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addSections(value);
        }

        public final void clearAncestorIdentifier() {
            this._builder.clearAncestorIdentifier();
        }

        public final void clearArtworkData() {
            this._builder.clearArtworkData();
        }

        public final void clearArtworkDataHeight() {
            this._builder.clearArtworkDataHeight();
        }

        public final void clearArtworkDataWidth() {
            this._builder.clearArtworkDataWidth();
        }

        public final void clearAssociatedParticipantIdentifier() {
            this._builder.clearAssociatedParticipantIdentifier();
        }

        public final /* synthetic */ void clearAvailableArtworkFormats(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearAvailableArtworkFormats();
        }

        public final /* synthetic */ void clearAvailableLanguageOptions(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearAvailableLanguageOptions();
        }

        public final /* synthetic */ void clearAvailableRemoteArtworkFormats(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearAvailableRemoteArtworkFormats();
        }

        public final /* synthetic */ void clearCurrentLanguageOptions(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearCurrentLanguageOptions();
        }

        public final /* synthetic */ void clearDataArtworks(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearDataArtworks();
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final void clearInfo() {
            this._builder.clearInfo();
        }

        public final void clearLyrics() {
            this._builder.clearLyrics();
        }

        public final void clearMetadata() {
            this._builder.clearMetadata();
        }

        public final void clearParentIdentifier() {
            this._builder.clearParentIdentifier();
        }

        public final void clearQueueIdentifier() {
            this._builder.clearQueueIdentifier();
        }

        public final /* synthetic */ void clearRemoteArtworks(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearRemoteArtworks();
        }

        public final void clearRequestIdentifier() {
            this._builder.clearRequestIdentifier();
        }

        public final /* synthetic */ void clearSections(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSections();
        }

        public final String getAncestorIdentifier() {
            String ancestorIdentifier = this._builder.getAncestorIdentifier();
            C19981l.m26524f(ancestorIdentifier, "getAncestorIdentifier(...)");
            return ancestorIdentifier;
        }

        public final AbstractC17989h getArtworkData() {
            AbstractC17989h artworkData = this._builder.getArtworkData();
            C19981l.m26524f(artworkData, "getArtworkData(...)");
            return artworkData;
        }

        public final int getArtworkDataHeight() {
            return this._builder.getArtworkDataHeight();
        }

        public final int getArtworkDataWidth() {
            return this._builder.getArtworkDataWidth();
        }

        public final String getAssociatedParticipantIdentifier() {
            String associatedParticipantIdentifier = this._builder.getAssociatedParticipantIdentifier();
            C19981l.m26524f(associatedParticipantIdentifier, "getAssociatedParticipantIdentifier(...)");
            return associatedParticipantIdentifier;
        }

        public final /* synthetic */ C18155a getAvailableArtworkFormats() {
            InterfaceC18020w0 availableArtworkFormatsList = this._builder.getAvailableArtworkFormatsList();
            C19981l.m26524f(availableArtworkFormatsList, "getAvailableArtworkFormatsList(...)");
            return new C18155a(availableArtworkFormatsList);
        }

        public final /* synthetic */ C18155a getAvailableLanguageOptions() {
            List<LanguageOptionGroupProtobuf> availableLanguageOptionsList = this._builder.getAvailableLanguageOptionsList();
            C19981l.m26524f(availableLanguageOptionsList, "getAvailableLanguageOptionsList(...)");
            return new C18155a(availableLanguageOptionsList);
        }

        public final /* synthetic */ C18155a getAvailableRemoteArtworkFormats() {
            InterfaceC18020w0 availableRemoteArtworkFormatsList = this._builder.getAvailableRemoteArtworkFormatsList();
            C19981l.m26524f(availableRemoteArtworkFormatsList, "getAvailableRemoteArtworkFormatsList(...)");
            return new C18155a(availableRemoteArtworkFormatsList);
        }

        public final /* synthetic */ C18155a getCurrentLanguageOptions() {
            List<LanguageOptionProtobuf> currentLanguageOptionsList = this._builder.getCurrentLanguageOptionsList();
            C19981l.m26524f(currentLanguageOptionsList, "getCurrentLanguageOptionsList(...)");
            return new C18155a(currentLanguageOptionsList);
        }

        public final /* synthetic */ C18155a getDataArtworks() {
            List<DataArtworkProtobuf> dataArtworksList = this._builder.getDataArtworksList();
            C19981l.m26524f(dataArtworksList, "getDataArtworksList(...)");
            return new C18155a(dataArtworksList);
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final String getInfo() {
            String info = this._builder.getInfo();
            C19981l.m26524f(info, "getInfo(...)");
            return info;
        }

        public final LyricsItemProtobuf getLyrics() {
            LyricsItemProtobuf lyrics = this._builder.getLyrics();
            C19981l.m26524f(lyrics, "getLyrics(...)");
            return lyrics;
        }

        public final LyricsItemProtobuf getLyricsOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return ContentItemProtobufKtKt.getLyricsOrNull(dsl._builder);
        }

        public final ContentItemMetadataProtobuf getMetadata() {
            ContentItemMetadataProtobuf metadata = this._builder.getMetadata();
            C19981l.m26524f(metadata, "getMetadata(...)");
            return metadata;
        }

        public final ContentItemMetadataProtobuf getMetadataOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return ContentItemProtobufKtKt.getMetadataOrNull(dsl._builder);
        }

        public final String getParentIdentifier() {
            String parentIdentifier = this._builder.getParentIdentifier();
            C19981l.m26524f(parentIdentifier, "getParentIdentifier(...)");
            return parentIdentifier;
        }

        public final String getQueueIdentifier() {
            String queueIdentifier = this._builder.getQueueIdentifier();
            C19981l.m26524f(queueIdentifier, "getQueueIdentifier(...)");
            return queueIdentifier;
        }

        public final /* synthetic */ C18155a getRemoteArtworks() {
            List<RemoteArtworkProtobuf> remoteArtworksList = this._builder.getRemoteArtworksList();
            C19981l.m26524f(remoteArtworksList, "getRemoteArtworksList(...)");
            return new C18155a(remoteArtworksList);
        }

        public final String getRequestIdentifier() {
            String requestIdentifier = this._builder.getRequestIdentifier();
            C19981l.m26524f(requestIdentifier, "getRequestIdentifier(...)");
            return requestIdentifier;
        }

        public final /* synthetic */ C18155a getSections() {
            List<ContentItemProtobuf> sectionsList = this._builder.getSectionsList();
            C19981l.m26524f(sectionsList, "getSectionsList(...)");
            return new C18155a(sectionsList);
        }

        public final boolean hasAncestorIdentifier() {
            return this._builder.hasAncestorIdentifier();
        }

        public final boolean hasArtworkData() {
            return this._builder.hasArtworkData();
        }

        public final boolean hasArtworkDataHeight() {
            return this._builder.hasArtworkDataHeight();
        }

        public final boolean hasArtworkDataWidth() {
            return this._builder.hasArtworkDataWidth();
        }

        public final boolean hasAssociatedParticipantIdentifier() {
            return this._builder.hasAssociatedParticipantIdentifier();
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final boolean hasInfo() {
            return this._builder.hasInfo();
        }

        public final boolean hasLyrics() {
            return this._builder.hasLyrics();
        }

        public final boolean hasMetadata() {
            return this._builder.hasMetadata();
        }

        public final boolean hasParentIdentifier() {
            return this._builder.hasParentIdentifier();
        }

        public final boolean hasQueueIdentifier() {
            return this._builder.hasQueueIdentifier();
        }

        public final boolean hasRequestIdentifier() {
            return this._builder.hasRequestIdentifier();
        }

        public final /* synthetic */ void plusAssignAllAvailableArtworkFormats(C18155a<String, AvailableArtworkFormatsProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllAvailableArtworkFormats(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllAvailableLanguageOptions(C18155a<LanguageOptionGroupProtobuf, AvailableLanguageOptionsProxy> c18155a, Iterable<LanguageOptionGroupProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllAvailableLanguageOptions(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllAvailableRemoteArtworkFormats(C18155a<String, AvailableRemoteArtworkFormatsProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllAvailableRemoteArtworkFormats(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllCurrentLanguageOptions(C18155a<LanguageOptionProtobuf, CurrentLanguageOptionsProxy> c18155a, Iterable<LanguageOptionProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllCurrentLanguageOptions(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllDataArtworks(C18155a<DataArtworkProtobuf, DataArtworksProxy> c18155a, Iterable<DataArtworkProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllDataArtworks(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllRemoteArtworks(C18155a<RemoteArtworkProtobuf, RemoteArtworksProxy> c18155a, Iterable<RemoteArtworkProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllRemoteArtworks(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSections(C18155a<ContentItemProtobuf, SectionsProxy> c18155a, Iterable<ContentItemProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSections(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAvailableArtworkFormats(C18155a<String, AvailableArtworkFormatsProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addAvailableArtworkFormats(c18155a, value);
        }

        public final /* synthetic */ void plusAssignAvailableLanguageOptions(C18155a<LanguageOptionGroupProtobuf, AvailableLanguageOptionsProxy> c18155a, LanguageOptionGroupProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addAvailableLanguageOptions(c18155a, value);
        }

        public final /* synthetic */ void plusAssignAvailableRemoteArtworkFormats(C18155a<String, AvailableRemoteArtworkFormatsProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addAvailableRemoteArtworkFormats(c18155a, value);
        }

        public final /* synthetic */ void plusAssignCurrentLanguageOptions(C18155a<LanguageOptionProtobuf, CurrentLanguageOptionsProxy> c18155a, LanguageOptionProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addCurrentLanguageOptions(c18155a, value);
        }

        public final /* synthetic */ void plusAssignDataArtworks(C18155a<DataArtworkProtobuf, DataArtworksProxy> c18155a, DataArtworkProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addDataArtworks(c18155a, value);
        }

        public final /* synthetic */ void plusAssignRemoteArtworks(C18155a<RemoteArtworkProtobuf, RemoteArtworksProxy> c18155a, RemoteArtworkProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addRemoteArtworks(c18155a, value);
        }

        public final /* synthetic */ void plusAssignSections(C18155a<ContentItemProtobuf, SectionsProxy> c18155a, ContentItemProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addSections(c18155a, value);
        }

        public final void setAncestorIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setAncestorIdentifier(value);
        }

        public final void setArtworkData(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setArtworkData(value);
        }

        public final void setArtworkDataHeight(int i10) {
            this._builder.setArtworkDataHeight(i10);
        }

        public final void setArtworkDataWidth(int i10) {
            this._builder.setArtworkDataWidth(i10);
        }

        public final void setAssociatedParticipantIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setAssociatedParticipantIdentifier(value);
        }

        public final /* synthetic */ void setAvailableArtworkFormats(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setAvailableArtworkFormats(i10, value);
        }

        public final /* synthetic */ void setAvailableLanguageOptions(C18155a c18155a, int i10, LanguageOptionGroupProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setAvailableLanguageOptions(i10, value);
        }

        public final /* synthetic */ void setAvailableRemoteArtworkFormats(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setAvailableRemoteArtworkFormats(i10, value);
        }

        public final /* synthetic */ void setCurrentLanguageOptions(C18155a c18155a, int i10, LanguageOptionProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setCurrentLanguageOptions(i10, value);
        }

        public final /* synthetic */ void setDataArtworks(C18155a c18155a, int i10, DataArtworkProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setDataArtworks(i10, value);
        }

        public final void setIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void setInfo(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setInfo(value);
        }

        public final void setLyrics(LyricsItemProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setLyrics(value);
        }

        public final void setMetadata(ContentItemMetadataProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setMetadata(value);
        }

        public final void setParentIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setParentIdentifier(value);
        }

        public final void setQueueIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setQueueIdentifier(value);
        }

        public final /* synthetic */ void setRemoteArtworks(C18155a c18155a, int i10, RemoteArtworkProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setRemoteArtworks(i10, value);
        }

        public final void setRequestIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setRequestIdentifier(value);
        }

        public final /* synthetic */ void setSections(C18155a c18155a, int i10, ContentItemProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setSections(i10, value);
        }

        private Dsl(ContentItemProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private ContentItemProtobufKt() {
    }
}
