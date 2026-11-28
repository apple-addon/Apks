package com.apple.android.music.remoteclient.generated;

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
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DeviceInfoMessageProtobufKt {
    public static final DeviceInfoMessageProtobufKt INSTANCE = new DeviceInfoMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\t\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\\\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 Í\u00022\u00020\u0001:\nÍ\u0002Î\u0002Ï\u0002Ð\u0002Ñ\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000bJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000eJ\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u000bJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000bJ\r\u0010*\u001a\u00020\f¢\u0006\u0004\b*\u0010\u000eJ\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u000bJ\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010\u000eJ\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010\u000bJ\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000eJ\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u000bJ\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u000eJ\r\u00101\u001a\u00020\t¢\u0006\u0004\b1\u0010\u000bJ\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u0010\u000eJ\r\u00103\u001a\u00020\t¢\u0006\u0004\b3\u0010\u000bJ\r\u00104\u001a\u00020\f¢\u0006\u0004\b4\u0010\u000eJ\r\u00105\u001a\u00020\t¢\u0006\u0004\b5\u0010\u000bJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u000eJ\r\u00107\u001a\u00020\t¢\u0006\u0004\b7\u0010\u000bJ\r\u00108\u001a\u00020\f¢\u0006\u0004\b8\u0010\u000eJ\r\u00109\u001a\u00020\t¢\u0006\u0004\b9\u0010\u000bJ\r\u0010:\u001a\u00020\f¢\u0006\u0004\b:\u0010\u000eJ\r\u0010;\u001a\u00020\t¢\u0006\u0004\b;\u0010\u000bJ\r\u0010<\u001a\u00020\f¢\u0006\u0004\b<\u0010\u000eJ\r\u0010=\u001a\u00020\t¢\u0006\u0004\b=\u0010\u000bJ\r\u0010>\u001a\u00020\f¢\u0006\u0004\b>\u0010\u000eJ\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010\u000bJ\r\u0010@\u001a\u00020\f¢\u0006\u0004\b@\u0010\u000eJ'\u0010F\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020\u0006H\u0007¢\u0006\u0004\bD\u0010EJ(\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\bG\u0010EJ-\u0010M\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0007¢\u0006\u0004\bK\u0010LJ.\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0087\n¢\u0006\u0004\bN\u0010LJ0\u0010S\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010V\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0AH\u0007¢\u0006\u0004\bT\u0010UJ\r\u0010W\u001a\u00020\t¢\u0006\u0004\bW\u0010\u000bJ\r\u0010X\u001a\u00020\f¢\u0006\u0004\bX\u0010\u000eJ\r\u0010Y\u001a\u00020\t¢\u0006\u0004\bY\u0010\u000bJ\r\u0010Z\u001a\u00020\f¢\u0006\u0004\bZ\u0010\u000eJ\r\u0010[\u001a\u00020\t¢\u0006\u0004\b[\u0010\u000bJ\r\u0010\\\u001a\u00020\f¢\u0006\u0004\b\\\u0010\u000eJ\r\u0010]\u001a\u00020\t¢\u0006\u0004\b]\u0010\u000bJ\r\u0010^\u001a\u00020\f¢\u0006\u0004\b^\u0010\u000eJ'\u0010F\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u0006\u0010C\u001a\u00020_H\u0007¢\u0006\u0004\ba\u0010bJ(\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u0006\u0010C\u001a\u00020_H\u0087\n¢\u0006\u0004\bc\u0010bJ-\u0010M\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020_0IH\u0007¢\u0006\u0004\bd\u0010LJ.\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020_0IH\u0087\n¢\u0006\u0004\be\u0010LJ0\u0010S\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020_H\u0087\u0002¢\u0006\u0004\bf\u0010gJ\u001f\u0010V\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0AH\u0007¢\u0006\u0004\bh\u0010UJ\r\u0010i\u001a\u00020\t¢\u0006\u0004\bi\u0010\u000bJ\r\u0010j\u001a\u00020\f¢\u0006\u0004\bj\u0010\u000eJ\r\u0010k\u001a\u00020\t¢\u0006\u0004\bk\u0010\u000bJ\r\u0010l\u001a\u00020\f¢\u0006\u0004\bl\u0010\u000eJ\r\u0010m\u001a\u00020\t¢\u0006\u0004\bm\u0010\u000bJ\r\u0010n\u001a\u00020\f¢\u0006\u0004\bn\u0010\u000eJ\r\u0010o\u001a\u00020\t¢\u0006\u0004\bo\u0010\u000bJ\r\u0010p\u001a\u00020\f¢\u0006\u0004\bp\u0010\u000eJ\r\u0010q\u001a\u00020\t¢\u0006\u0004\bq\u0010\u000bJ\r\u0010r\u001a\u00020\f¢\u0006\u0004\br\u0010\u000eJ\r\u0010s\u001a\u00020\t¢\u0006\u0004\bs\u0010\u000bJ\r\u0010t\u001a\u00020\f¢\u0006\u0004\bt\u0010\u000eJ\r\u0010u\u001a\u00020\t¢\u0006\u0004\bu\u0010\u000bJ\r\u0010v\u001a\u00020\f¢\u0006\u0004\bv\u0010\u000eJ\r\u0010w\u001a\u00020\t¢\u0006\u0004\bw\u0010\u000bJ\r\u0010x\u001a\u00020\f¢\u0006\u0004\bx\u0010\u000eJ\r\u0010y\u001a\u00020\t¢\u0006\u0004\by\u0010\u000bJ\r\u0010z\u001a\u00020\f¢\u0006\u0004\bz\u0010\u000eJ\r\u0010{\u001a\u00020\t¢\u0006\u0004\b{\u0010\u000bJ\r\u0010|\u001a\u00020\f¢\u0006\u0004\b|\u0010\u000eJ'\u0010F\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u0006\u0010C\u001a\u00020\u0006H\u0007¢\u0006\u0004\b~\u0010EJ(\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u0006\u0010C\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u007f\u0010EJ.\u0010M\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0007¢\u0006\u0005\b\u0080\u0001\u0010LJ/\u0010H\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0087\n¢\u0006\u0005\b\u0081\u0001\u0010LJ1\u0010S\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0005\b\u0082\u0001\u0010RJ \u0010V\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0AH\u0007¢\u0006\u0005\b\u0083\u0001\u0010UJ\u000f\u0010\u0084\u0001\u001a\u00020\t¢\u0006\u0005\b\u0084\u0001\u0010\u000bJ\u000f\u0010\u0085\u0001\u001a\u00020\f¢\u0006\u0005\b\u0085\u0001\u0010\u000eJ\u000f\u0010\u0086\u0001\u001a\u00020\t¢\u0006\u0005\b\u0086\u0001\u0010\u000bJ\u000f\u0010\u0087\u0001\u001a\u00020\f¢\u0006\u0005\b\u0087\u0001\u0010\u000eJ\u000f\u0010\u0088\u0001\u001a\u00020\t¢\u0006\u0005\b\u0088\u0001\u0010\u000bJ\u000f\u0010\u0089\u0001\u001a\u00020\f¢\u0006\u0005\b\u0089\u0001\u0010\u000eJ)\u0010F\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u0006\u0010C\u001a\u00020\u0006H\u0007¢\u0006\u0005\b\u0080\u0001\u0010EJ*\u0010H\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u0006\u0010C\u001a\u00020\u0006H\u0087\n¢\u0006\u0005\b\u0081\u0001\u0010EJ/\u0010M\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0007¢\u0006\u0005\b\u008b\u0001\u0010LJ0\u0010H\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0087\n¢\u0006\u0005\b\u008c\u0001\u0010LJ2\u0010S\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A2\u0006\u0010P\u001a\u00020O2\u0006\u0010C\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0005\b\u008d\u0001\u0010RJ!\u0010V\u001a\u00020\t*\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010AH\u0007¢\u0006\u0005\b\u008e\u0001\u0010UJ\u000f\u0010\u008f\u0001\u001a\u00020\t¢\u0006\u0005\b\u008f\u0001\u0010\u000bJ\u000f\u0010\u0090\u0001\u001a\u00020\f¢\u0006\u0005\b\u0090\u0001\u0010\u000eJ\u000f\u0010\u0091\u0001\u001a\u00020\t¢\u0006\u0005\b\u0091\u0001\u0010\u000bJ\u000f\u0010\u0092\u0001\u001a\u00020\f¢\u0006\u0005\b\u0092\u0001\u0010\u000eJ\u000f\u0010\u0093\u0001\u001a\u00020\t¢\u0006\u0005\b\u0093\u0001\u0010\u000bJ\u000f\u0010\u0094\u0001\u001a\u00020\f¢\u0006\u0005\b\u0094\u0001\u0010\u000eJ\u000f\u0010\u0095\u0001\u001a\u00020\t¢\u0006\u0005\b\u0095\u0001\u0010\u000bJ\u000f\u0010\u0096\u0001\u001a\u00020\f¢\u0006\u0005\b\u0096\u0001\u0010\u000eJ\u000f\u0010\u0097\u0001\u001a\u00020\t¢\u0006\u0005\b\u0097\u0001\u0010\u000bJ\u000f\u0010\u0098\u0001\u001a\u00020\f¢\u0006\u0005\b\u0098\u0001\u0010\u000eJ\u000f\u0010\u0099\u0001\u001a\u00020\t¢\u0006\u0005\b\u0099\u0001\u0010\u000bJ\u000f\u0010\u009a\u0001\u001a\u00020\f¢\u0006\u0005\b\u009a\u0001\u0010\u000eR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u009b\u0001R)\u0010 \u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R)\u0010£\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¡\u0001\u0010\u009d\u0001\"\u0006\b¢\u0001\u0010\u009f\u0001R)\u0010¦\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010\u009d\u0001\"\u0006\b¥\u0001\u0010\u009f\u0001R)\u0010©\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010\u009d\u0001\"\u0006\b¨\u0001\u0010\u009f\u0001R)\u0010¬\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bª\u0001\u0010\u009d\u0001\"\u0006\b«\u0001\u0010\u009f\u0001R)\u0010¯\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u00ad\u0001\u0010\u009d\u0001\"\u0006\b®\u0001\u0010\u009f\u0001R+\u0010µ\u0001\u001a\u00030°\u00012\u0007\u0010C\u001a\u00030°\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R)\u0010º\u0001\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R(\u0010¾\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b»\u0001\u0010\u000e\"\u0006\b¼\u0001\u0010½\u0001R(\u0010Á\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b¿\u0001\u0010\u000e\"\u0006\bÀ\u0001\u0010½\u0001R(\u0010Ä\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÂ\u0001\u0010\u000e\"\u0006\bÃ\u0001\u0010½\u0001R)\u0010Ç\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÅ\u0001\u0010\u009d\u0001\"\u0006\bÆ\u0001\u0010\u009f\u0001R(\u0010Ê\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÈ\u0001\u0010\u000e\"\u0006\bÉ\u0001\u0010½\u0001R(\u0010Í\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bË\u0001\u0010\u000e\"\u0006\bÌ\u0001\u0010½\u0001R(\u0010Ð\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0001\u0010\u000e\"\u0006\bÏ\u0001\u0010½\u0001R+\u0010Ö\u0001\u001a\u00030Ñ\u00012\u0007\u0010C\u001a\u00030Ñ\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R)\u0010Ù\u0001\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b×\u0001\u0010·\u0001\"\u0006\bØ\u0001\u0010¹\u0001R)\u0010Ü\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÚ\u0001\u0010\u009d\u0001\"\u0006\bÛ\u0001\u0010\u009f\u0001R)\u0010ß\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÝ\u0001\u0010\u009d\u0001\"\u0006\bÞ\u0001\u0010\u009f\u0001R+\u0010å\u0001\u001a\u00030à\u00012\u0007\u0010C\u001a\u00030à\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R)\u0010è\u0001\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bæ\u0001\u0010·\u0001\"\u0006\bç\u0001\u0010¹\u0001R(\u0010ë\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bé\u0001\u0010\u000e\"\u0006\bê\u0001\u0010½\u0001R(\u0010î\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bì\u0001\u0010\u000e\"\u0006\bí\u0001\u0010½\u0001R)\u0010ñ\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bï\u0001\u0010\u009d\u0001\"\u0006\bð\u0001\u0010\u009f\u0001R)\u0010ô\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bò\u0001\u0010\u009d\u0001\"\u0006\bó\u0001\u0010\u009f\u0001R)\u0010÷\u0001\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bõ\u0001\u0010\u009d\u0001\"\u0006\bö\u0001\u0010\u009f\u0001R \u0010ú\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020B0A8F¢\u0006\b\u001a\u0006\bø\u0001\u0010ù\u0001R(\u0010ý\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bû\u0001\u0010\u000e\"\u0006\bü\u0001\u0010½\u0001R(\u0010\u0080\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bþ\u0001\u0010\u000e\"\u0006\bÿ\u0001\u0010½\u0001R)\u0010\u0083\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0002\u0010\u009d\u0001\"\u0006\b\u0082\u0002\u0010\u009f\u0001R)\u0010\u0086\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0084\u0002\u0010\u009d\u0001\"\u0006\b\u0085\u0002\u0010\u009f\u0001R \u0010\u0088\u0002\u001a\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0A8F¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010ù\u0001R)\u0010\u008b\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0002\u0010\u009d\u0001\"\u0006\b\u008a\u0002\u0010\u009f\u0001R)\u0010\u008e\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008c\u0002\u0010\u009d\u0001\"\u0006\b\u008d\u0002\u0010\u009f\u0001R)\u0010\u0091\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0002\u0010\u009d\u0001\"\u0006\b\u0090\u0002\u0010\u009f\u0001R)\u0010\u0094\u0002\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0002\u0010·\u0001\"\u0006\b\u0093\u0002\u0010¹\u0001R(\u0010\u0097\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u0095\u0002\u0010\u000e\"\u0006\b\u0096\u0002\u0010½\u0001R)\u0010\u009a\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0002\u0010\u009d\u0001\"\u0006\b\u0099\u0002\u0010\u009f\u0001R(\u0010\u009d\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u009b\u0002\u0010\u000e\"\u0006\b\u009c\u0002\u0010½\u0001R)\u0010 \u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0002\u0010\u009d\u0001\"\u0006\b\u009f\u0002\u0010\u009f\u0001R)\u0010£\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¡\u0002\u0010\u009d\u0001\"\u0006\b¢\u0002\u0010\u009f\u0001R)\u0010¦\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¤\u0002\u0010\u009d\u0001\"\u0006\b¥\u0002\u0010\u009f\u0001R \u0010¨\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020}0A8F¢\u0006\b\u001a\u0006\b§\u0002\u0010ù\u0001R(\u0010«\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b©\u0002\u0010\u000e\"\u0006\bª\u0002\u0010½\u0001R(\u0010®\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b¬\u0002\u0010\u000e\"\u0006\b\u00ad\u0002\u0010½\u0001R)\u0010±\u0002\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¯\u0002\u0010·\u0001\"\u0006\b°\u0002\u0010¹\u0001R!\u0010³\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u008a\u00010A8F¢\u0006\b\u001a\u0006\b²\u0002\u0010ù\u0001R(\u0010¶\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b´\u0002\u0010\u000e\"\u0006\bµ\u0002\u0010½\u0001R)\u0010¹\u0002\u001a\u00020_2\u0006\u0010C\u001a\u00020_8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b·\u0002\u0010\u009d\u0001\"\u0006\b¸\u0002\u0010\u009f\u0001R)\u0010¼\u0002\u001a\u00020O2\u0006\u0010C\u001a\u00020O8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bº\u0002\u0010·\u0001\"\u0006\b»\u0002\u0010¹\u0001R+\u0010Â\u0002\u001a\u00030½\u00022\u0007\u0010C\u001a\u00030½\u00028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¾\u0002\u0010¿\u0002\"\u0006\bÀ\u0002\u0010Á\u0002R(\u0010Æ\u0002\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÃ\u0002\u0010\b\"\u0006\bÄ\u0002\u0010Å\u0002R\u001a\u0010É\u0002\u001a\u0004\u0018\u00010\u0006*\u00020\u00008F¢\u0006\b\u001a\u0006\bÇ\u0002\u0010È\u0002R(\u0010Ì\u0002\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÊ\u0002\u0010\u000e\"\u0006\bË\u0002\u0010½\u0001¨\u0006Ò\u0002"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "", "clearUniqueIdentifier", "()V", "", "hasUniqueIdentifier", "()Z", "clearName", "hasName", "clearLocalizedModelName", "hasLocalizedModelName", "clearSystemBuildVersion", "hasSystemBuildVersion", "clearApplicationBundleIdentifier", "hasApplicationBundleIdentifier", "clearApplicationBundleVersion", "hasApplicationBundleVersion", "clearProtocolVersion", "hasProtocolVersion", "clearLastSupportedMessageType", "hasLastSupportedMessageType", "clearSupportsSystemPairing", "hasSupportsSystemPairing", "clearAllowsPairing", "hasAllowsPairing", "clearConnected", "hasConnected", "clearSystemMediaApplication", "hasSystemMediaApplication", "clearSupportsACL", "hasSupportsACL", "clearSupportsSharedQueue", "hasSupportsSharedQueue", "clearSupportsExtendedMotion", "hasSupportsExtendedMotion", "clearBluetoothAddress", "hasBluetoothAddress", "clearSharedQueueVersion", "hasSharedQueueVersion", "clearDeviceUID", "hasDeviceUID", "clearManagedConfigDeviceID", "hasManagedConfigDeviceID", "clearDeviceClass", "hasDeviceClass", "clearLogicalDeviceCount", "hasLogicalDeviceCount", "clearTightlySyncedGroup", "hasTightlySyncedGroup", "clearIsProxyGroupPlayer", "hasIsProxyGroupPlayer", "clearTightSyncUID", "hasTightSyncUID", "clearGroupUID", "hasGroupUID", "clearGroupName", "hasGroupName", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$GroupedDevicesProxy;", "value", "addGroupedDevices", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V", "add", "plusAssignGroupedDevices", "plusAssign", "", "values", "addAllGroupedDevices", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllGroupedDevices", "", "index", "setGroupedDevices", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V", "set", "clearGroupedDevices", "(Ldh/a;)V", "clear", "clearIsGroupLeader", "hasIsGroupLeader", "clearIsAirplayActive", "hasIsAirplayActive", "clearSystemPodcastApplication", "hasSystemPodcastApplication", "clearSenderDefaultGroupUID", "hasSenderDefaultGroupUID", "", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AirplayReceiversProxy;", "addAirplayReceivers", "(Ldh/a;Ljava/lang/String;)V", "plusAssignAirplayReceivers", "addAllAirplayReceivers", "plusAssignAllAirplayReceivers", "setAirplayReceivers", "(Ldh/a;ILjava/lang/String;)V", "clearAirplayReceivers", "clearLinkAgent", "hasLinkAgent", "clearClusterID", "hasClusterID", "clearClusterLeaderID", "hasClusterLeaderID", "clearClusterType", "hasClusterType", "clearIsClusterAware", "hasIsClusterAware", "clearModelID", "hasModelID", "clearSupportsMultiplayer", "hasSupportsMultiplayer", "clearRoutingContextID", "hasRoutingContextID", "clearAirPlayGroupID", "hasAirPlayGroupID", "clearSystemBooksApplication", "hasSystemBooksApplication", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$ClusteredDevicesProxy;", "addClusteredDevices", "plusAssignClusteredDevices", "addAllClusteredDevices", "plusAssignAllClusteredDevices", "setClusteredDevices", "clearClusteredDevices", "clearParentGroupContainsDiscoverableGroupLeader", "hasParentGroupContainsDiscoverableGroupLeader", "clearGroupContainsDiscoverableGroupLeader", "hasGroupContainsDiscoverableGroupLeader", "clearLastKnownClusterType", "hasLastKnownClusterType", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AllClusteredDevicesProxy;", "addAllAllClusteredDevices", "plusAssignAllAllClusteredDevices", "setAllClusteredDevices", "clearAllClusteredDevices", "clearSupportsOutputContextSync", "hasSupportsOutputContextSync", "clearComputerName", "hasComputerName", "clearConfiguredClusterSize", "hasConfiguredClusterSize", "clearPreferredEncoding", "hasPreferredEncoding", "clearLeaderDeviceInfo", "hasLeaderDeviceInfo", "clearIsClusterLeader", "hasIsClusterLeader", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;", "getUniqueIdentifier", "()Ljava/lang/String;", "setUniqueIdentifier", "(Ljava/lang/String;)V", "uniqueIdentifier", "getName", "setName", "name", "getLocalizedModelName", "setLocalizedModelName", "localizedModelName", "getSystemBuildVersion", "setSystemBuildVersion", "systemBuildVersion", "getApplicationBundleIdentifier", "setApplicationBundleIdentifier", "applicationBundleIdentifier", "getApplicationBundleVersion", "setApplicationBundleVersion", "applicationBundleVersion", "", "getProtocolVersion", "()J", "setProtocolVersion", "(J)V", "protocolVersion", "getLastSupportedMessageType", "()I", "setLastSupportedMessageType", "(I)V", "lastSupportedMessageType", "getSupportsSystemPairing", "setSupportsSystemPairing", "(Z)V", "supportsSystemPairing", "getAllowsPairing", "setAllowsPairing", "allowsPairing", "getConnected", "setConnected", "connected", "getSystemMediaApplication", "setSystemMediaApplication", "systemMediaApplication", "getSupportsACL", "setSupportsACL", "supportsACL", "getSupportsSharedQueue", "setSupportsSharedQueue", "supportsSharedQueue", "getSupportsExtendedMotion", "setSupportsExtendedMotion", "supportsExtendedMotion", "Lcom/google/protobuf/h;", "getBluetoothAddress", "()Lcom/google/protobuf/h;", "setBluetoothAddress", "(Lcom/google/protobuf/h;)V", "bluetoothAddress", "getSharedQueueVersion", "setSharedQueueVersion", "sharedQueueVersion", "getDeviceUID", "setDeviceUID", "deviceUID", "getManagedConfigDeviceID", "setManagedConfigDeviceID", "managedConfigDeviceID", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;", "getDeviceClass", "()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;", "setDeviceClass", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$DeviceClass;)V", "deviceClass", "getLogicalDeviceCount", "setLogicalDeviceCount", "logicalDeviceCount", "getTightlySyncedGroup", "setTightlySyncedGroup", "tightlySyncedGroup", "getIsProxyGroupPlayer", "setIsProxyGroupPlayer", "isProxyGroupPlayer", "getTightSyncUID", "setTightSyncUID", "tightSyncUID", "getGroupUID", "setGroupUID", "groupUID", "getGroupName", "setGroupName", "groupName", "getGroupedDevices", "()Ldh/a;", "groupedDevices", "getIsGroupLeader", "setIsGroupLeader", "isGroupLeader", "getIsAirplayActive", "setIsAirplayActive", "isAirplayActive", "getSystemPodcastApplication", "setSystemPodcastApplication", "systemPodcastApplication", "getSenderDefaultGroupUID", "setSenderDefaultGroupUID", "senderDefaultGroupUID", "getAirplayReceivers", "airplayReceivers", "getLinkAgent", "setLinkAgent", "linkAgent", "getClusterID", "setClusterID", "clusterID", "getClusterLeaderID", "setClusterLeaderID", "clusterLeaderID", "getClusterType", "setClusterType", "clusterType", "getIsClusterAware", "setIsClusterAware", "isClusterAware", "getModelID", "setModelID", "modelID", "getSupportsMultiplayer", "setSupportsMultiplayer", "supportsMultiplayer", "getRoutingContextID", "setRoutingContextID", "routingContextID", "getAirPlayGroupID", "setAirPlayGroupID", "airPlayGroupID", "getSystemBooksApplication", "setSystemBooksApplication", "systemBooksApplication", "getClusteredDevices", "clusteredDevices", "getParentGroupContainsDiscoverableGroupLeader", "setParentGroupContainsDiscoverableGroupLeader", "parentGroupContainsDiscoverableGroupLeader", "getGroupContainsDiscoverableGroupLeader", "setGroupContainsDiscoverableGroupLeader", "groupContainsDiscoverableGroupLeader", "getLastKnownClusterType", "setLastKnownClusterType", "lastKnownClusterType", "getAllClusteredDevices", "allClusteredDevices", "getSupportsOutputContextSync", "setSupportsOutputContextSync", "supportsOutputContextSync", "getComputerName", "setComputerName", "computerName", "getConfiguredClusterSize", "setConfiguredClusterSize", "configuredClusterSize", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;", "getPreferredEncoding", "()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;", "setPreferredEncoding", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)V", "preferredEncoding", "getLeaderDeviceInfo", "setLeaderDeviceInfo", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V", "leaderDeviceInfo", "getLeaderDeviceInfoOrNull", "(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;", "leaderDeviceInfoOrNull", "getIsClusterLeader", "setIsClusterLeader", "isClusterLeader", "Companion", "GroupedDevicesProxy", "AirplayReceiversProxy", "ClusteredDevicesProxy", "AllClusteredDevicesProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DeviceInfoMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AirplayReceiversProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AirplayReceiversProxy extends AbstractC18156b {
            private AirplayReceiversProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$AllClusteredDevicesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AllClusteredDevicesProxy extends AbstractC18156b {
            private AllClusteredDevicesProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$ClusteredDevicesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class ClusteredDevicesProxy extends AbstractC18156b {
            private ClusteredDevicesProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(DeviceInfoMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$GroupedDevicesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class GroupedDevicesProxy extends AbstractC18156b {
            private GroupedDevicesProxy() {
            }
        }

        public /* synthetic */ Dsl(DeviceInfoMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ DeviceInfoMessageProtobuf _build() {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(deviceInfoMessageProtobufBuild, "build(...)");
            return deviceInfoMessageProtobufBuild;
        }

        public final /* synthetic */ void addAirplayReceivers(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addAirplayReceivers(value);
        }

        public final /* synthetic */ void addAllAirplayReceivers(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllAirplayReceivers(values);
        }

        public final /* synthetic */ void addAllAllClusteredDevices(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllAllClusteredDevices(values);
        }

        public final /* synthetic */ void addAllClusteredDevices(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllClusteredDevices((Iterable<? extends DeviceInfoMessageProtobuf>) values);
        }

        public final /* synthetic */ void addAllGroupedDevices(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllGroupedDevices(values);
        }

        public final /* synthetic */ void addClusteredDevices(C18155a c18155a, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addClusteredDevices(value);
        }

        public final /* synthetic */ void addGroupedDevices(C18155a c18155a, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addGroupedDevices(value);
        }

        public final void clearAirPlayGroupID() {
            this._builder.clearAirPlayGroupID();
        }

        public final /* synthetic */ void clearAirplayReceivers(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearAirplayReceivers();
        }

        public final /* synthetic */ void clearAllClusteredDevices(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearAllClusteredDevices();
        }

        public final void clearAllowsPairing() {
            this._builder.clearAllowsPairing();
        }

        public final void clearApplicationBundleIdentifier() {
            this._builder.clearApplicationBundleIdentifier();
        }

        public final void clearApplicationBundleVersion() {
            this._builder.clearApplicationBundleVersion();
        }

        public final void clearBluetoothAddress() {
            this._builder.clearBluetoothAddress();
        }

        public final void clearClusterID() {
            this._builder.clearClusterID();
        }

        public final void clearClusterLeaderID() {
            this._builder.clearClusterLeaderID();
        }

        public final void clearClusterType() {
            this._builder.clearClusterType();
        }

        public final /* synthetic */ void clearClusteredDevices(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearClusteredDevices();
        }

        public final void clearComputerName() {
            this._builder.clearComputerName();
        }

        public final void clearConfiguredClusterSize() {
            this._builder.clearConfiguredClusterSize();
        }

        public final void clearConnected() {
            this._builder.clearConnected();
        }

        public final void clearDeviceClass() {
            this._builder.clearDeviceClass();
        }

        public final void clearDeviceUID() {
            this._builder.clearDeviceUID();
        }

        public final void clearGroupContainsDiscoverableGroupLeader() {
            this._builder.clearGroupContainsDiscoverableGroupLeader();
        }

        public final void clearGroupName() {
            this._builder.clearGroupName();
        }

        public final void clearGroupUID() {
            this._builder.clearGroupUID();
        }

        public final /* synthetic */ void clearGroupedDevices(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearGroupedDevices();
        }

        public final void clearIsAirplayActive() {
            this._builder.clearIsAirplayActive();
        }

        public final void clearIsClusterAware() {
            this._builder.clearIsClusterAware();
        }

        public final void clearIsClusterLeader() {
            this._builder.clearIsClusterLeader();
        }

        public final void clearIsGroupLeader() {
            this._builder.clearIsGroupLeader();
        }

        public final void clearIsProxyGroupPlayer() {
            this._builder.clearIsProxyGroupPlayer();
        }

        public final void clearLastKnownClusterType() {
            this._builder.clearLastKnownClusterType();
        }

        public final void clearLastSupportedMessageType() {
            this._builder.clearLastSupportedMessageType();
        }

        public final void clearLeaderDeviceInfo() {
            this._builder.clearLeaderDeviceInfo();
        }

        public final void clearLinkAgent() {
            this._builder.clearLinkAgent();
        }

        public final void clearLocalizedModelName() {
            this._builder.clearLocalizedModelName();
        }

        public final void clearLogicalDeviceCount() {
            this._builder.clearLogicalDeviceCount();
        }

        public final void clearManagedConfigDeviceID() {
            this._builder.clearManagedConfigDeviceID();
        }

        public final void clearModelID() {
            this._builder.clearModelID();
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final void clearParentGroupContainsDiscoverableGroupLeader() {
            this._builder.clearParentGroupContainsDiscoverableGroupLeader();
        }

        public final void clearPreferredEncoding() {
            this._builder.clearPreferredEncoding();
        }

        public final void clearProtocolVersion() {
            this._builder.clearProtocolVersion();
        }

        public final void clearRoutingContextID() {
            this._builder.clearRoutingContextID();
        }

        public final void clearSenderDefaultGroupUID() {
            this._builder.clearSenderDefaultGroupUID();
        }

        public final void clearSharedQueueVersion() {
            this._builder.clearSharedQueueVersion();
        }

        public final void clearSupportsACL() {
            this._builder.clearSupportsACL();
        }

        public final void clearSupportsExtendedMotion() {
            this._builder.clearSupportsExtendedMotion();
        }

        public final void clearSupportsMultiplayer() {
            this._builder.clearSupportsMultiplayer();
        }

        public final void clearSupportsOutputContextSync() {
            this._builder.clearSupportsOutputContextSync();
        }

        public final void clearSupportsSharedQueue() {
            this._builder.clearSupportsSharedQueue();
        }

        public final void clearSupportsSystemPairing() {
            this._builder.clearSupportsSystemPairing();
        }

        public final void clearSystemBooksApplication() {
            this._builder.clearSystemBooksApplication();
        }

        public final void clearSystemBuildVersion() {
            this._builder.clearSystemBuildVersion();
        }

        public final void clearSystemMediaApplication() {
            this._builder.clearSystemMediaApplication();
        }

        public final void clearSystemPodcastApplication() {
            this._builder.clearSystemPodcastApplication();
        }

        public final void clearTightSyncUID() {
            this._builder.clearTightSyncUID();
        }

        public final void clearTightlySyncedGroup() {
            this._builder.clearTightlySyncedGroup();
        }

        public final void clearUniqueIdentifier() {
            this._builder.clearUniqueIdentifier();
        }

        public final String getAirPlayGroupID() {
            String airPlayGroupID = this._builder.getAirPlayGroupID();
            C19981l.m26524f(airPlayGroupID, "getAirPlayGroupID(...)");
            return airPlayGroupID;
        }

        public final /* synthetic */ C18155a getAirplayReceivers() {
            InterfaceC18020w0 airplayReceiversList = this._builder.getAirplayReceiversList();
            C19981l.m26524f(airplayReceiversList, "getAirplayReceiversList(...)");
            return new C18155a(airplayReceiversList);
        }

        public final /* synthetic */ C18155a getAllClusteredDevices() {
            List<DeviceInfoMessageProtobuf> allClusteredDevicesList = this._builder.getAllClusteredDevicesList();
            C19981l.m26524f(allClusteredDevicesList, "getAllClusteredDevicesList(...)");
            return new C18155a(allClusteredDevicesList);
        }

        public final boolean getAllowsPairing() {
            return this._builder.getAllowsPairing();
        }

        public final String getApplicationBundleIdentifier() {
            String applicationBundleIdentifier = this._builder.getApplicationBundleIdentifier();
            C19981l.m26524f(applicationBundleIdentifier, "getApplicationBundleIdentifier(...)");
            return applicationBundleIdentifier;
        }

        public final String getApplicationBundleVersion() {
            String applicationBundleVersion = this._builder.getApplicationBundleVersion();
            C19981l.m26524f(applicationBundleVersion, "getApplicationBundleVersion(...)");
            return applicationBundleVersion;
        }

        public final AbstractC17989h getBluetoothAddress() {
            AbstractC17989h bluetoothAddress = this._builder.getBluetoothAddress();
            C19981l.m26524f(bluetoothAddress, "getBluetoothAddress(...)");
            return bluetoothAddress;
        }

        public final String getClusterID() {
            String clusterID = this._builder.getClusterID();
            C19981l.m26524f(clusterID, "getClusterID(...)");
            return clusterID;
        }

        public final String getClusterLeaderID() {
            String clusterLeaderID = this._builder.getClusterLeaderID();
            C19981l.m26524f(clusterLeaderID, "getClusterLeaderID(...)");
            return clusterLeaderID;
        }

        public final int getClusterType() {
            return this._builder.getClusterType();
        }

        public final /* synthetic */ C18155a getClusteredDevices() {
            List<DeviceInfoMessageProtobuf> clusteredDevicesList = this._builder.getClusteredDevicesList();
            C19981l.m26524f(clusteredDevicesList, "getClusteredDevicesList(...)");
            return new C18155a(clusteredDevicesList);
        }

        public final String getComputerName() {
            String computerName = this._builder.getComputerName();
            C19981l.m26524f(computerName, "getComputerName(...)");
            return computerName;
        }

        public final int getConfiguredClusterSize() {
            return this._builder.getConfiguredClusterSize();
        }

        public final boolean getConnected() {
            return this._builder.getConnected();
        }

        public final DeviceInfoMessageProtobuf.DeviceClass getDeviceClass() {
            DeviceInfoMessageProtobuf.DeviceClass deviceClass = this._builder.getDeviceClass();
            C19981l.m26524f(deviceClass, "getDeviceClass(...)");
            return deviceClass;
        }

        public final String getDeviceUID() {
            String deviceUID = this._builder.getDeviceUID();
            C19981l.m26524f(deviceUID, "getDeviceUID(...)");
            return deviceUID;
        }

        public final boolean getGroupContainsDiscoverableGroupLeader() {
            return this._builder.getGroupContainsDiscoverableGroupLeader();
        }

        public final String getGroupName() {
            String groupName = this._builder.getGroupName();
            C19981l.m26524f(groupName, "getGroupName(...)");
            return groupName;
        }

        public final String getGroupUID() {
            String groupUID = this._builder.getGroupUID();
            C19981l.m26524f(groupUID, "getGroupUID(...)");
            return groupUID;
        }

        public final /* synthetic */ C18155a getGroupedDevices() {
            List<DeviceInfoMessageProtobuf> groupedDevicesList = this._builder.getGroupedDevicesList();
            C19981l.m26524f(groupedDevicesList, "getGroupedDevicesList(...)");
            return new C18155a(groupedDevicesList);
        }

        public final boolean getIsAirplayActive() {
            return this._builder.getIsAirplayActive();
        }

        public final boolean getIsClusterAware() {
            return this._builder.getIsClusterAware();
        }

        public final boolean getIsClusterLeader() {
            return this._builder.getIsClusterLeader();
        }

        public final boolean getIsGroupLeader() {
            return this._builder.getIsGroupLeader();
        }

        public final boolean getIsProxyGroupPlayer() {
            return this._builder.getIsProxyGroupPlayer();
        }

        public final int getLastKnownClusterType() {
            return this._builder.getLastKnownClusterType();
        }

        public final int getLastSupportedMessageType() {
            return this._builder.getLastSupportedMessageType();
        }

        public final DeviceInfoMessageProtobuf getLeaderDeviceInfo() {
            DeviceInfoMessageProtobuf leaderDeviceInfo = this._builder.getLeaderDeviceInfo();
            C19981l.m26524f(leaderDeviceInfo, "getLeaderDeviceInfo(...)");
            return leaderDeviceInfo;
        }

        public final DeviceInfoMessageProtobuf getLeaderDeviceInfoOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return DeviceInfoMessageProtobufKtKt.getLeaderDeviceInfoOrNull(dsl._builder);
        }

        public final String getLinkAgent() {
            String linkAgent = this._builder.getLinkAgent();
            C19981l.m26524f(linkAgent, "getLinkAgent(...)");
            return linkAgent;
        }

        public final String getLocalizedModelName() {
            String localizedModelName = this._builder.getLocalizedModelName();
            C19981l.m26524f(localizedModelName, "getLocalizedModelName(...)");
            return localizedModelName;
        }

        public final int getLogicalDeviceCount() {
            return this._builder.getLogicalDeviceCount();
        }

        public final String getManagedConfigDeviceID() {
            String managedConfigDeviceID = this._builder.getManagedConfigDeviceID();
            C19981l.m26524f(managedConfigDeviceID, "getManagedConfigDeviceID(...)");
            return managedConfigDeviceID;
        }

        public final String getModelID() {
            String modelID = this._builder.getModelID();
            C19981l.m26524f(modelID, "getModelID(...)");
            return modelID;
        }

        public final String getName() {
            String name = this._builder.getName();
            C19981l.m26524f(name, "getName(...)");
            return name;
        }

        public final boolean getParentGroupContainsDiscoverableGroupLeader() {
            return this._builder.getParentGroupContainsDiscoverableGroupLeader();
        }

        public final DeviceInfoMessageProtobuf.PreferredEncoding getPreferredEncoding() {
            DeviceInfoMessageProtobuf.PreferredEncoding preferredEncoding = this._builder.getPreferredEncoding();
            C19981l.m26524f(preferredEncoding, "getPreferredEncoding(...)");
            return preferredEncoding;
        }

        public final long getProtocolVersion() {
            return this._builder.getProtocolVersion();
        }

        public final String getRoutingContextID() {
            String routingContextID = this._builder.getRoutingContextID();
            C19981l.m26524f(routingContextID, "getRoutingContextID(...)");
            return routingContextID;
        }

        public final String getSenderDefaultGroupUID() {
            String senderDefaultGroupUID = this._builder.getSenderDefaultGroupUID();
            C19981l.m26524f(senderDefaultGroupUID, "getSenderDefaultGroupUID(...)");
            return senderDefaultGroupUID;
        }

        public final int getSharedQueueVersion() {
            return this._builder.getSharedQueueVersion();
        }

        public final boolean getSupportsACL() {
            return this._builder.getSupportsACL();
        }

        public final boolean getSupportsExtendedMotion() {
            return this._builder.getSupportsExtendedMotion();
        }

        public final boolean getSupportsMultiplayer() {
            return this._builder.getSupportsMultiplayer();
        }

        public final boolean getSupportsOutputContextSync() {
            return this._builder.getSupportsOutputContextSync();
        }

        public final boolean getSupportsSharedQueue() {
            return this._builder.getSupportsSharedQueue();
        }

        public final boolean getSupportsSystemPairing() {
            return this._builder.getSupportsSystemPairing();
        }

        public final String getSystemBooksApplication() {
            String systemBooksApplication = this._builder.getSystemBooksApplication();
            C19981l.m26524f(systemBooksApplication, "getSystemBooksApplication(...)");
            return systemBooksApplication;
        }

        public final String getSystemBuildVersion() {
            String systemBuildVersion = this._builder.getSystemBuildVersion();
            C19981l.m26524f(systemBuildVersion, "getSystemBuildVersion(...)");
            return systemBuildVersion;
        }

        public final String getSystemMediaApplication() {
            String systemMediaApplication = this._builder.getSystemMediaApplication();
            C19981l.m26524f(systemMediaApplication, "getSystemMediaApplication(...)");
            return systemMediaApplication;
        }

        public final String getSystemPodcastApplication() {
            String systemPodcastApplication = this._builder.getSystemPodcastApplication();
            C19981l.m26524f(systemPodcastApplication, "getSystemPodcastApplication(...)");
            return systemPodcastApplication;
        }

        public final String getTightSyncUID() {
            String tightSyncUID = this._builder.getTightSyncUID();
            C19981l.m26524f(tightSyncUID, "getTightSyncUID(...)");
            return tightSyncUID;
        }

        public final boolean getTightlySyncedGroup() {
            return this._builder.getTightlySyncedGroup();
        }

        public final String getUniqueIdentifier() {
            String uniqueIdentifier = this._builder.getUniqueIdentifier();
            C19981l.m26524f(uniqueIdentifier, "getUniqueIdentifier(...)");
            return uniqueIdentifier;
        }

        public final boolean hasAirPlayGroupID() {
            return this._builder.hasAirPlayGroupID();
        }

        public final boolean hasAllowsPairing() {
            return this._builder.hasAllowsPairing();
        }

        public final boolean hasApplicationBundleIdentifier() {
            return this._builder.hasApplicationBundleIdentifier();
        }

        public final boolean hasApplicationBundleVersion() {
            return this._builder.hasApplicationBundleVersion();
        }

        public final boolean hasBluetoothAddress() {
            return this._builder.hasBluetoothAddress();
        }

        public final boolean hasClusterID() {
            return this._builder.hasClusterID();
        }

        public final boolean hasClusterLeaderID() {
            return this._builder.hasClusterLeaderID();
        }

        public final boolean hasClusterType() {
            return this._builder.hasClusterType();
        }

        public final boolean hasComputerName() {
            return this._builder.hasComputerName();
        }

        public final boolean hasConfiguredClusterSize() {
            return this._builder.hasConfiguredClusterSize();
        }

        public final boolean hasConnected() {
            return this._builder.hasConnected();
        }

        public final boolean hasDeviceClass() {
            return this._builder.hasDeviceClass();
        }

        public final boolean hasDeviceUID() {
            return this._builder.hasDeviceUID();
        }

        public final boolean hasGroupContainsDiscoverableGroupLeader() {
            return this._builder.hasGroupContainsDiscoverableGroupLeader();
        }

        public final boolean hasGroupName() {
            return this._builder.hasGroupName();
        }

        public final boolean hasGroupUID() {
            return this._builder.hasGroupUID();
        }

        public final boolean hasIsAirplayActive() {
            return this._builder.hasIsAirplayActive();
        }

        public final boolean hasIsClusterAware() {
            return this._builder.hasIsClusterAware();
        }

        public final boolean hasIsClusterLeader() {
            return this._builder.hasIsClusterLeader();
        }

        public final boolean hasIsGroupLeader() {
            return this._builder.hasIsGroupLeader();
        }

        public final boolean hasIsProxyGroupPlayer() {
            return this._builder.hasIsProxyGroupPlayer();
        }

        public final boolean hasLastKnownClusterType() {
            return this._builder.hasLastKnownClusterType();
        }

        public final boolean hasLastSupportedMessageType() {
            return this._builder.hasLastSupportedMessageType();
        }

        public final boolean hasLeaderDeviceInfo() {
            return this._builder.hasLeaderDeviceInfo();
        }

        public final boolean hasLinkAgent() {
            return this._builder.hasLinkAgent();
        }

        public final boolean hasLocalizedModelName() {
            return this._builder.hasLocalizedModelName();
        }

        public final boolean hasLogicalDeviceCount() {
            return this._builder.hasLogicalDeviceCount();
        }

        public final boolean hasManagedConfigDeviceID() {
            return this._builder.hasManagedConfigDeviceID();
        }

        public final boolean hasModelID() {
            return this._builder.hasModelID();
        }

        public final boolean hasName() {
            return this._builder.hasName();
        }

        public final boolean hasParentGroupContainsDiscoverableGroupLeader() {
            return this._builder.hasParentGroupContainsDiscoverableGroupLeader();
        }

        public final boolean hasPreferredEncoding() {
            return this._builder.hasPreferredEncoding();
        }

        public final boolean hasProtocolVersion() {
            return this._builder.hasProtocolVersion();
        }

        public final boolean hasRoutingContextID() {
            return this._builder.hasRoutingContextID();
        }

        public final boolean hasSenderDefaultGroupUID() {
            return this._builder.hasSenderDefaultGroupUID();
        }

        public final boolean hasSharedQueueVersion() {
            return this._builder.hasSharedQueueVersion();
        }

        public final boolean hasSupportsACL() {
            return this._builder.hasSupportsACL();
        }

        public final boolean hasSupportsExtendedMotion() {
            return this._builder.hasSupportsExtendedMotion();
        }

        public final boolean hasSupportsMultiplayer() {
            return this._builder.hasSupportsMultiplayer();
        }

        public final boolean hasSupportsOutputContextSync() {
            return this._builder.hasSupportsOutputContextSync();
        }

        public final boolean hasSupportsSharedQueue() {
            return this._builder.hasSupportsSharedQueue();
        }

        public final boolean hasSupportsSystemPairing() {
            return this._builder.hasSupportsSystemPairing();
        }

        public final boolean hasSystemBooksApplication() {
            return this._builder.hasSystemBooksApplication();
        }

        public final boolean hasSystemBuildVersion() {
            return this._builder.hasSystemBuildVersion();
        }

        public final boolean hasSystemMediaApplication() {
            return this._builder.hasSystemMediaApplication();
        }

        public final boolean hasSystemPodcastApplication() {
            return this._builder.hasSystemPodcastApplication();
        }

        public final boolean hasTightSyncUID() {
            return this._builder.hasTightSyncUID();
        }

        public final boolean hasTightlySyncedGroup() {
            return this._builder.hasTightlySyncedGroup();
        }

        public final boolean hasUniqueIdentifier() {
            return this._builder.hasUniqueIdentifier();
        }

        public final /* synthetic */ void plusAssignAirplayReceivers(C18155a<String, AirplayReceiversProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addAirplayReceivers(c18155a, value);
        }

        public final /* synthetic */ void plusAssignAllAirplayReceivers(C18155a<String, AirplayReceiversProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllAirplayReceivers(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllAllClusteredDevices(C18155a<DeviceInfoMessageProtobuf, AllClusteredDevicesProxy> c18155a, Iterable<DeviceInfoMessageProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllAllClusteredDevices(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllClusteredDevices(C18155a<DeviceInfoMessageProtobuf, ClusteredDevicesProxy> c18155a, Iterable<DeviceInfoMessageProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllClusteredDevices(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllGroupedDevices(C18155a<DeviceInfoMessageProtobuf, GroupedDevicesProxy> c18155a, Iterable<DeviceInfoMessageProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllGroupedDevices(c18155a, values);
        }

        public final /* synthetic */ void plusAssignClusteredDevices(C18155a<DeviceInfoMessageProtobuf, ClusteredDevicesProxy> c18155a, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addClusteredDevices(c18155a, value);
        }

        public final /* synthetic */ void plusAssignGroupedDevices(C18155a<DeviceInfoMessageProtobuf, GroupedDevicesProxy> c18155a, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addGroupedDevices(c18155a, value);
        }

        public final void setAirPlayGroupID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setAirPlayGroupID(value);
        }

        public final /* synthetic */ void setAirplayReceivers(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setAirplayReceivers(i10, value);
        }

        public final /* synthetic */ void setAllClusteredDevices(C18155a c18155a, int i10, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setAllClusteredDevices(i10, value);
        }

        public final void setAllowsPairing(boolean z10) {
            this._builder.setAllowsPairing(z10);
        }

        public final void setApplicationBundleIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setApplicationBundleIdentifier(value);
        }

        public final void setApplicationBundleVersion(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setApplicationBundleVersion(value);
        }

        public final void setBluetoothAddress(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setBluetoothAddress(value);
        }

        public final void setClusterID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setClusterID(value);
        }

        public final void setClusterLeaderID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setClusterLeaderID(value);
        }

        public final void setClusterType(int i10) {
            this._builder.setClusterType(i10);
        }

        public final /* synthetic */ void setClusteredDevices(C18155a c18155a, int i10, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setClusteredDevices(i10, value);
        }

        public final void setComputerName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setComputerName(value);
        }

        public final void setConfiguredClusterSize(int i10) {
            this._builder.setConfiguredClusterSize(i10);
        }

        public final void setConnected(boolean z10) {
            this._builder.setConnected(z10);
        }

        public final void setDeviceClass(DeviceInfoMessageProtobuf.DeviceClass value) {
            C19981l.m26525g(value, "value");
            this._builder.setDeviceClass(value);
        }

        public final void setDeviceUID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDeviceUID(value);
        }

        public final void setGroupContainsDiscoverableGroupLeader(boolean z10) {
            this._builder.setGroupContainsDiscoverableGroupLeader(z10);
        }

        public final void setGroupName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setGroupName(value);
        }

        public final void setGroupUID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setGroupUID(value);
        }

        public final /* synthetic */ void setGroupedDevices(C18155a c18155a, int i10, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setGroupedDevices(i10, value);
        }

        public final void setIsAirplayActive(boolean z10) {
            this._builder.setIsAirplayActive(z10);
        }

        public final void setIsClusterAware(boolean z10) {
            this._builder.setIsClusterAware(z10);
        }

        public final void setIsClusterLeader(boolean z10) {
            this._builder.setIsClusterLeader(z10);
        }

        public final void setIsGroupLeader(boolean z10) {
            this._builder.setIsGroupLeader(z10);
        }

        public final void setIsProxyGroupPlayer(boolean z10) {
            this._builder.setIsProxyGroupPlayer(z10);
        }

        public final void setLastKnownClusterType(int i10) {
            this._builder.setLastKnownClusterType(i10);
        }

        public final void setLastSupportedMessageType(int i10) {
            this._builder.setLastSupportedMessageType(i10);
        }

        public final void setLeaderDeviceInfo(DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setLeaderDeviceInfo(value);
        }

        public final void setLinkAgent(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLinkAgent(value);
        }

        public final void setLocalizedModelName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLocalizedModelName(value);
        }

        public final void setLogicalDeviceCount(int i10) {
            this._builder.setLogicalDeviceCount(i10);
        }

        public final void setManagedConfigDeviceID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setManagedConfigDeviceID(value);
        }

        public final void setModelID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setModelID(value);
        }

        public final void setName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setName(value);
        }

        public final void setParentGroupContainsDiscoverableGroupLeader(boolean z10) {
            this._builder.setParentGroupContainsDiscoverableGroupLeader(z10);
        }

        public final void setPreferredEncoding(DeviceInfoMessageProtobuf.PreferredEncoding value) {
            C19981l.m26525g(value, "value");
            this._builder.setPreferredEncoding(value);
        }

        public final void setProtocolVersion(long j10) {
            this._builder.setProtocolVersion(j10);
        }

        public final void setRoutingContextID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setRoutingContextID(value);
        }

        public final void setSenderDefaultGroupUID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setSenderDefaultGroupUID(value);
        }

        public final void setSharedQueueVersion(int i10) {
            this._builder.setSharedQueueVersion(i10);
        }

        public final void setSupportsACL(boolean z10) {
            this._builder.setSupportsACL(z10);
        }

        public final void setSupportsExtendedMotion(boolean z10) {
            this._builder.setSupportsExtendedMotion(z10);
        }

        public final void setSupportsMultiplayer(boolean z10) {
            this._builder.setSupportsMultiplayer(z10);
        }

        public final void setSupportsOutputContextSync(boolean z10) {
            this._builder.setSupportsOutputContextSync(z10);
        }

        public final void setSupportsSharedQueue(boolean z10) {
            this._builder.setSupportsSharedQueue(z10);
        }

        public final void setSupportsSystemPairing(boolean z10) {
            this._builder.setSupportsSystemPairing(z10);
        }

        public final void setSystemBooksApplication(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setSystemBooksApplication(value);
        }

        public final void setSystemBuildVersion(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setSystemBuildVersion(value);
        }

        public final void setSystemMediaApplication(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setSystemMediaApplication(value);
        }

        public final void setSystemPodcastApplication(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setSystemPodcastApplication(value);
        }

        public final void setTightSyncUID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setTightSyncUID(value);
        }

        public final void setTightlySyncedGroup(boolean z10) {
            this._builder.setTightlySyncedGroup(z10);
        }

        public final void setUniqueIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setUniqueIdentifier(value);
        }

        private Dsl(DeviceInfoMessageProtobuf.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ void addAllClusteredDevices(C18155a c18155a, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addAllClusteredDevices(value);
        }

        public final /* synthetic */ void plusAssignAllClusteredDevices(C18155a<DeviceInfoMessageProtobuf, AllClusteredDevicesProxy> c18155a, DeviceInfoMessageProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addAllClusteredDevices(c18155a, value);
        }
    }

    private DeviceInfoMessageProtobufKt() {
    }
}
